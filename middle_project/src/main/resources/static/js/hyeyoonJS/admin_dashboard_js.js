function showTab(tabName, event) {
	document.querySelectorAll('.tab-content').forEach(tab => {
		tab.classList.remove('active');
	});
	document.querySelectorAll('.tab-button').forEach(btn => {
		btn.classList.remove('active');
	});

	document.getElementById(tabName + '-tab').classList.add('active');
	event.target.classList.add('active');
	
	
	if(tabName === 'stats') {
		animateBars('deptChart');
		animateBars('semesterChart');
	}



	// 요소 가져오기
	const addCourseBtn = document.getElementById("addCourseBtn");
	const importCourseBtn = document.getElementById("importCourseBtn");

	const courseModal = document.getElementById("courseModal");
	const excelModal = document.getElementById("excelModal");

	const closeButtons = document.querySelectorAll(".modal-close");
	// 강의 개설 상세 탭 닫기 버튼
	const closeButton2 = document.querySelectorAll(".btn-outline");

	// 강의 개설 모달 열기
	addCourseBtn.addEventListener("click", () => {
		courseModal.classList.add("active");
	});

	// 엑셀 모달 열기
	importCourseBtn.addEventListener("click", () => {
		excelModal.classList.add("active");
	});

	// 닫기 버튼
	closeButtons.forEach(btn => {
		btn.addEventListener("click", () => {
			btn.closest(".modal").classList.remove("active");
		});
	});
	
	// 강의 개설 상세 탭 닫기 버튼
	closeButton2.forEach(btn => {
		btn.addEventListener("click", () => {
			btn.closest(".modal").classList.remove("active");
		});
	});

	// 모달 바깥 클릭 시 닫기
	document.addEventListener("click", (e) => {
		if (e.target.classList.contains("modal")) {
			e.target.classList.remove("active");
		}
	});

}



////////////////////////////////////////////

// 출결, 휴학 승인 관리 

// 승인요청 데이터
const allowData = {
	
	attendance:     [], // 출결 승인요청 데이터
	takeAYear:      [], // 휴학 승인요청 데이터
	returnToSchool: [] // 복학 승인요청 데이터
	
}

// 승인요청 알람 생성 함수
function createAlarm(alarmId, dataKey) {
	
	const container = $("#approval-tab div:eq(0)")
	if(!container) {
		console.error(`Container ${alarmId} not found`); 
		return;
	}
	
	const data = allowData[dataKey];
	if(!data || data.length === 0) {
		return;
	}
	
	// 요청 내용 제목
	let alarmTitle = ""
	switch(dataKey) {
		case("attendance"):
			alarmTitle = "출석 인정 요청"
			break;
		case("takeAYear"):
			alarmTitle = "휴학 신청"
			break;
		case("returnToSchool"):
			alarmTitle = "복학 신청"
			break;
	}
	
	
	data.forEach((item, index) => {
		
		// 출석인정 요청일 경우 지각/결석 상태, 휴학및복학 요청일 경우 ""
		let isAtt = ""
		if(alarmTitle == "출석 인정 요청") {
			isAtt = item.ATTEND_CONDITION;
		}
		
		let div = '<div class="approval-item attendanceAlarm">';
			  div += 	'<div class="approval-header">';
			  div += 		'<div class="approval-info">';
			  div += 			'<h4>'+item.MEMBER_NAME+' - '+alarmTitle+'</h4>';
			  div += 			'<div class="approval-meta">';
			  div += 				'<span>'+item.MEMBER_NUMBER+' · '+item.MAJOR_NAME+'</span> <span style="margin-left: 12px;">'+item.COURSE_NAME;
			  div += 					'('+item.PROFESSOR_NAME+')</span> <span style="margin-left: 12px;">'+item.APPLY_DATE+' ['+isAtt+']</span>';
			  div +=			'</div>';
			  div += 		'</div>';
			  div += 	'</div>';
			  div +=	'<div class="approval-reason">';
			  div +=		'<strong>사유:</strong> '+item.FILE_REASON;
			  div +=	'</div>';
			  div +=	'<a href="'+item.FILE_SAVEPATH+'" class="document-preview" download="'+item.FILE_ORIGIN+'">📄 '+item.FILE_ORIGIN+'</a>';
			  div += 	'<div class="approval-actions" style="margin-top: 16px;">';
			  div += 		'<button class="btn btn-primary">승인</button>';
			  div +=		'<button class="btn btn-outline">반려</button>';
			  div += 	'</div>';
			  div += '</div>';
			  
			  
		container.append(div);
	});
}


