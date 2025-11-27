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