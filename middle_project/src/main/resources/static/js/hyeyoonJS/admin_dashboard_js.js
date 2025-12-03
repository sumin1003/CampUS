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


$(function() {
	
	
	
})



// 차트 데이터 (DB에서 가져올 구조)
const chartData = {
  department: [
    { label: '컴퓨터공학과', value: 342 },
    { label: '전자공학과', value: 298 },
    { label: '기계공학과', value: 276 },
    { label: '경영학과', value: 318 },
    { label: '영문학과', value: 189 },
    { label: '수학과', value: 156 },
    { label: '물리학과', value: 234 },
    { label: '화학과', value: 267 }
  ],
  semester: [
    { label: '2023-1', value: 120 },
    { label: '2023-2', value: 145 },
    { label: '2024-1', value: 156 },
    { label: '2024-2', value: 134 },
    { label: '2025-1', value: 167 }
  ]
};

// 막대 그래프 생성 함수 (최신 버전)
function createBarChart(containerId, dataKey) {
  const container = document.getElementById(containerId);
  if (!container) {
    console.error(`Container ${containerId} not found`);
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
  // 학과별 학생 분포
  createBarChart('deptChart', 'department');
  
  // 학기별 개설 강의 수
  createBarChart('semesterChart', 'semester');
  
  console.log('📊 차트 생성 완료!');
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
