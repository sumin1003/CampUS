/**
 * 
 */
// 채팅 웹소켓
let sessionMemberNumber = null; // = senderId
let stompClient = null;
let roomId = null;

// 세션 값 가져오기(member_number) 
function getSessionMemberNumber(callback) {
	// 세션에서 학번 가져오기 (senderId 초기화)
	$.ajax({
		type: "GET"
		, url: "getSessionMemberNumber"
		, success: function(result) {
			
			// 세션 값이 아직 초기화되지 않았거나(null) 다른 값일 경우
			if(sessionMemberNumber == null || sessionMemberNumber != result) {
				sessionMemberNumber = result;
			}
			// 세션 학번값 리턴
			callback(result);
			
		}
		, error(err) {
			console.log("senderId 세션 학번값으로 저장 실패: "+err);
			callback(null);
		}
	})
}

// 채팅방 생성(접속) 함수
function connect(callback) {  // 친구목록을 동적으로 가져오기 때문에 인자값으로 가져와야됨
	if (stompClient && stompClient.connected) {
	        console.log("이미 연결된 WebSocket.");
			
			if (callback) callback(); // 이미 연결되어 있으면 바로 콜백 실행
			
	        return;
	    }

	    let socket = new SockJS("/ws");
	    stompClient = Stomp.over(socket);

	    stompClient.connect({}, function () {
	        console.log("WebSocket 연결 완료");
			if(callback) callback();  // 연결 완료 후 콜백 실행
	    }, function(error) {
			console.error("WebSocket 연결 실패: ",error);
		});
	
}

/////////////////////////////////////////////
// 채팅방 변경할 때 subscribe 변경
let currentSubscription = null;

function enterRoom(newRoomId) {
	
	// 기존 방 구독 해제
	if(currentSubscription) {
		currentSubscription.unsubscribe();
	}
	
	roomId = newRoomId;
	
	// 새 방 구독
	/*
		currentSubscription = stompClient.subscribe("/user/queue/chat", ...)
	 */
	currentSubscription = stompClient.subscribe("/topic/chat/"+roomId, function(msg) {
		showMessage(JSON.parse(msg.body));
	});
	
	console.log("새 채팅방 구독: "+roomId);
	
}


/////////////////////////////////////////////

let lastMessageDate = null;

// 메시지 날짜 YYYY-MM-DD 형태로 변환 함수
function getDateKey(date) {
	return date.getFullYear() + "-"
			+ String(date.getMonth() + 1).padStart(2, '0') + "-"
			+ String(date.getDate()).padStart(2, '0');
}

// 채팅방 날짜 구분선 함수
function renderDateDivider(date) {
	const year = date.getFullYear();
	const month = date.getMonth() + 1;
	const day = date.getDate();
	
	return `<div class="date-divider">
				------------------ ${year}년 ${month}월 ${day}일 ------------------
			</div>`;
}

// 메시지 저장(보내기)
function sendMessage(receiver) {
	const receiverId = receiver;  // 동적으로 생성되는 친구 학번
	const content = $(".chat-main div.chat-input-area input:eq(0)").val();
	
	// stringify : 자바스크립트 객체를 문자열로 변환하는 함수(http요청, websocket 메시지는 문자열 형태여야 서버에서 받을 수 있음)
	//			   ex) const obj = {roomId: 1, senderId: 123, content: "안녕"} 
	//				   console.log(obj);  => {roomId: 1, senderId: 123, content: "안녕"} 로 출력
	//				   console.log(JSON.stringify(obj));  => {"roomId": 1, "senderId": 123, "content": "안녕"}
	stompClient.send("/app/chat/send", {}, JSON.stringify({  
		roomId: roomId
		, senderId: sessionMemberNumber
		, receiverId: receiverId
		, content: content
	}));
	
	// 채팅내용 입력창 초기화
	$(".chat-main div.chat-input-area input:eq(0)").val("");
	
}