/////////////////////////////////////////////////////////////////

// 개설강의 관리 

// 현재 학기 구하기
let now = new Date();
let selectedSemester = (now.getMonth() + 1 < 9)
					  ? now.getFullYear()+"-"+1 
					  : now.getFullYear()+"-"+2;

// 테이블, 페이징 모두 처리하는 함수
function loadCourseList(selectedSemester, currentPage) {
	
	let params = {
		semester : selectedSemester
		, page: currentPage
	}
	
	$.ajax({
		type: "GET"
		, url: "getCourseListBySemesterPaging"
		, data: params
		, success: function(result) {
			
			console.log(result);
			
			renderCourseTable(result.list);  // 테이블 그리기
			renderPaging(result, selectedSemester);  // 페이징 그리기
			
		}
		, error(err) {
			console.log("개설강의 페이지 포함 생성 실패: "+err);
		}
	});
}

// 테이블 렌더링 함수
function renderCourseTable(list) {
	let tableContainer = $("#semester-tab .table-wrapper table tbody");
	tableContainer.empty();
	
	for(let a of list) {
		let major_core = (a.MAJOR_CORE === '전공')
						? `<span class="badge badge-primary">${a.MAJOR_CORE}</span>`
						: `<span class="badge badge-tertiary">${a.MAJOR_CORE}</span>`
		let tr = `<tr>
					<td><input type="checkbox"></td>
					<td>${a.COURSE_ID}</td>
					<td>${a.COURSE_NAME}</td>
					<td>${a.PROFESSOR_NAME}</td>
					<td>${a.MAJOR_NAME}</td>
					<td>${major_core}</td>
					<td>${a.COURSE_CREDIT}</td>
					<td>${a.TOTAL_STUDENT}/${a.OPEN_TOTAL_STUDENT}</td>
					<td>${a.OPEN_TIME}</td>
					<td>${a.OPEN_CLASSROOM}</td>
					<td>
						<button class="btn btn-sm btn-outline">수정</button>
						<button class="btn btn-sm btn-danger">삭제</button>
					</td>
				</tr>`;

		tableContainer.append(tr);
	}
	
}

// 페이징 버튼 생성 함수 (result hashMap 전체 가져옴)
function renderPaging(pagingData, selectedSemester) {
	let pageContainer = $("#coursePaging");
	pageContainer.empty();
	
	// 현재 페이지가 문자ㅏ열로 올 수도 있으니 안전하게 숫자로 변환
	let totalPage = pagingData.pageTotalCount;
	let currentPage = parseInt(pagingData.currentPage, 10) || 1;
	let startPage = pagingData.startPage;
	let endPage = pagingData.endPage;
	let hasPrev = pagingData.hasPrev;
	let hasNext = pagingData.hasNext;
	
	
	// < 이전 블록
	if(hasPrev) {
		let prevPage = startPage - 1;
		let btn = `<button class="btn btn-outline pageBtn" onclick="loadCourseList('${selectedSemester}', ${prevPage})">
						&lt;
					</button>`;
		pageContainer.append(btn);
	}
	
	
	for(let i=startPage; i<=endPage; i++) {
		let button = "";
		
		if(i === currentPage) {
			// 현재 페이지는 활성 스타일, 클릭 불가 혹은 noop
			button = `<button class="btn btn-primary pageBtn" disabled>${i}</button>`;
		}
		else {
			button = `<button class="btn btn-outline pageBtn" onclick="loadCourseList('${selectedSemester}', ${i})">
						${i}
					  </button>`;
		}

		pageContainer.append(button);
	}
	
	if(hasNext) {
		let nextPage = endPage+1;
		let btn = `<button class="btn btn-outline pageBtn" onclick="loadCourseList('${selectedSemester}', ${nextPage})">
						&gt;
				   </button>`;
		pageContainer.append(btn);
	}
	
}



///////////////////////////////////////////

