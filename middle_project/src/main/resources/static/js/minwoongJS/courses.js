$(document).ready(function() {
	//화면 실행 되었을 때 모든 강의 List 불러오기
	selectCourses({ pageNum: 1 });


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

	});

	//
	function selectCourses(param) {
		console.log(param);
		$.ajax({
			type: 'get'
			, url: '/selectCourses'
			, data: param
			, success: function(result) {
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
			}
		})
	}

})