// 메시지 받기
function showMessage(msg) {
	const box = $(".chat-main .chat-messages");
	
	const msgDate = new Date(msg.createdAt);
	const currentDateKey = getDateKey(msgDate);

	// 메세지 oo:oo 로 수정
	const timeString = msgDate.getHours() + ":"+String(msgDate.getMinutes()).padStart(2,'0');
	
	
	getNameByMemberNumber(msg.senderId, function(result) {

		// 채팅 날짜가 바뀌었으면 구분선 출력
		if(lastMessageDate != currentDateKey) {
			box.append(renderDateDivider(msgDate));
			lastMessageDate = currentDateKey;
		}
		
		let fullName = result.MEMBER_NAME;
					
		let firstName = fullName.charAt(0);
		
		let div = "";
		
		// 내가 보낸 메시지일 때
		if(Number(msg.senderId) === Number(sessionMemberNumber)) {
			div = `<div class="message mine new">
						<div class="message-avatar">${firstName}</div>
						<div class="message-content">
							<div class="message-author">나</div>
							<div class="message-bubble">${msg.content}</div>
							<div class="message-time">${timeString}</div>
						</div>
					</div>`;
		}
		else { // 상대방이 보낸 메시지일 때
			div = `<div class="message new">
						<div class="message-avatar">${firstName}</div>
						<div class="message-content">
							<div class="message-author">${fullName}</div>
							<div class="message-bubble">${msg.content}</div>
							<div class="message-time">${timeString}</div>
						</div>
					</div>`;
		}
		
		// DOM 객체로 만들어야 애니메이션 제어 가능
		let $newMsg = $(div);
		box.append($newMsg);
		
		setTimeout(() => {
			$newMsg.removeClass("new");
		}, 400);
		
		box.scrollTop(box[0].scrollHeight);
		
	});
	
	
	/*// 내가 보낸 메시지일 때
	if(Number(msg.senderId) === Number(sessionMemberNumber)) {
		
		// 학번으로 이름 가져오기
		//let fullName = null;
		getNameByMemberNumber(msg.senderId, function(result) {
			let fullName = result.MEMBER_NAME;
			
			let firstName = fullName.charAt(0);

			let div = `<div class="message mine new">
							<div class="message-avatar">${firstName}</div>
							<div class="message-content">
								<div class="message-author">나</div>
								<div class="message-bubble">${msg.content}</div>
								<div class="message-time">${timeString}</div>
							</div>
						</div>`;
			box.append(div);
			
			// 애니메이션 끝난 뒤 클래스 제거
			setTimeout(() => {
			    $newMsg.removeClass("new");
			}, 400);
		})
	}
	else { // 상대방이 보낸 메시지일 때

		// 학번으로 이름 가져오기
		//let fullName = null;
		getNameByMemberNumber(msg.senderId, function(result) {
			let fullName = result.MEMBER_NAME;

			let firstName = fullName.charAt(0);

			let div = `<div class="message new">
							<div class="message-avatar">${firstName}</div>
							<div class="message-content">
								<div class="message-author">${fullName}</div>
								<div class="message-bubble">${msg.content}</div>
								<div class="message-time">${timeString}</div>
							</div>
						</div>`;
			box.append(div);
			
			// 애니메이션 끝난 뒤 클래스 제거
			setTimeout(() => {
			    $newMsg.removeClass("new");
			}, 400);
		})
	}
	
	box.scrollTop(box[0].scrollHeight);*/
}