// 화면 로딩
$(function() {
	
	// 출결 증빙서류 보기
	/*$(document).on("click", ".attendanceAlarm .document-preview", function() {
		alert("FJK");
	})*/
	
	// 출결 승인 버튼
	$(document).on("click", ".attendanceAlarm .approval-actions .btn-primary", function() {

		let parent = $(this).closest(".attendanceAlarm");
		let mNum = parent.find(".approval-meta span:eq(0)").text().split(" · ")[0];
		let aDate = parent.find(".approval-meta span:eq(2)").text().split(" ")[0];

		let params = {
			member_number : mNum
			, attend_date : aDate
		}
		//alert(params.member_number+" "+params.attend_date);
		
		$.ajax({
			type: "GET"
			, data: params
			, url: "updateAttendanceY"
			, success: function(result) {
				if (result === 1) {
					
					// 승인 대기 목록 데이터 배열에서 해당 목록 삭제
					allowData["attendance"] = allowData["attendance"].filter(item => 
						!(item.MEMBER_NUMBER == mNum && item.APPLY_DATE === aDate)
					);
					
					// 승인 대기 목록 다시 조회
					const container = $("#approval-tab div:eq(0)")
					container.empty();
					createAlarm("approval-tab", "attendance");
					
					// 대기중인 승인 목록 개수 -1 하기 (맨 위)
					let totalAllow = $(".main-content div.stat-value:eq(1)").text();
					$(".main-content div.stat-value:eq(1)").text(totalAllow-1);

					alert("출결 승인 처리가 정상적으로 처리되었습니다.");
				}
				else {
					alert("다시 시도해 주세요");
				}
			}
			, error: function(err) {
				console.log("출결 승인 실패: "+err);
			}
		})
		
	})


	// 출결 반려 버튼
	$(document).on("click", ".attendanceAlarm .approval-actions .btn-outline", function() {
		
		let parent = $(this).closest(".attendanceAlarm");
		let mNum = parent.find(".approval-meta span:eq(0)").text().split(" · ")[0];
		let aDate = parent.find(".approval-meta span:eq(2)").text().split(" ")[0];
		
		let params = {
			member_number : mNum
			, attend_date : aDate
		}
		//alert(params.member_number+" "+params.attend_date);
		
		$.ajax({
			type: "GET"
			, data: params
			, url: "updateAttendanceR"
			, success: function(result) {
				if (result === 1) {
					// 승인 대기 목록 데이터 배열에서 해당 목록 삭제
					allowData["attendance"] = allowData["attendance"].filter(item => 
						!(item.MEMBER_NUMBER == mNum && item.APPLY_DATE === aDate)
					);
	
					// 승인 대기 목록 다시 조회
					const container = $("#approval-tab div:eq(0)");
					container.empty();
					createAlarm("approval-tab", "attendance");
					
					// 대기중인 승인 목록 개수 -1 하기 (맨 위)
					let totalAllow = $(".main-content div.stat-value:eq(1)").text();
					$(".main-content div.stat-value:eq(1)").text(totalAllow-1);
					
					
					alert("출결 반려 처리가 정상적으로 처리되었습니다.");
				}
				else {
					alert("다시 시도해 주세요");
				}
			}
			, error: function(err) {
				console.log("출결 반려 실패: "+err);
			}
		})
		
	})
	
	

	// 학생정보 수정
	$("#student-tab button:eq(0)").click(function() {
		let param = { searchStdNum : $("#student-tab input:eq(0)").val() };
		//alert(param.searchStdNum);
		
		$.ajax({
			type: "GET"
			, url: "searchStudentInfo"
			, data: param
			, success: function(result) {

				if(result.member_number == null) {
					alert("해당 학번은 존재하지 않습니다.");
					return false;
				}
				
				alert("학생정보 조회 성공");
				
				$("#student-tab input[name='student_num']").val(result.member_number);
				$("#student-tab input[name='student_name']").val(result.member_name);
				$("#student-tab select[name='major_id']").val(result.major_id);
				$("#student-tab select[name='student_ay']").val(result.member_ay);
				$("#student-tab select[name='student_condition']").val(result.member_condition);
				$("#student-tab input[name='student_phone']").val(result.member_phone);
				
			}
			, error : function(err) {
				alert("검색 실패 : "+err);
				console.log(err);
			}
		})
	})
	
	
	// 학생정보 수정하기
	$("#student-tab button:eq(1)").click(function(evt) {
		
		evt.preventDefault();
		
		if ($("#student-tab input[name='student_id']").val() == "") {
			alert("수정할 학생 정보가 없습니다.");
			return false;
		}
		
		if($("#student-tab input[name='student_name']").val() 	   == "" || 
			   $("#student-tab select[name='major_id']").val() 		   == "" ||
		   	   $("#student-tab select[name='student_ay']").val() 	   == "" ||
		   	   $("#student-tab select[name='student_condition']").val() == "" ||
		       $("#student-tab input[name='student_phone']").val()     == "") {
			
			alert("학생 정보가 올바르게 입력되지 않았습니다.");
			return false;
		   }
		
		let params = {
			member_number : parseInt($("#student-tab input[name='student_num']").val().trim(), 10)
			, member_name : $("#student-tab input[name='student_name']").val()
			, major_id : $("#student-tab select[name='major_id']").val()
			, member_ay : $("#student-tab select[name='student_ay']").val()
			, member_condition : $("#student-tab select[name='student_condition']").val()
			, member_phone : $("#student-tab input[name='student_phone']").val()
		}
		
		$.ajax({
			type: "GET"
			, data: params
			, url: "updateStudentInfo"
			, success : function(result) {
				
				if(result === 1) {

					alert("학생 정보 수정 완료");
					
					$("#student-tab input[name='student_num']").val("");
					$("#student-tab input[name='student_name']").val("");
					$("#student-tab select[name='major_id']").val("");
					$("#student-tab select[name='student_ay']").val("");
					$("#student-tab select[name='student_condition']").val("");
					$("#student-tab input[name='student_phone']").val("");
				}
				else {
					alert("다시 시도해 주세요");
				}
				
			}
			, error : function(err) {
				console.log("학생정보 수정 실패 : "+err);
			}
		})
		
		
	})
	
	
	// 로딩 후 현제 학기 강의 전체 조회하기 (기본 1페이지부터 로딩)
	loadCourseList(selectedSemester, 1);
	
	
	// 개설강의 관리 - 선택한 학기의 전체, 교양, 전공 강의 수 조회
	$("#semesterSelect").change(function() {
		
		let selectedSemester = $(this).val();
		// 해당 학기 강의 전체 조회하기 (기본 1페이지부터 로딩)
		loadCourseList(selectedSemester, 1);
		
		let params = {
			semester : selectedSemester
			, page : 1
		}
		
		// 전체, 전공, 교양 강의 수 조회하기
		$.ajax({
			type: "GET"
			, data: params
			, url: "getTotalCourseBySemester"
			, success: function(result) {
				console.log(result);
				// 총 개설 강의
				$("#semester-tab .semester-stats .stat-value:eq(0)").text(result.TOTAL_COURSE+"개")
				// 전공 개수
				$("#semester-tab .semester-stats .stat-value:eq(1)").text(result.MAJOR+"개")
				// 교양 개수
				$("#semester-tab .semester-stats .stat-value:eq(2)").text(result.GENERAL+"개")
	
			}
			, error: function(err) {
				console("학기별 개설강의 수 조회 실패: "+err);
			}
		})

		// 페이지 쪽수 클릭시 다시 로드
		$(document).on("click", ".pageBtn", function() {
			let page = $(this).data("page");
			loadCourseList(page);
		})
	});
	
	
	let searchCourseForm = $("#semester-tab .card-body .filter-section");
	
	// 강의 검색하기
	$("#semester-tab .card-body .filter-group:eq(3) button:eq(0)").click(function() {
		
		let selectedSemester = $("#semesterSelect").val();
		
		//let selectedAy = searchCourseForm.find("select:eq(2)").val();
		//let ay = ayRaw? now.getFullYear() - parseInt(ayRaw, 10) + 1 : null;
		
		let params = {
			semester : selectedSemester
			, page: 1
			, major_id : searchCourseForm.find("select:eq(0)").val()
			, major_core : searchCourseForm.find("select:eq(1)").val()
			//, member_ay : ay
			, searchDetail : searchCourseForm.find("input:eq(0)").val()
		}
		
		$.ajax({
			type: "GET"
			, data: params
			, url: "getCourseListBySemesterPaging"
			, success: function(result) {
				console.log(result);
				if(!result.list || result.list.length === 0) {
					alert("검색된 강의가 없습니다.");
					return false;
				}
				
				renderCourseTable(result.list);
				renderPaging(result, params.semester);
			}
			, error(err) {
				console.log("강의 검색 실패: "+err);
			}
		})
		
	})
	
	// 강의 검색 초기화
	$("#semester-tab .card-body .filter-group:eq(3) button:eq(1)").click(function() {
		searchCourseForm.find("select:eq(0)").val("");
		searchCourseForm.find("select:eq(1)").val("");
		searchCourseForm.find("input:eq(0)").val("");
	})
	
	

	// 강의 추가 - 강의추가버튼 누르면 폼 리셋(초기화)
	let formContainer = $("#courseModal .modal-body");
	
	$("#semester-tab .card-header button:eq(1)").click(function() {
		formContainer.find("input:eq(0)").val("");  // 강의코드
		formContainer.find("input:eq(1)").val("");  // 강의명
		formContainer.find("select:eq(0)").val(""); // 학과코드
		
		// 교수 선택지 초기화
		formContainer.find("select:eq(1)").empty();
		let firstOption = `<option value="">선택하세요</option>`;
		
		formContainer.find("select:eq(1)").append(firstOption);
		
		formContainer.find("select:eq(2)").val(""); // 전공 or 교양
		formContainer.find("select:eq(3)").val(""); // 이수학점
		formContainer.find("input:eq(2)").val("");  // 수강정원
		formContainer.find("input:eq(4)").val("");  // 강의실
		
		//formContainer.find()
		
	})
	

	// 강의 추가 - 학과 선택에 따른 교수 선택지 조회
	$("#courseModal .modal-body select:eq(0)").change(function() {
		
		let param = {
			major_id : $(this).val()
		}
		
		$.ajax({
			type: "GET"
			, data: param
			, url: "searchProfByMajorId"
			, success: function(result) { // 교수 리스트

				let professorSelect = formContainer.find("select:eq(1)");
				professorSelect.empty();
				
				let firstOption = `<option value="">선택하세요</option>`;
				professorSelect.append(firstOption);
				
				for(let a of result) {
					let option = `<option value="${a.member_number}">${a.member_name}</option>`
					
					professorSelect.append(option);
				}
				
				$("#courseModal .modal-body input:eq(0)").val($("#courseModal .modal-body select:eq(0)").val());
			}
			, error: function(error) {
				console.log("학과코드로 교수 조회 실패: "+error);
			}
		});
	})
	
	
	// 강의코드가 존재할 경우 강의명 자동 채워짐
	$("#courseModal .modal-body input:eq(0)").change(function() {
		// COURSE 테이블에 해당 강의 코드가 있는지 확인
		
		let courseParam = {
			course_id : $("#courseModal .modal-body input:eq(0)").val()
			, major_id : null
			, course_name : null
			, course_credit : 0
			, major_core : null
		}
		
		$.ajax({
			type: "GET"
			, url: "checkCourseIdAndGetCourseVO"
			, data: courseParam
			, success: function(result) { 
				if(result != null) {
					$("#courseModal .modal-body input:eq(1)").val(result.course_name)
				}
			}
			, error: function(err) {
				console.log("강의 조회 실패: "+err);
			}
		})
	})
	
	
	// 강의 시간 추가 
	$("#courseModal .time-selector button:eq(0)").click(function(evt) {
		evt.preventDefault();
		
		if(formContainer.find(".time-selector select").val() == "" ||
			formContainer.find("input:eq(5)").val() == "" ||
		 	formContainer.find("input:eq(6)").val() == "" ||
			
			formContainer.find("input:eq(5)").val() > formContainer.find("input:eq(6)").val()) {
				alert("시간 등록이 잘못되었습니다.");
				return false;
			}
		
		let openTimeString = formContainer.find(".time-selector select").val()+" "
							+formContainer.find("input:eq(5)").val()+"~"
							+formContainer.find("input:eq(6)").val();
							
		let selectedTimeContainer = $("#courseModal .selected-times");
		
		let span = `<span class="time-tag">${openTimeString}
						<button type="button">&times;</button>
					</span>`;
					
		selectedTimeContainer.append(span);
		alert("시간이 추가되었습니다.");
		
	})
	
	// 강의 시간 삭제
	$(document).on("click", "#courseModal .selected-times span button", function() {
		$(this).closest("span").remove();
	})
	
	
	// 강의 추가
	$("#courseModal .modal-footer button:eq(1)").click(function() {
		// 시간 추가 span 감싼 컨테이너
		let selectedTimeContainer = $("#courseModal .selected-times");
		
		let spanCount = selectedTimeContainer.find("span").length;
		
		let totalCourseDays = 16;
		
		let openTimeString = ""
		for(let s=0; s<spanCount; s++) {
			let spanText = selectedTimeContainer.find("span")
							.eq(s)
							.clone()
							.children()
							.remove()
							.end()
							.text()
							.replace(/\s+/g, " ")
							.trim();
			openTimeString += spanText;
			if(s+1 < spanCount) {
				openTimeString += "/";
				totalCourseDays = 32;
			}
		}
		
		// 강의 첫수업 날짜 xxxx-xx-xx => xxxx.xx.xx 로 바꾸기
		let firstDate = formContainer.find("input:eq(7)").val().replaceAll("-", ".");
		
		let courseParams = {
			course_id : formContainer.find("input:eq(0)").val()
			, major_id : formContainer.find("select:eq(0)").val()
			, course_name : formContainer.find("input:eq(1)").val()
			, major_core : formContainer.find("select:eq(2)").val()
			, course_credit : formContainer.find("select:eq(3)").val()
		}
		
		console.log(courseParams);
		
		
		// COURSE 테이블에 해당 강의 코드가 있는지 확인
		$.ajax({
			type: "GET"
			, url: "checkCourseId"
			, data: courseParams
			, success: function(result) { // 강의 존재하면 1, 강의 존재하는데 강의명이 다르면 2, 강의 존재 안하면 3

				let open_courseParams = {
					course_id : courseParams.course_id 
					, member_number : formContainer.find("select:eq(1)").val()		
					, open_semester : formContainer.find("input:eq(3)").val()		
					, open_date : firstDate											
					, open_time : openTimeString									
					, open_classroom : formContainer.find("input:eq(4)").val()		
					, open_total_days : totalCourseDays								
					, open_total_student : formContainer.find("input:eq(2)").val() 
				}

				let courseOpenCourseParams = {
					course_id : courseParams.course_id // course, open_course 데이터
					
					, major_id : courseParams.major_id  			// course 데이터
					, course_name : courseParams.course_name		// course 데이터
					, major_core : courseParams.major_core			// course 데이터
					, course_credit : courseParams.course_credit	// course 데이터
					
					, member_number : open_courseParams.member_number		// open_course 데이터
					, open_semester : open_courseParams.open_semester		// open_course 데이터
					, open_date : firstDate									// open_course 데이터
					, open_time : openTimeString							// open_course 데이터
					, open_classroom : open_courseParams.open_classroom		// open_course 데이터
					, open_total_days : totalCourseDays						// open_course 데이터
					, open_total_student : open_courseParams.open_total_student  // open_course 데이터
				}
				

				// 강의가 존재할 경우 강의코드, 강의명이 COURSE 테이블 데이터와 같아야 함
				// OPEN_COUSE 에 추가
				if(result === 1) {
					$.ajax({
						type: "GET"
						, data: open_courseParams
						, url: "insertOpenCourse"
						, success: function(result) {
							if(result === 1) {
								alert("강의 개설이 완료되었습니다.");
							}
							else {
								alert("다시 시도해 주세요");
							}
						}
						, error: function(err) {
							console.log("강의 개설 실패: "+err);
						}
					})
					
				}
				else if(result === 2) {  // 다르면 오류
					alert("이미 존재하는 강의코드로 입력한 강의명이 맞지 않습니다.")
				}
				else if(result === 3) { // 강의가 존재하지 않을 경우 COURSE, OPEN_COURSE 테이블 모두에 insert 해야 함
					
					if(confirm("새로운 강의코드입니다. 강의를 새로 추가하시겠습니까?")) {
						
						// COURSE, OPEN_COURSE 테이블 모두에 insert
						$.ajax({
							type: "GET"
							, url: "insertCourseAndOpenCourse"
							, data: courseOpenCourseParams
							, success: function(result) {
								if(result === 2) {
									alert("강의 개설이 완료되었습니다.");
								}
								else {
									alert("다시 시도해 주세요");
								}
							}
							, error: function(err) {
								console.log("강의 개설 실패: "+err);
							}
						})
					}
					
				}

				
			}
		})
		
	})
	
	
	
})



