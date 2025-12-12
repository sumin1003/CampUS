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

		selectCourses(param, function(result) {
			if (result == "no content") {
				alert("조회된 강의가 없습니다")
				return; // 뒤에 코드 실행 안 함
			}

			paging(param);

			$("div[class='grid grid-2']").attr("data-searchtype", searchType)
			$("div[class='grid grid-2']").attr("data-searchkey", searchKey)
		});


	});

	//페이지 숫자 선택 시 
	$(".pagination").on("click", ".page-btn", function(event) {
		event.preventDefault();
		//화살표 버튼 이벤트 제외
		if ($(this).text() == "<" || $(this).text() == ">") {
			return;
		}
		let pageNum = $(this).text();

		let param = {
			searchType: $("div[class='grid grid-2']").attr("data-searchtype")
			, searchKey: $("div[class='grid grid-2']").attr("data-searchkey")
			, pageNum: pageNum
		}
		selectCourses(param);
		$(".pagination a").removeClass("active");
		if (pageNum >= 10) {
			pageNum = pageNum % 10
			if (pageNum == 0) {
				pageNum = 10;
			}
		}
		$(".pagination a").eq(pageNum).addClass("active");

	})

	// paging > 선택 시 (다음페이지) 
	$(".pagination").on("click", ".page-btn:contains('>')", function(event) {
		event.preventDefault();
		
		let maxPageNum = $("div[class='grid grid-2']").attr("data-maxPageNum");
		let lastPageNum = Number($(".page-btn").eq(10).text());

		if ($(".page-btn").length == 12) {
			let param = {
				searchType: $("div[class='grid grid-2']").attr("data-searchtype")
				, searchKey: $("div[class='grid grid-2']").attr("data-searchkey")
				, pageNum: Number(lastPageNum) + 1
			}

			selectCourses(param);

			let paginationContainer = ""
			paginationContainer += `<a href="#" class="page-btn">&lt</a>`;
			for (let i = 1 + lastPageNum; i <= maxPageNum; i++) {
				if (i <= lastPageNum + 10) {
					paginationContainer += `<a href="#" class="page-btn">` + i + `</a>`
				}
			}
			paginationContainer += `	<a href="#" class="page-btn">&gt</a>`;
			$(".pagination").empty();
			$(".pagination").append(paginationContainer);
			$(".pagination a").eq(1).addClass("active");
		}
	})
	// paging < 선택 시 (이전페이지) 
	$(".pagination").on("click", ".page-btn:contains('<')", function(event) {
		event.preventDefault();
		let firstPageNum = $(".page-btn").eq(1).text();
		if (firstPageNum == 1) {
			return;
		}
		let param = {
			searchType: $("div[class='grid grid-2']").attr("data-searchtype")
			, searchKey: $("div[class='grid grid-2']").attr("data-searchkey")
			, pageNum: Number(firstPageNum) - 1
		}
		selectCourses(param);

		//firstPageNum = 21 (11~20) / 11  (>)
		let paginationContainer = ""
		paginationContainer += `<a href="#" class="page-btn">&lt</a>`;
		for (let i = firstPageNum - 10; i <= firstPageNum - 1; i++) {
			paginationContainer += `<a href="#" class="page-btn">` + i + `</a>`

		}
		paginationContainer += `	<a href="#" class="page-btn">&gt</a>`;
		$(".pagination").empty();
		$(".pagination").append(paginationContainer);
		$(".pagination a").eq(10).addClass("active");

	})

	//페이징 구현
	function paging(param) {
		$.ajax({
			type: 'get'
			, url: '/paging'
			, data: param
			, success: function(maxPageNum) {
				let paginationContainer = ""
				paginationContainer += `<a href="#" class="page-btn">&lt</a>`;
				for (let i = 1; i <= maxPageNum; i++) {
					if (i <= 10) {
						paginationContainer += `<a href="#" class="page-btn">` + i + `</a>`
					}
				}
				paginationContainer += `	<a href="#" class="page-btn">&gt</a>`;
				$(".pagination").empty();
				$(".pagination").append(paginationContainer);
				$(".pagination a").eq(1).addClass("active");
				$("div[class='grid grid-2']").attr("data-maxPageNum", maxPageNum)
			}
		})
	}

	//각 페이지별 강의 List
	function selectCourses(param, callback) {
		//console.log(param);
		$.ajax({
			type: 'get'
			, url: '/selectCourses'
			, data: param
			, success: function(result) {
				if (result.length == 0) {
					if (callback) callback("no content");
					return;
				}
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

				})
				//전공, 교양 CSS 강제 활성화
				majorCoreCSS();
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