// 기존 채팅내역(메세지) 불러오기 함수
function loadChatMessages(roomNum) {
	let param = {
		roomId: roomNum
	}
	
	$.ajax({
		type: "GET"
		, url: "getChatMessages"
		, data: param
		, success: function(result) {
			let box = $(".chat-main .chat-messages");
			box.empty();
			
			// 방 들어올 때 날짜 초기화
			lastMessageDate = null;
			
			for(let msg of result) {
				// 내가 보낸 메세지일 때
				
				showMessage(msg);
				/*if(msg.senderId == sessionMemberNumber) {  
					// 메세지 oo:oo 로 수정
					const date = new Date(msg.createdAt);
					const timeString = date.getHours() + ":"+String(date.getMinutes()).padStart(2,'0');

					// 학번으로 이름 가져오기
					//let fullName = null;
					getNameByMemberNumber(msg.senderId, function(result) {
						//console.log("getNameByMemberNumber() 함수 result: "+result.MEMBER_NAME);
						let fullName = result.MEMBER_NAME;

						//console.log("학번으로 가져온 이름: "+fullName);

						let firstName = fullName.charAt(0);

						let div = `<div class="message mine">
										<div class="message-avatar">${firstName}</div>
										<div class="message-content">
											<div class="message-author">나</div>
											<div class="message-bubble">${msg.content}</div>
											<div class="message-time">${timeString}</div>
										</div>
									</div>`;
						box.append(div);
					})
					
				}
				// 상대가 보낸 메세지일 때
				else {
					// 메세지 oo:oo 로 수정
					const date = new Date(msg.createdAt);
					const timeString = date.getHours() + ":"+String(date.getMinutes()).padStart(2,'0');

					// 학번으로 이름 가져오기
					//let fullName = null;
					getNameByMemberNumber(msg.senderId, function(result) {
						let fullName = result.MEMBER_NAME;

						//console.log(fullName);
						let firstName = fullName.charAt(0);

						let div = `<div class="message">
										<div class="message-avatar">${firstName}</div>
										<div class="message-content">
											<div class="message-author">${fullName}</div>
											<div class="message-bubble">${msg.content}</div>
											<div class="message-time">${timeString}</div>
										</div>
									</div>`;
						box.append(div);
					})
				}*/
			}
			
			//box.scrollTop(box[0].scrollHeight);
		}
		, error: function(err) {
			console.log("메세지를 조회하는 데 실패: "+err)
		}
	});
}

/////////////////////////////////////////////////////////////////////////////

// 채팅방 목록 전체 조회 함수
function getChattingRoomList() {
	// 채팅방 목록 보이기
	$.ajax({
		type: "GET"
		, url: "getChattingRoomList"
		, success: function(result) {
			//console.log(result);
			let container = $(".main-content .chat-container .chat-sidebar");
			container.empty();
			
			container.append(`<div class="chat-sidebar-header">
									<h3 style="font-weight: 600;">💬 채팅</h3>
								</div>`);
			
			for(let a of result) {
				let friendName = null;
				let firstName = null; 
				
				let friendNumber = null;
				
				// user1 이 본인일 때 친구는 user2
				if(a.USER1_NUMBER == sessionMemberNumber) {
					friendName = a.USER2_NAME;
					firstName = friendName.charAt(0);
					
					friendNumber = a.USER2_NUMBER;
				}
				// user2 가 본인일 때 친구는 user1
				else if(a.USER2_NUMBER == sessionMemberNumber) {
					friendName = a.USER1_NAME;
					firstName = friendName.charAt(0);
					
					friendNumber = a.USER1_NUMBER;
				}
				
				// null 방 건너뜀
				if(!friendNumber) continue;
				
				let div = `<div class="friend-item" data-friend-number="${friendNumber}">
								<div class="friend-avatar">${firstName}</div>
								<div class="friend-info">
									<div class="friend-name">${friendName}</div>
								</div>
							</div>`;
				
				container.append(div);
			}
		}
	})
}

//////////////////////////////////////////////////////////////////////////////

// 학번으로 학생 검색 함수
function getNameByMemberNumber(member_number, callback) {
	
	let params = {mNum : member_number}
	
	$.ajax({
		type: "GET"
		, data: params
		, url: "getNameByMemberNumber"
		, success: function(result) {
			//console.log(result);
			callback(result);
		}
		, error: function(err) {
			console.log("학번으로 회원 조회 실패: "+err);
		}
	})
}