///////////////////////////////////////////

// 차트 데이터 (DB에서 가져올 구조)
const chartData = {

	department: [], // 첫번째 차트 데이터
	semester: []    // 두번째 차트 데이터

};

// 막대 그래프 생성 함수 (최신 버전)
function createBarChart(containerId, dataKey) {  // containerId : 'deptChat', 'semesterChat' id값 / dataKey : 'department', 'semester' chartData의 키
	
	const container = document.getElementById(containerId);
	if (!container) {
		console.error(`Container ${containerId} not found`);  // #deptChat div 없으면 에러 로그
		return;
	}

	const data = chartData[dataKey];
	if (!data || data.length === 0) {
		container.innerHTML = '<div style="padding: 20px; text-align: center; color: var(--text-secondary);">데이터가 없습니다.</div>';
		return;
	}

	// 최대값 계산
	const maxValue = Math.max(...data.map(item => item.value));

	// 기존 내용 초기화
	container.innerHTML = '';

	// 각 막대 생성
	data.forEach((item, index) => {
		// 높이 % 계산 (최대 95% 제한)
		const heightPercent = Math.min((item.value / maxValue) * 95, 95);

		// 막대 div
		const bar = document.createElement('div');
		bar.className = 'bar-chart-bar';
		
		bar.dataset.height = heightPercent + "%";

		// 전체 툴팁 (호버시 정보)
		bar.title = `${item.label}: ${item.value}`;

		// 값 표시
		const valueSpan = document.createElement('span');
		valueSpan.className = 'bar-chart-bar-value';
		valueSpan.textContent = item.value;

		// 학과명 라벨 (CSS에서 호버시 자동 확장)
		const labelSpan = document.createElement('span');
		labelSpan.className = 'bar-chart-bar-label';
		labelSpan.textContent = item.label; // 전체 이름 그대로!

		// 구성 요소 추가
		bar.appendChild(valueSpan);
		bar.appendChild(labelSpan);
		container.appendChild(bar);
		
	});
}

