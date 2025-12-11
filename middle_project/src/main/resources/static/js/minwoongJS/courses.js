$(document).ready(function() {
	//화면 실행 되었을 때 모든 강의 List, 페이지 불러오기
	selectCourses();
	paging();

	//검색 input Enter로 키워드 검색 했을 때
	$(".search-input-wrapper input").keyup(function(e) {
		if (e.keyCode == 13) {
			$(this).trigger("enterKey");
		}
	});
	$(".search-input-wrapper input").bind("enterKey", function(e) {
		let searchType = $(".form-select").find(":selected").val()
		let searchKey = $(".search-input-wrapper input").val().trim();

		if (searchType == "default") {
			alert("카테고리를 선택해주세요"); return;
		}
		if (searchKey == "") {
			alert("키워드를 입력해주세요"); return;
		}

		let param = {
			searchType: searchType
			, searchKey: searchKey
		}
		selectCourses(param);
		paging(param);

		$("div[class='grid grid-2']").attr("data-searchtype", searchType)
		$("div[class='grid grid-2']").attr("data-searchkey", searchKey)
	});

	//페이징 구현
	function paging(param) {
		$.ajax({
			type: 'get'
			, url: '/paging'
			, data: param
			, success: function(pageNum) {
				let paginationContainer = ""
				paginationContainer += `<a href="#" class="page-btn">&lt</a>`;
				for (let i = 1; i <= 10; i++) {
					paginationContainer += `<a href="#" class="page-btn">` + i + `</a>`
				}
				paginationContainer += `	<a href="#" class="page-btn">&gt</a>`;
				$(".pagination").empty();
				$(".pagination").append(paginationContainer);
				$(".pagination a").eq(1).addClass("active");
				$("div[class='grid grid-2']").attr("data-pageNum", pageNum)
			}
		})
	}

	//페이지 숫자 선택 시 
	$(".pagination").on("click", ".page-btn", function(event) {
		event.preventDefault();
		if ($(this).text() == "<" || $(this).text() == ">") {
			return;
		}
		let pageNum = $(this).text();
		let param = {
			searchType: $("div[class='grid grid-2']").attr("data-searchtype")
			, searchKey: $("div[class='grid grid-2']").attr("data-searchkey")
			, pageNum : pageNum
		}
		selectCourses(param);
		$(".pagination a").removeClass("active");
		$(".pagination a").eq(pageNum).addClass("active");
		
	})
	
	//화살표 선택 시 

	//
	function selectCourses(param) {
		console.log(param);
		$.ajax({
			type: 'get'
			, url: '/selectCourses'
			, data: param
			, success: function(result) {
				$("div[class='grid grid-2']").empty();
				result.forEach(function(cList) {
					let courseCardContainer = `
						<div class="course-card">
							<div class="course-header">
								<div class="course-icon">📚</div>
								<div class="course-info">
									<div class="course-title">${cList.COURSE_NAME}</div>
									<div class="course-code">${cList.COURSE_ID}</div>
								</div>
								<span class="major-core">${cList.MAJOR_CORE}</span>
							</div>
							<div class="course-details">
								<div class="course-detail-row">
									<span class="course-detail-label">교수</span> 
									<span class="course-detail-value">${cList.MEMBER_NAME}</span>
								</div>
								<div class="course-detail-row">
									<span class="course-detail-label">학점</span> 
									<span class="course-detail-value">${cList.COURSE_CREDIT}학점</span>
								</div>
								<div class="course-detail-row">
									<span class="course-detail-label">학기</span>
									<span class="course-detail-value">${cList.OPEN_SEMESTER}학기</span>
								</div>
								<div class="course-detail-row">
									<span class="course-detail-label">시간</span> 
									<span class="course-detail-value">${cList.OPEN_TIME}</span>
								</div>
								<div class="course-detail-row">
									<span class="course-detail-label">강의실</span> 
									<span class="course-detail-value">${cList.OPEN_CLASSROOM}</span>
								</div>
							</div>
							<button class="btn btn-primary" style="width: 100%;"
								onclick="window.open('course_detail.jsp', '_blank')">강의
								상세보기</button>
						</div>`
					$("div[class='grid grid-2']").append(courseCardContainer);
					//전공, 교양 CSS 강제 활성화
					majorCoreCSS();
				})
			}
		})
	}

	function majorCoreCSS() {
		$(".major-core").each(function() {
			if ($(this).text().trim() == "전공") {
				$(this).addClass("badge badge-primary");
			} else if ($(this).text().trim() == "교양") {
				$(this).addClass("badge badge-warning");
			}
		});
	}

})