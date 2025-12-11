function showTab(tabName) {
	document.querySelectorAll('.tab-content').forEach(tab => {
		tab.classList.remove('active');
	});
	document.querySelectorAll('.tab-button').forEach(btn => {
		btn.classList.remove('active');
	});

	document.getElementById(tabName + '-tab').classList.add('active');
	event.target.classList.add('active');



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
			  div += 					'('+item.PROFESSOR_NAME+')</span> <span style="margin-left: 12px;">'+item.APPLY_DATE+' '+isAtt+'</span>';
			  div +=			'</div>';
			  div += 		'</div>';
			  div += 	'</div>';
			  div +=	'<div class="approval-reason">';
			  div +=		'<strong>사유:</strong> '+item.FILE_REASON;
			  div +=	'</div>';
			  div +=	'<div class="document-preview">📄 '+item.FILE_ORIGIN+'</div>';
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






///////////////////////////////////////////

// 화면 로딩
$(function() {
	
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

					alert("출결 승인이 정상적으로 처리되었습니다.");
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
					
					
					alert("출결 승인이 정상적으로 처리되었습니다.");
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
	
	
	// 개설강의 관리 - 선택한 학기의 전체, 교양, 전공 강의 수 조회
	$("#semesterSelect").change(function() {
		
		let selectedSemester = $(this).val();
		
		let params = {
			semester : selectedSemester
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
		
		// 해당 학기 강의 전체 조회하기
		$.ajax({
			type: "GET"
			, data: params
			, url: "getCourseListBySemester"
			, success: function (result) {
				
				let container = $("#semester-tab .card-body .table-wrapper tbody");
				container.empty();
				
				for(let a of result) {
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
								<td>${a.TOTAL_STUDENT}/50</td>
								<td>${a.OPEN_TIME}</td>
								<td>${a.OPEN_CLASSROOM}</td>
								<td>
									<button class="btn btn-sm btn-outline">수정</button>
									<button class="btn btn-sm btn-danger">삭제</button>
								</td>
							</tr>`
							
					container.append(tr);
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
		bar.style.height = `${heightPercent}%`;

		// 전체 툴팁 (호버시 정보)
		bar.title = `${item.label}: ${item.value}명`;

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
	
	
	
	// 학생정보 수정 - 학과 선택지 조회
	$.ajax({
		type: "GET"
		, url: "getMajorList"
		, success: function(result) {
			
			$("#student-tab select[name='major_id']").empty();
			let firstOption = '<option value="" selected>전체</option>';
			$("#student-tab select[name='major_id']").append(firstOption);
			
			for(let a of result) {
				let option = '<option value="'+a.major_id+'">'+a.major_name+'</option>';
				
				$("#student-tab select[name='major_id']").append(option);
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