function animateBars(containerId) {
	const bars = document.querySelectorAll(`#${containerId} .bar-chart-bar`);
	
	bars.forEach(bar => {
		bar.style.height = "0%";

		// 애니메이션
		requestAnimationFrame(() => {
			bar.style.height = bar.dataset.height;
		});
	})
}


////////////////////////////////////////////////////////////



// 페이지 로드 완료 후 실행
document.addEventListener('DOMContentLoaded', function() {
	
	// 승인 대기 목록 생성
	$.ajax({
		type: "GET"
		, url: "getAllowAttendanceList"
		, success: function(result) {  // 출석 승인 대기목록
			
			createAlarm.attendance = [];
			
			for(const a of result) {
				
				const params = {
					MEMBER_NAME : a.MEMBER_NAME
					, MEMBER_NUMBER : a.MEMBER_NUMBER
					, MAJOR_NAME : a.MAJOR_NAME
					, COURSE_NAME : a.COURSE_NAME
					, PROFESSOR_NAME : a.PROFESSOR_NAME
					, APPLY_DATE : a.APPLY_DATE
					, ATTEND_CONDITION : a.ATTEND_CONDITION
					, FILE_REASON : a.FILE_REASON
					, FILE_ORIGIN : a.FILE_ORIGIN
					, FILE_SAVEPATH : a.FILE_SAVEPATH
					, FILE_MD5 : a.FILE_MD5
				}
				
				allowData.attendance.push(params);
			}
			
			createAlarm("approval-tab", "attendance");
			console.log("출석 인정 승인 대기 목록 조회 완료")
			
		}
		, error(err) {
			console.log("출석 승인 대기목록 조회 실패: "+err);
		}
	})
	
	
	
	// 학생정보 수정 - 학과 선택지 조회 / 개설강의 관리 - 학과 선택지 조회 / 개설강의 관리 - 강의 추가 학과 선택지 조회
	$.ajax({
		type: "GET"
		, url: "getMajorList"
		, success: function(result) {
			
			// 학생정보 수정 - 학과 선택지 조회
			let studentInfoContainer = $("#student-tab select[name='major_id']");
			studentInfoContainer.empty();

			// 개설강의 관리 - 학과 선택지 조회
			let searchCourseInfo = $("#semester-tab .card-body .filter-group:eq(0) select");
			searchCourseInfo.empty();
			
			// 개설강의 관리 - 강의 추가 학과 선택지 조회
			let addCourseInfo = $("#courseModal .modal-body select:eq(0)");
			addCourseInfo.empty();

			
			let firstOption = '<option value="" selected>전체</option>';
			studentInfoContainer.append(firstOption);
			searchCourseInfo.append(firstOption);
			
			firstOption = '<option value="" selected>선택해주세요</option>';
			addCourseInfo.append(firstOption);
			
			
			for(let a of result) {
				if(a.major_name === '교양') {
					continue;
				}
				let option = '<option value="'+a.major_id+'">'+a.major_name+'</option>';
				
				studentInfoContainer.append(option);
				searchCourseInfo.append(option);
				addCourseInfo.append(option);
			}
			
		}
	})
	
	

	// 학과별 학생 분포 차트 데이터 가져오기 및 막대그래프 생성
	$.ajax({
		type: "GET"
		, url: "getDepartmentStatisticsBar"
		, success: function(result) {

			chartData.department = [];  // department 배열 비우기

			for (const a of result) {
				const param = { label: a.MAJOR_NAME, value: a.TOTAL_MEMBER }

				chartData.department.push(param)
			}

			// 학과별 학생 분포
			createBarChart('deptChart', 'department');
			console.log('📊 학과별 학생 분포 차트 생성 완료!');

		}
		, error: function(err) {
			console.log("학과별 학생 분포 차트 데이터 조회 실패")
		}
	})


	// 학기 개설 강의 수 차트 데이터 가져오기 및 막대그래프 생성
	$.ajax({
		type: "GET"
		, url: "getSemesterStaticsBar"
		, success: function(result) {

			chartData.semester = [];  // semester 배열 비우기

			for (const a of result) {
				const param = { label: a.OPEN_SEMESTER, value: a.TOTAL_COURSE }

				chartData.semester.push(param)
			}

			// 학기별 개설 강의 수
			createBarChart('semesterChart', 'semester');
			console.log('📊 학기 개설 강의 수 차트 생성 완료!');

		}
		, error: function(err) {
			console.log("학기 개설 강의 수 차트 데이터 조회 실패")
		}
	})
	
	
	// 전공별 학생 평균 성적
	$.ajax({
		type: "GET"
		, url: "getMajorGradeScoreAvg"
		, success: function(result) {
			
			let tbody = $("#stats-tab div.card:eq(2) table:eq(0) tbody");
			tbody.empty();
			
			result.forEach(function(a) {
				
				let div = `<tr> 
								<td>${a.MAJOR_NAME}</td>
								<td>${a.FIRST_SCORE_AVG}</td>
								<td>${a.SECOND_SCORE_AVG}</td>
								<td>${a.THIRD_SCORE_AVG}</td>
								<td>${a.FOURTH_SCORE_AVG}</td>
						  </tr>`
					
				tbody.append(div);
			})
			
		}
	})

});

