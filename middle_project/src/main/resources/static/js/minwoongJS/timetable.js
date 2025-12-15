$(document).ready(function() {
	//강의 추가 모달에서 전공 선택 시 활성화 되는 뒤쪽 option
	let majorSelect = $("#addCourseModal .form-select").eq(1)
	//강의 추가 모달에서 앞쪽 option (전체/전공/교양) select
	let majorCore = $("#addCourseModal .form-select:first")
	//강의코드 검색 input Tag
	let searchCourseInput = $("input[placeholder='강의명으로 검색']")
	//// 각 timeTable 별로 color count 저장하는 Map
	let timetableColorMap = {};
	let timetableNameMap = {}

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
									<div style="color: var(--text-secondary); font-size: 14px; margin-top: 4px;">${cList.OPEN_ID}</div>
								</div>
								<div style="display: flex; gap: 8px;">
									<button class="btn btn-outline" onclick="window.open('course-detail.html', '_blank')">상세보기</button>
									<button class="btn btn-primary addClass" >추가</button>
								</div>
							</div>
						</div>`;
					container.append(content);

				});

			}
		})
	} //end of function selectCourseListAjax();

	//실제 시간표에 block이 생기는 버튼 눌렀을 때 
	$("#addCourseModal").on('click', ".addClass", function(e) {
		let isValid = true;
		let selectedTimetable = $(".timetable-tab.active").text();
		let selectedTimetableContainer = $(".timetable-container[data-timetableTitle='" + selectedTimetable + "']");

		// classTime = 수 09:00~10:30/금 12:00~13:30
		let classTime = $(this).parent().siblings().eq(0).children().eq(2).text().split("·")[0].trim();
		let className = $(this).parent().siblings().eq(0).children().eq(0).text();
		let classRoom = $(this).parent().siblings().eq(0).children().eq(2).text().split("·")[1].trim();
		let classID = $(this).parent().siblings().eq(0).children().eq(3).text();
		//classTimeDate = (Index 0) 수 09:00~10:30  / (Index 1) 금 12:00~13:30
		let classTimeDate = classTime.split("/");

		//시간표 충돌 확인
		classTimeDate.forEach(function(classTimeDate) {
			//수업 요일
			let classDayOfWeek = classTimeDate.split(" ")[0];
			//수업 시작 시간
			let classStartTime = classTimeDate.split(" ")[1].split("~")[0];	//09:00
			//수업 종료 시간
			let classEndTime = classTimeDate.split(" ")[1].split("~")[1]; 	//10:30 

			//수업 시작 시간 숫자로 convert(12:00, "수") = 
			let timeConflictStart = convertTime(classStartTime, classDayOfWeek);
			let timeConflictEnd = convertTime(classEndTime, classDayOfWeek);

			//현재 추가되어 있는 시간표 block 개수 만큼 중복체크 반복문
			const divCount = selectedTimetableContainer.find('.time_conflict_check div').length;
			for (let i = 0; i < divCount; i++) {
				let registeredClassStartTime = selectedTimetableContainer.find('.time_conflict_check div').eq(i).children().eq(0).text()
				let registeredClassEndTime = selectedTimetableContainer.find('.time_conflict_check div').eq(i).children().eq(1).text()
				//시간표 충돌 체크
				if (
					(timeConflictStart >= registeredClassStartTime && timeConflictStart < registeredClassEndTime)
					|| (timeConflictEnd > registeredClassStartTime && timeConflictEnd <= registeredClassEndTime)
				) {
					//충돌 시 isValid false
					isValid = false;
				}
			}

		}) //end of 시간표 충돌 확인

		//충돌 체크 확인 후 충돌 안 되면 classTimeDate Index 마다 시간표에 classBox 추가 
		if (isValid) {
			let classBlockColor = ColorGenerator(selectedTimetable);
			classTimeDate.forEach(function(classTimeDate) {

				//수업 요일
				let classDayOfWeek = classTimeDate.split(" ")[0];
				//수업 시작 시간
				let classStartTime = classTimeDate.split(" ")[1].split("~")[0];	//09:00
				//수업 종료 시간
				let classEndTime = classTimeDate.split(" ")[1].split("~")[1]; 	//10:30 
				//총 수업 시간 (분) (-1은 만약 연속으로 수강을 할 시 border을 보이기 위함)
				let classDuration = Number(convertTime(classEndTime) - convertTime(classStartTime) - 1);
				//console.log(classDayOfWeek + " : " + classDuration + "분" + " : " + classStartTime);

				// 첫 수업 시작 시간 09:00 이면 CSS 시작 top: 0px
				let classCardCSSTop = Number(convertTime(classStartTime) - 540);
				let classBlock = `
									<div class="class-block ` + classBlockColor + `" style="top: ` + classCardCSSTop + `px; height: ` + classDuration + `px;">
										<div class="class-name">`+ className + `</div>
										<div class="class-time">`+ classTimeDate.split(" ")[1] + `</div>
										<div class="class-room">`+ classRoom + `</div>
										<span style="display: none">`+ classID + `</span>
									</div>`
				selectedTimetableContainer.find("." + classDayOfWeek + "").append(classBlock);

				//시간 충돌 확인 용 시간 span 추가
				let timeConflictStart = convertTime(classStartTime, classDayOfWeek);
				let timeConflictEnd = convertTime(classEndTime, classDayOfWeek);
				let timeConflictContainer = `
									<div>
										<span>`+ timeConflictStart + `</span>
										<span>`+ timeConflictEnd + `</span>
										<span style="display: none">`+ classID + `</span>
									</div>`
				selectedTimetableContainer.find(".time_conflict_check").append(timeConflictContainer);
			}) //end of 시간표 block 추가

			//시간표 table 오른쪽 강의 내역 List 추가
			let classListContainer = `
								<div class="category-item">
									<div class="category-info">
										<span class="category-name">`+ className + `</span> 
										<span class="category-count">`+ classTime + ` · ` + classRoom + `</span>
										<span style="display: none">`+ classID + `</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>`
			selectedTimetableContainer.find(".category-list").append(classListContainer);

			//시간표 추가 성공 모달 active
			document.getElementById('timeAddModal').classList.add('active')
			//추가 버튼에 focus되어 있는 것 삭제
			document.activeElement.blur();
		} else {
			//시간표 추가 실패 모달 active
			document.getElementById('timeConflictModal').classList.add('active')
			//추가 버튼에 focus되어 있는 것 삭제
			document.activeElement.blur()
		}
	}); //end of 강의 추가 기능

	//강의 삭제 기능
	$(".container").on("click", ".category-list button", function() {
		let selectedTimetable = $(".timetable-tab.active").text();
		let selectedTimetableContainer = $(".timetable-container[data-timetableTitle='" + selectedTimetable + "']");
		let courseID = $(this).parent().siblings().eq(0).children().eq(2).text();
		//시간표에서 block 삭제
		selectedTimetableContainer.find(".timetable span:contains(" + courseID + ")").parent()
			.addClass('animate__animated animate__fadeOut')
			.one('animationend', function() {
				$(this).remove();
			});	


		//시간표 충돌 방지 span 삭제
		selectedTimetableContainer.find(".time_conflict_check span:contains(" + courseID + ")").parent().remove();

		//강의 리스트에서 해당 강의 list 삭제
		selectedTimetableContainer.find(".category-info span:contains(" + courseID + ")").parent().parent()
			.addClass('animate__animated animate__fadeOutRight')
			.one('animationend', function() {
				$(this).remove();
			});
	})

	//새 시간표 만들기 생성 버튼
	$("button[type='submit']").click(function(event) {
		event.preventDefault();
		let timetableName = $("#timetableName").val();

		//시간표 이름 공백 체크
		if (timetableName.trim() == "") {
			alert("시간표 이름을 입력해주세요")
			return;
		}

		//시간표 이름 중복 체크
		for (let i = 0; i < $(".timetable-tab").length; i++) {
			if (timetableName == $(".timetable-tab").eq(i).text()) {
				timetableName = timetableName + "_New"
				//salert(timetableName)
			}
		}

		let timetableTab =
			"<div class='timetable-tab'>" + timetableName + "</div>";

		$(".timetable-tabs").append(timetableTab);
		$("#timetableName").val("");
		$("#newTimetableModal").removeClass("active");
		$(".container").append(timetableDIV(timetableName));

		//새롭게 만든 timetable로 자동 선택
		//timetable 선택 버튼 활성화
		$(".timetable-tab").removeClass("active");
		$(".timetable-tab:contains('" + timetableName + "')").addClass("active");

		//선택한 timetable만 보여주기
		$(".timetable-container").attr("hidden", true);
		$(".timetable-container[data-timetableTitle='" + timetableName + "']").attr("hidden", false);
	})

	//새롭게 추가 된 시간표 제목 클릭시 해당 시간표 보여주기
	$(document).on("click", ".timetable-tab", function() {
		let timetableTitle = $(this).text();
		//timetable 선택 버튼 활성화
		$(".timetable-tab").removeClass("active");
		$(this).addClass("active");

		//선택한 timetable만 보여주기
		$(".timetable-container").attr("hidden", true);
		$(".timetable-container[data-timetableTitle='" + timetableTitle + "']").attr("hidden", false);

	})

	//시간표 다운로드
	$("#downloadTimetable").click(function() {
		//현재 보고 있는 timetable 선택
		let selectedTimetable = $(".timetable-tab.active").text();
		//다운로드 하려고 하는 시간표의 div
		let element = $(".timetable-container[data-timetabletitle='" + selectedTimetable + "'] .timetable")

		//선택한 div요소를 img파일로 다운로드 (stackoverflow에서 가져옴 원리? 모르겠음;)
		html2canvas(element, {
			onrendered: function(canvas) {
				var imgageData = canvas.toDataURL();
				var link = document.createElement("a");
				link.href = imgageData; //Image Base64 Goes here
				link.download = selectedTimetable; //File name Here
				link.click(); //Downloaded file
			}
		});
	})

	//시간표 block 클릭시 해당 강의의 course_detail로 redirect
	$(".container").on("click", ".class-block", function() {
		let courseId = $(this).find("span").text();
		window.open('courseDetail?openId=' + courseId + '', '_self')
	})

	//시간표 추가 성공 모달에서 엔터키 입력시 모달 닫기
	$(document).on("keydown", function(e) {
		if ($("#timeAddModal").hasClass("active")) {
			if (e.key === "Enter") {
				$("#timeAddModal .btn-primary").click();
			}
		}
		if ($("#timeConflictModal").hasClass("active")) {
			if (e.key === "Enter") {
				$("#timeConflictModal .btn-primary").click();
			}
		}
	});

	//강의 시간 09:00 -> 540분으로 바꾸기 
	function convertTime(time, classDayOfWeek) {
		let classDayNumber = 0;
		switch (classDayOfWeek) {
			case "월": classDayNumber = 540 * 0; break;
			case "화": classDayNumber = 540 * 1; break;
			case "수": classDayNumber = 540 * 2; break;
			case "목": classDayNumber = 540 * 3; break;
			case "금": classDayNumber = 540 * 4; break;
		};

		var a = time.split(':'); // split it at the colons
		var minutes = (+a[0]) * 60 + (+a[1]);
		//console.log(minutes+classDayNumber);
		return classDayNumber + minutes;
	}

	//clasBlock 색상 부여 함수
	function ColorGenerator(selectedTimetable) {
		//1안, 2안, 3안 뭐 이딴식으로 넘어올거 아니야
		if (!(timetableColorMap[selectedTimetable])) {
			timetableColorMap[selectedTimetable] = 0;
		}
		timetableColorMap[selectedTimetable]++;
		let classBlockColor = "";

		//순서에 따른 컬러 부여
		switch (timetableColorMap[selectedTimetable]) {
			case 1: classBlockColor = "primary"; break;
			case 2: classBlockColor = "secondary"; break;
			case 3: classBlockColor = "tertiary"; break;
			case 4: classBlockColor = "success"; break;
			case 5: classBlockColor = "warning"; break;
			case 6: classBlockColor = "danger"; break;
		}

		//순서 초기화
		if (timetableColorMap[selectedTimetable] == 6) {
			timetableColorMap[selectedTimetable] = 0;
		}

		return classBlockColor;
	}

	function timetableDIV(timetableName) {
		let newTimeTable = `
						<div hidden class="timetable-container" data-timetableTitle="`+ timetableName + `">
							<div class="timetable-wrapper">
								<table class="timetable">
									<thead>
										<tr>
											<th style="width: 80px;">시간</th>
											<th>월</th>
											<th>화</th>
											<th>수</th>
											<th>목</th>
											<th>금</th>
										</tr>
									</thead>
									<tbody>
										<tr>
											<td class="time-cell">09:00</td>
											<td class="월"></td>
											<td class="화"></td>
											<td class="수"></td>
											<td class="목"></td>
											<td class="금"></td>
										</tr>
										<tr>
											<td class="time-cell">10:00</td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
										<tr>
											<td class="time-cell">11:00</td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
										<tr>
											<td class="time-cell">12:00</td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
										<tr>
											<td class="time-cell">13:00</td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
										<tr>
											<td class="time-cell">14:00</td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
										<tr>
											<td class="time-cell">15:00</td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
										<tr>
											<td class="time-cell">16:00</td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
										<tr>
											<td class="time-cell">17:00</td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
									</tbody>
								</table>
							</div>
							<div class="course_list card mb-4 card-body">
								<div class="category-list">
								</div>
							</div>
							<div class="time_conflict_check" style="display: none"></div>
						</div>`
		return newTimeTable;
	}

})