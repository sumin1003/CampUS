$(document).ready(function() {
	//강의 추가 모달에서 전공 선택 시 활성화 되는 뒤쪽 option
	let majorSelect = $("#addCourseModal .form-select").eq(1)
	//강의 추가 모달에서 앞쪽 option (전체/전공/교양) select
	let majorCore = $("#addCourseModal .form-select:first")
	//강의코드 검색 input Tag
	let searchCourseInput = $("input[placeholder='강의명으로 검색']")

	//강의 학과 선택 option disable 설정
	majorSelect.prop("disabled", true);
	//페이지 첫 로딩 때 전체 강의 List 불러오기
	selectCourseListAjax({ searchType: "default" })

	//강의 추가 모달에서 앞쪽 option (전체/전공/교양) select 바뀌었을 때
	majorCore.on("change", function() {
		let selectedValue = $(this).val();
		//전체 or 교양 옵션 선택 했을 때
		if (selectedValue == "general" || selectedValue == "default") {
			//강의 학과 선택 Option 학과 전체로 강제 선택 후 disable
			majorSelect.val("default").prop("selected", true);
			majorSelect.prop("disabled", true);
			let param = {
				searchType: selectedValue
			}
			selectCourseListAjax(param);
			searchCourseInput.val("");
		}
		//전공 옵션 선택 했을 때
		else {
			majorSelect.prop("disabled", false);
			let param = {
				searchType: selectedValue
			}
			selectCourseListAjax(param);
			searchCourseInput.val("");
		}
	});

	//강의 추가 모달에서 뒤쪽 option의 특정 전공 선택했을 때 해당되는 강의 List 가져오기
	majorSelect.on("change", function() {
		let param = {
			searchType: majorCore.val(),
			searchMajor: majorSelect.val()
		}
		selectCourseListAjax(param);
		searchCourseInput.val("");
	});

	//input 태그 enter키 입력 시 

	searchCourseInput.keyup(function(e) {
		if (e.keyCode == 13) {
			$(this).trigger("enterKey");
		}
	});

	//input 태그 enter키 입력 시 실행 되는 함수 
	searchCourseInput.bind("enterKey", function(e) {
		let param = {
			searchType: majorCore.val()
			, searchMajor: majorSelect.val()
			, searchKey: searchCourseInput.val()
		}
		selectCourseListAjax(param);


	});

	//ajax로 강의 List들 불러오기 함수
	function selectCourseListAjax(param) {
		//console.log(param)
		$.ajax({
			type: 'get'
			, url: '/selectCourseList'
			, data: param
			, success: function(result) {
				//console.log(result)
				let container = $("div[class='classList']")
				container.empty();
				result.forEach(function(cList) {
					let content = `
									<div style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">
										<div style="display: flex; justify-content: space-between; align-items: start; margin-bottom: 12px;">
											<div style="flex: 1;">
												<div style="font-weight: 600; margin-bottom: 4px;">${cList.COURSE_NAME}</div>
												<div style="color: var(--text-secondary); font-size: 14px;">${cList.COURSE_ID} · ${cList.MEMBER_NAME} · ${cList.COURSE_CREDIT}학점</div>
												<div style="color: var(--text-secondary); font-size: 14px; margin-top: 4px;">${cList.OPEN_TIME} · ${cList.OPEN_CLASSROOM}</div>
											</div>
											<div style="display: flex; gap: 8px;">
												<button class="btn btn-outline" onclick="window.open('course-detail.html', '_blank')">상세보기</button>
												<button class="btn btn-primary addClass" >추가</button>
											</div>
										</div>
									</div>
									`;
					container.append(content);

				});

			}
		})
	} //end of function selectCourseListAjax();

	//강의 추가 모달 내부 '추가' 버튼 눌렀을 때 
	$("#addCourseModal").on('click', ".addClass", function(e) {
		// classTime = 수 09:00~10:30/금 12:00~13:30
		let classTime = $(this).parent().siblings().eq(0).children().eq(2).text().split("·")[0].trim();
		//classTimeDate = (Index 0) 수 09:00~10:30  / (Index 1) 금 12:00~13:30
		let classTimeDate = classTime.split("/");

		classTimeDate.forEach(function(classTimeDate) {
			classDayOfWeek = classTimeDate.split(" ")[0]; 					//수
			let classStartTime = classTimeDate.split(" ")[1].split("~")[0];	//09:00
			let classEndTime = classTimeDate.split(" ")[1].split("~")[1]; 	//10:30 
			let classDuration = Number(convertTime(classEndTime) - convertTime(classStartTime));
			console.log(classDayOfWeek + " : " + classDuration + "분" + " : " + classStartTime);
			let classCardCSSTop = Number(convertTime(classStartTime)-540);
			let classBlock = `
				<div class="class-block primary" style="top: `+classCardCSSTop+`px; height: `+classDuration+`px;">
					<div class="class-name">데이터베이스</div>
					<div class="class-room">공학관 301</div>
				</div>
			`
			$("."+classDayOfWeek+"").append(classBlock);
			
			
		})
	});

	//강의 시간 09:00 -> 540분으로 바꾸기 
	function convertTime(time) {
		var a = time.split(':'); // split it at the colons
		var minutes = (+a[0]) * 60 + (+a[1]);
		return minutes;
	}


})