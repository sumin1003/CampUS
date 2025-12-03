$(document).ready(function() {
	//강의조회 페이지 첫 로딩 시 1페이지 버튼 활성화
	$(".page-btn").eq(0).addClass("active");
	//전공필수, 전공선택 CSS 강제 활성화
	majorCoreCSS();

	//키워드 검색 엔터키가 눌려졌을 때 함수 실행
	$("div[class='search-box']").keyup(function(e) {
		//엔터키 확인
		if (e.keyCode == 13) {
			//실행 확인 시 "enterKey로 바인딩 된 함수 실행"
			$(this).trigger("enterKey");
		}
	});

	//tigger로 호출 시 실행
	$("div[class='search-box']").bind("enterKey", function(e) {
		//검색어 없을 시 함수 종료
		if ($("input[class='form-input search-input']").val().trim() == "") {
			alert("입력된 검색어가 없습니다"); return;
		}
		//카테고리 선택 안 할 시 함수 종료
		if ($('.form-select').find(":selected").val()=="") {
			alert("카테고리를 선택해주세요"); return;
		}
		//option selected 된 value 와 input value 변수 설정
		let param = {
			searchType: $('.form-select').find(":selected").val()
			, searchKey: $("input[class='form-input search-input']").val().trim()
		}
		//Ajax 실행 함수
		selectCourseListAjax(param, function(result) {
			//console.log(result);
			let pagination = $(".pagination");

			//기존 페이징 삭제
			pagination.empty();

			//키워드 선택 시 가져오는 List의 갯수 확인 후 페이지 번호들 생성
			let pageNum = Math.floor(result.length / 12) + 1;

			//페이지 버튼 추가
			let paginationHTML = "";
			for (let i = 1; i <= pageNum; i++) {
				paginationHTML += `<a href="#" class="page-btn">${i}</a>`;
			}
			pagination.append(paginationHTML);
			$(".page-btn").eq(0).addClass("active");
		});
	});

	//paging 버튼 눌려졌을 때
	$(document).on("click", ".pagination a", function(event) {
		event.preventDefault();
		event.stopPropagation();

		//기존 active 된 버튼 비활성화
		$(".page-btn").removeClass("active");

		//선택한 버튼 활성화
		$(this).addClass("active");
		let param = {
			pageNum: $(this).text()
			, searchType: $('.form-select').find(":selected").val()
			, searchKey: $("input[class='form-input search-input']").val().trim()
		}
		selectCourseListAjax(param, function(result) { });


	})

	function selectCourseListAjax(param, callback) {
		//ajax로 키워드 검색 해당되는 강의 List 가져오기
		//console.log(param)
		$.ajax({
			type: 'get'
			, url: '/selectCoursesByKeyword'
			, data: param
			, success: function(result) {
				//키워드 입력 시 조회되는게 없을 때;
				if (result.length == 0) {
					alert("조회 없음"); return;
				}
				let container = $(".grid.grid-2");
				// 기존 내용 지우기
				container.empty();
				container.attr({
					"searchType": $('.form-select').find(":selected").val()
					, "searchKey": $("input[class='form-input search-input']").val().trim()
				})
				let cListCount = 0;
				//새로운 course-card들 추가
				try {
					result.forEach(function(cList) {
						let courseCard = `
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
											            onclick="window.open('course_detail.jsp', '_blank')">강의 상세보기</button>
											    </div>
											    `;
						cListCount++;
						container.append(courseCard);
						//한 페이지에 보여주는 최대 갯수 달성 시 forEach 강제 탈출
						if (cListCount == 12) {
							throw new Error("stop loop");
						}
					})
				} catch (e) {

				}

				//ajax로 불려진 class-card의 전공필수 강제 css 적용
				majorCoreCSS();
				callback(result);
			}
			, error: function(err) {
				console.log(err.message)
			}
		}) //end of selectList Ajax 
	}

	function majorCoreCSS() {
		$(".major-core").each(function() {
			if ($(this).text().trim() == "전공필수") {
				$(this).addClass("badge badge-primary");
			} else if ($(this).text().trim() == "전공선택") {
				$(this).addClass("badge badge-success");
			} else if ($(this).text().trim() == "교양수업") {
				$(this).addClass("badge badge-warning");
			}
		});
	}

})