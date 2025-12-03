/**
 * 
 */

$(function() {
	
	// 채팅 화면에서 친구목록 조회하기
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
						div += 			'<div>';
						div += 				'<div style="font-weight: 600;">'+result.MEMBER_NAME+'</div>';
						div += 				'<div style="color: var(--text-secondary); font-size: 14px;">'+result.MEMBER_NUMBER+' · '+result.MAJOR_NAME+'</div>';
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