/*// AJAX로 서버 데이터 업데이트 (실시간)
async function updateChartsFromServer() {
  try {
	const response = await fetch('/api/stats');
	const stats = await response.json();
    
	// 서버 데이터로 업데이트
	chartData.department = stats.departmentStats || [];
	chartData.semester = stats.semesterStats || [];
    
	// 차트 재생성
	createBarChart('deptChart', 'department');
	createBarChart('semesterChart', 'semester');
    
	console.log('🔄 차트 데이터 업데이트 완료');
  } catch (error) {
	console.error('차트 업데이트 실패:', error);
  }
}

// 30초마다 자동 업데이트 (옵션)
setInterval(updateChartsFromServer, 30000);*/


///////////////////////////////////////////////////////////////////////////


let eventSource = null;

document.addEventListener('DOMContentLoaded', function() {
    const memberNumber = '${MEMBER_NUMBER}';  // 학사팀 직원 번호

    if (memberNumber) {
        // SSE 연결
        eventSource = new EventSource('/attendance/admin/connect/' + memberNumber);

        // 연결 성공
        eventSource.addEventListener('connected', function(e) {
            console.log('✅ 학사팀 SSE 연결 성공');
        });

        // 출석 처리 알림 수신
        eventSource.addEventListener('attendanceApproved', function(e) {
            const attendance = JSON.parse(e.data);
            showToast(attendance.professorName + ' 교수님이 ' + 
                      attendance.memberName + ' 학생의 출석을 처리했습니다');
        });

        // 재연결
        eventSource.onerror = function() {
            eventSource.close();
            setTimeout(() => {
                eventSource = new EventSource('/attendance/admin/connect/' + memberNumber);
            }, 5000);
        };
    }
});

// 토스트 메시지
function showToast(message) {
    let toastContainer = document.querySelector('.toast-container');
    if (!toastContainer) {
        toastContainer = document.createElement('div');
        toastContainer.className = 'toast-container';
        toastContainer.style.cssText = 'position:fixed; top:20px; right:20px; z-index:10000;';
        document.body.appendChild(toastContainer);
    }

    const toast = document.createElement('div');
    toast.className = 'toast';
    toast.style.cssText = 'background:#323232; color:white; padding:16px 24px; border-radius:8px; margin-bottom:10px; box-shadow:0 4px 12px rgba(0,0,0,0.3);';
    toast.textContent = message;
    toastContainer.appendChild(toast);

    setTimeout(() => {
        toast.style.opacity = '0';
        toast.style.transition = 'opacity 0.3s';
        setTimeout(() => toast.remove(), 300);
    }, 3000);
}
