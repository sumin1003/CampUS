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
	
	const data = chartData[dataKey];
	if(!data || data.length === 0) {
		return;
	}
	
	// 요청 내용 제목
	const alarmTitle = ""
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
		const isAtt = ""
		if(item.ATTEND_CONDITION != null) {
			isAtt = item.ATTEND_CONDITION;
		}
		
		const div = '<div class="approval-item" id="attendanceAlarm">';
			  div += 	'<div class="approval-header">';
			  div += 		'<div class="approval-info">';
			  div += 			'<h4>'+item.MEMBER_NAME+' - '+alarmTitle+'</h4>';
			  div += 			'<div class="approval-meta">';
			  div += 				'<span>'+item.MEMBER_NUMBER+' · '+item.MAJOR_NAME+'</span> <span style="margin-left: 12px;">'+item.COURSE_NAME;
			  div += 					'('+item.PROFESSOR_NAME+')</span> <span style="margin-left: 12px;">'+item.DATE+' '+isAtt+'</span>';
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


/////////////////////////////////////////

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

// 페이지 로드 완료 후 실행
document.addEventListener('DOMContentLoaded', function() {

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