/////////////////////////////////////////////////////////////////////////////
$(function() {
	// 처음 화면 로딩됐을 때 세션에서 학번 js 로 가져오기
	getSessionMemberNumber(function(result) {
		console.log("세션 학번 가져오기 성공(최초): "+result);
		
		// 채팅방 목록 보이기
		getChattingRoomList();
	})

	
	
	//////////////////////////////////////////////////////////////////////////
	// 채팅방 상세보기 (채팅방 목록 중 방 선택시)
	$(document).on("click", ".main-content .chat-container .friend-item", function() {
			
			const friendNumber = $(this).data("friend-number");
			let selectedRoomId = (sessionMemberNumber > friendNumber) 
								? ""+friendNumber+sessionMemberNumber
								: ""+sessionMemberNumber+friendNumber;
								
			// 최초 WebSocket 연결
			// Websocket 연결 후 방 구독 및 메시지 로딩
			connect(function() {
				enterRoom(selectedRoomId);  // 방 변경 및 구독
				loadChatMessages(selectedRoomId);  // 기존 메시지 로딩
			});
			
			
			// 모든 채팅방 active 클래스 제거
			$(".main-content .chat-container .friend-item").removeClass('active');
			
			// 클릭한 채팅방 클래스 active 변경
			$(this).addClass('active');
			
			// 클릭한 채팅방 상대(친구) 이름, 학번 가져오기
			let friendName = $(this).find(".friend-name").text();
			
			// 화면에 친구 이름 표시
			$(".chat-header h3").text(friendName);
		
	})
		
	
	
	//////////////////////////////////////////////////////////////////////////
	// 새 채팅 생성 (새 채팅 시작 눌렀을 때)
	$(document).on("click", "#newChatModal .makeNewChatFriend button", function() {
		let receiverFull = $(this).closest(".makeNewChatFriend").find(".newChatNumberMajor").text().trim();
		let receiverId = receiverFull.split(" · ")[0]; // 새 채팅상대 학번 가져오기
		
		
		// 처음만든사람 + 상대 학번으로 방 이름 설정 (작은 학번부터 앞에 적음)
		let newRoomId = null;
		if(sessionMemberNumber > receiverId) {
			newRoomId = ""+receiverId+sessionMemberNumber;
		}
		else {
			newRoomId = ""+sessionMemberNumber+receiverId;
		}
		
		roomId = newRoomId;
		
		// 채팅방 생성
		connect(function() {
			// 방 구독 + 메시지 로딩
			enterRoom(newRoomId);
			loadChatMessages(newRoomId);
			
			// 새 채팅방 목록 갱신
			getChattingRoomList();
		});
		
		
		// 오라클 FRIENDS 테이블 채팅방 유무 'Y' 로 수정
		let params = {
			myNumber : sessionMemberNumber
			, friendNumber : receiverId
		}
		$.ajax({
			type: "GET"
			, data: params
			, url: "updateFriendsIsExist"
			, success: function(result) {
				if(result === 1) {
					connect(function() {
						enterRoom(newRoomId);
						loadChatMessages(newRoomId);
						getChattingRoomList();
						alert("채팅방 생성을 완료했습니다.");
					})
				}
				else if(result === 0) {
					alert("채팅방이 이미 있습니다.");
				}
				else {
					alert("다시 시도해 주세요");
				}
			}
			, error: function(err) {
				console.log("채팅방 생성 실패: "+err);
			}
		})
	})
	
	
	// 채팅 보내기
	$(".chat-main .chat-input-area button:eq(0)").click(function() {

		let receiver = $(".friend-item.active").data("friend-number");
		//alert(receiver);
		
		if(!receiver) {
			alert("채팅할 사람을 선택하세요");
			$(".chat-input-area input:eq(0)").val("");
			return false;
		}
		
		sendMessage(receiver);
		
	})
	//////////////////////////////////////////////////////////////////////
	
	
	
	
	
	//////////////////////////////////////////////////////////////////////
	// 새 채팅 메뉴에 친구목록 가져오기
	$(".chat-header-actions button:eq(0)").click(function() {
		$.ajax({
			type : "GET"
			, url : "getFriendsList"
			, success : function(result) {
				//alert(result);
				console.log("-----------------")
				
				$("#newChatModal .makeNewChatPossibleList").empty();
				
				for(a of result){
					let firstName = a.MEMBER_NAME.charAt(0);
					//console.log(firstName);
					
					let div = `<div
								style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;"
								class="makeNewChatFriend">
								<div
									style="display: flex; justify-content: space-between; align-items: center;">
									<div style="width: 40px; height: 40px; border-radius: 50%; background: var(--primary); color: white; display: flex; align-items: center; justify-content: center; font-weight: 600;">
										${firstName}
									</div>
									<div>
										<div style="font-weight: 600;" class="newChatName">${a.MEMBER_NAME}</div>
										<div style="color: var(--text-secondary); font-size: 14px;" class="newChatNumberMajor">
											${a.MEMBER_NUMBER} · ${a.MAJOR_NAME}</div>
									</div>
									<button type="button" class="btn btn-primary">채팅 시작</button>
								</div>
							   </div>`;
					
					$("#newChatModal .makeNewChatPossibleList").append(div);
				}
				
			}
			, error : function(err) {
				alert("친구목록 조회 실패 : "+err);
			}
		})
	})
	
	
	// 채팅 화면 - 친구 추가 버튼
	$(document).on("click", "#addFriendModal div:eq(3) button", function() {
		let friendNumberMajor = $(this).closest("div").find(".newFriendNumberMajor").text();
		let fNum = friendNumberMajor.split(" · ")[0]

		let params = {
			myNumber : sessionMemberNumber
			, friendNumber : fNum
		};
		
		console.log("친구 추가 완료: "+params.myNumber+" "+params.friendNumber);
		
		
		$.ajax({
			type: "GET"
			, url: "addFriend"
			, data: params
			, success: function(result) {
				if(result === 1) {
					alert("친구 추가가 완료되었습니다.");
				}
				else if(result === 2) {
					alert("이미 친구관계입니다.");
				}
				else if(result === 3) {
					alert("본인 학번은 친구추가가 불가능합니다.");
				}
				else if(result === 0) {
					alert("다시 시도해 주세요.");
				}
			}
			, error(err) {
				console.log("친구 추가 실패: "+err);
				alert("다시 시도해 주세요");
			}
		})
		
	})
	
	
	
	/////////////////////////////////////////////////////////////////////
	// 채팅 화면 - 친구목록 조회하기
	$("div.chat-header-actions button:eq(2)").click(function() {
		
		$.ajax({
			type : "GET"
			, url : "getFriendsList"
			, success : function(result) {
				//alert(result);
				console.log("-----------------")
				
				$("#friendListModal div:eq(2)").empty();
				
				for(a of result){
					let firstName = a.MEMBER_NAME.charAt(0);
					//console.log(firstName);
					
					let div = '<div style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">';
						div +=		'<div style="display: flex; justify-content: space-between; align-items: center;">';
								
						div +=			'<div style="display: flex; align-items: center; gap: 12px;">';
						div +=				'<div style="width: 40px; height: 40px; border-radius: 50%; background: var(--primary); color: white; display: flex; align-items: center; justify-content: center; font-weight: 600;">';
						div +=					firstName;
						div +=				'</div>';
						div +=				'<div>';
						div +=					'<div style="font-weight: 600;">'+a.MEMBER_NAME+'</div>';
						div +=					'<div style="color: var(--text-secondary); font-size: 14px;">'+a.MEMBER_NUMBER+' · '+a.MAJOR_NAME+'</div>'
						div +=				'</div>';
						div +=			'</div>';
						div +=			'<button type="button" class="btn btn-outline">삭제</button>';
						div +=		'</div>'
						div += '</div>'
					
					$("#friendListModal div:eq(2)").append(div);
				}
				
			}
			, error : function(err) {
				alert("친구목록 조회 실패 : "+err);
			}
		})
		
	})
	
	
	// 친구 삭제 기능
	$(document).on("click", "#friendListModal .friendList button[class='btn btn-outline']", function() {
		//alert("DK")
		
		let friendFull = $(this).closest("div").find("div:eq(4)").text();
		
		let params = {
			myNumber : sessionMemberNumber
			, friendNumber : friendFull.split(" · ")[0]
		}
		
		// 친구 삭제
		$.ajax({
			type: "GET"
			, data: params
			, url: "deleteFriend"
			, success: function(result) {
				if(result === 1) {
					alert("친구 삭제를 완료했습니다.");
					
					// 띄워진 채팅내역 화면 초기화
					let box = $(".chat-main .chat-messages");
					box.empty();
					
					// 띄워진 채팅내역 화면 이름 초기화
					$(".chat-header h3").text("채팅방을 선택해주세요.");
					
					// 채팅방 목록 업데이트
					getChattingRoomList();
					
					// 친구목록 바로 업데이트
					$.ajax({
						type : "GET"
						, url : "getFriendsList"
						, success : function(result) {
							//alert(result);
							console.log("-----------------")
							
							$("#friendListModal div:eq(2)").empty();
							
							for(a of result){
								let firstName = a.MEMBER_NAME.charAt(0);
								//console.log(firstName);
								
								let div = '<div style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">';
									div +=		'<div style="display: flex; justify-content: space-between; align-items: center;">';
											
									div +=			'<div style="display: flex; align-items: center; gap: 12px;">';
									div +=				'<div style="width: 40px; height: 40px; border-radius: 50%; background: var(--primary); color: white; display: flex; align-items: center; justify-content: center; font-weight: 600;">';
									div +=					firstName;
									div +=				'</div>';
									div +=				'<div>';
									div +=					'<div style="font-weight: 600;">'+a.MEMBER_NAME+'</div>';
									div +=					'<div style="color: var(--text-secondary); font-size: 14px;">'+a.MEMBER_NUMBER+' · '+a.MAJOR_NAME+'</div>'
									div +=				'</div>';
									div +=			'</div>';
									div +=			'<button type="button" class="btn btn-outline">삭제</button>';
									div +=		'</div>'
									div += '</div>'
								
								$("#friendListModal div:eq(2)").append(div);
							}
							
						}
						, error : function(err) {
							alert("친구목록 조회 실패 : "+err);
						}
					});
				};
				
			}
			, error(err) {
				console.log("친구삭제 실패: "+err);
			}
		});
	})
	
	
	/////////////////////////////////////////////////////////////////////
	
	
	// 친구 학번으로 검색 및 추가
	$("#addFriendModal form input:eq(0)").on("keypress", function(event) {
		// event.keyCode == 13 은 엔터 키의 코드
		if(event.key === "Enter") {
			event.preventDefault();
			
			
			// 검색 내용을 입력하지 않았을 때
			if($(this).val() == "") {
				alert("검색할 학번을 입력하지 않았습니다.");
				return false;
			}
			
			// 본인 학번으로 검색했을 때
			let myNumber = $("div.user-menu .user-role").text().split(' · ')[0];
			
			if($(this).val() == myNumber) {
				alert("본인의 학번은 검색할 수 없습니다.");
				return false;
			}
			
			
			
			// 입력한 값으로 ajax 실행해 검색
			let param = { searchMemberId : $(this).val().trim() }
			
			$.ajax({
				type : "GET"
				, url : "searchFriends"
				, data : param
				, success : function (result) {
					
					if(result == null || Object.keys(result).length === 0) {
						alert("해당 학번은 존재하지 않습니다.");
						return false;
					}
					
					$("#addFriendModal div:eq(3)").empty();
					
					let div = '<div style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">';
						div += 		'<div style="display: flex; justify-content: space-between; align-items: center;">';
						div += 			'<div class="newFriendInfo">';
						div += 				'<div style="font-weight: 600;" class="newFriendName">'+result.MEMBER_NAME+'</div>';
						div += 				'<div style="color: var(--text-secondary); font-size: 14px;" class="newFriendNumberMajor">'+result.MEMBER_NUMBER+' · '+result.MAJOR_NAME+'</div>';
						div += 			'</div>';
						div += 			'<button type="button" class="btn btn-primary">추가</button>';
						div += 		'</div>';
						div += '</div>';
					
					$("#addFriendModal div:eq(3)").append(div);
					
				}
				, error : function(err) {
					alert("검색 실패 : "+err);
					console.log(err);
				}
			})
			
			$(this).val("");
		}
	})
	
	
})