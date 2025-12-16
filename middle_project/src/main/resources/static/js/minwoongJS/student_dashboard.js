$(document).ready(function() {
	majorCoreCSS();
	postCategoryCSS();

	//전공, 교양 CSS 강제 활성화
	function majorCoreCSS() {
		$(".major-core").each(function() {
			if ($(this).text().trim() == "전공") {
				$(this).addClass("badge badge-primary");
			} else if ($(this).text().trim() == "교양") {
				$(this).addClass("badge badge-warning");
			}
		});
	}

	function postCategoryCSS() {
		$(".post-category").each(function() {
			if ($(this).text().trim() == "동아리") {
				$(this).addClass("badge badge-danger");
			} else if (
				$(this).text().trim() == "질문" ||
				$(this).text().trim() == "대타"
				) {
				$(this).addClass("badge badge-success");
			} else if (
				$(this).text().trim() == "스터디" || 
				$(this).text().trim() == "마타"
				) {
				$(this).addClass("badge badge-primary");
			} else if ($(this).text().trim() == "맛집") {
				$(this).addClass("badge badge-warning");
			}
		});
	}

})