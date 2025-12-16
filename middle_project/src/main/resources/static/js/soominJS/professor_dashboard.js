/**
 * 
 */

//담당강의탭 출석체크하기에 학생리스트에 나올 openId db로 보내기
function openAttendanceCheckList(openId) {  //buttonElement <button>태그 전체 
	
	$.ajax({
		url: '/studentsList'
		, type: 'get'
		, data :{openId : openId}
		, dataType : 'json'
		, success: function(students) {
			attendanceStudentsList(students);
			document.getElementById('attendanceCheckModal').dataset.openId = openId;
			document.getElementById('attendanceCheckModal').classList.add('active');
		}
		, error: function(err) {
			console.error("학생 명단 조회 오류:", err);
			alert("학생 명단을 불러오는 중 오류가 발생했습니다. 서버 상태: ");
            // 모달을 닫는 처리 등을 추가할 수 있습니다.
            $('#attendanceCheckModal').removeClass('active');
		}
	})
}

//불러온 학생리스트 만들기 
function attendanceStudentsList(students) {
	$('#studentsTbody').empty();
	
	for (let i=0; i< students.length;i++){
		let s = students[i];
		
		$('#studentsTbody').append(
			"<tr data-enroll-id='" + s.enrollId + "'>" +
				"<td>"+s.memberNumber+"</td>" +
				"<td>"+s.memberName+"</td>" +
				"<td><input type='checkbox' name='late'></td>" +
				"<td><input type='checkbox' name='absent'></td>" +
			"</tr>"
		);
	}
}

//학생리스트에 날짜 select 
function classDates(openDate) {
	$.ajax({
		url : "/classDates"
		, method :"get"
		, data : {openDate:openDate}
		, success : function(result) {
			let select = $('#attendanceDate');
			select.empty();
			select.append('<option value="">날짜를 선택하세요</option>');
			for(let date of result) {
				select.append(`<option value="${date}">${date}</option>`);
			}
		}
		,error :  function(err) {
			console.err("날짜 불러오기 오류:",err);
		}
	})
}

//출석 체크 저장
$(function(){
	$('#attendanceCheckSave').on('click', function(){
		
		// 기본 정보 수집 및 유효성 검사
        const selectedDate = $('#attendanceDate').val(); // 선택된 날짜
        const openId = $('#attendanceCheckModal').data('openId'); // 모달에 저장된 openId
    	
        if (!selectedDate) {
            alert("출석 날짜를 선택해주세요.");
            return;
        }
        /*if (!openId) {
            alert("강의 정보(openId)가 누락되었습니다.");
            return;
        }*/

        // 출석 데이터 수집 (Spring List 자동 매핑을 위한 배열 구성)
        const attendanceData = {};
		let dataIndex = 0; // 실제 저장할 데이터의 인덱스
		
        $('#studentsTbody tr').each(function(index) {
            const $row = $(this);
            const memberNumber = $row.find('td:eq(0)').text(); 
			const enrollId = $row.data('enroll-id');
			const isLate = $row.find("input[name='late']").is(':checked');
			const isAbsent = $row.find("input[name='absent']").is(':checked');
			
			// 지각이나 결석이 체크되지 않은 경우 건너뛰기 (출석은 저장하지 않음)
           if (!isLate && !isAbsent) {
               return; // continue와 같은 역할
           }
		   let attendCondition = isLate ? '지각' : '결석';

            // Spring이 List로 인식할 수 있도록 키 이름에 인덱스를 부여하여 배열에 저장
            /*attendanceData.push({
                name: `attendanceDataList[${index}].openId`, 
                value: openId
            });
			attendanceData.push({
		        name: `attendanceDataList[${index}].enrollId`, 
		        value: enrollId
		    });
            attendanceData.push({
                name: `attendanceDataList[${index}].memberNumber`, 
                value: memberNumber
            });
            attendanceData.push({
                name: `attendanceDataList[${index}].attendDate`, 
                value: selectedDate
            });
            attendanceData.push({
                name: `attendanceDataList[${index}].attendCondition`, 
                value: attendCondition
            });
			dataIndex++; // 다음 데이터 인덱스 증가
        });*/
			attendanceData[`attendanceDataList[${dataIndex}].openId`] = openId;
			attendanceData[`attendanceDataList[${dataIndex}].enrollId`] = enrollId;
			attendanceData[`attendanceDataList[${dataIndex}].memberNumber`] = memberNumber;
			attendanceData[`attendanceDataList[${dataIndex}].attendDate`] = selectedDate;
			attendanceData[`attendanceDataList[${dataIndex}].attendCondition`] = attendCondition;
   
  			dataIndex++;
		});
		
		if (dataIndex == 0) {
            alert("처리할 출석 데이터가 없습니다. (학생 리스트 확인 필요)");
            return;
        }
		//let params = $('#attendanceData');
		
		$.ajax({
			type : 'post'
			, data : attendanceData
			, url : '/saveAttendance'
			, contentType: 'application/x-www-form-urlencoded; charset=UTF-8' 
			, success : function(result){
				alert('출석 체크가 저장되었습니다.');
				$('#attendanceCheckModal').removeClass('active');
			}
			, error : function(err) {
				console.error('저장 오류:',err);
				alert('출석체크 저장 중 오류가 발생했습니다.');
			}
		})
		
	})
	
})


//성적관리탭에서 과목 선택 시 해당 openId값 전달
$(document).ready(function(){
	$('#selectCourseForGrades').change(function(){
		let selectOpenId=$(this).val();
		if(!selectOpenId) {
			$('#ScoreList').empty();
			return;
		}
		
		$.ajax({
			url: '/studentsList'
			, type: 'get'
			, data :{openId : selectOpenId}
			, dataType: 'json' //응답 타입
			, success: function(response){
				studentsList(response);
			}, error: function(err){
				alert("학생 목록을 불러오는 중 오류가 발생했습니다.")
			}
		})
		 
	})
})

//openId값 응답 받아서 성적관리 탭 학생리스트 화면 출력
function studentsList(students) {
	$('#ScoreList').empty();
	
	if(students && students.length>0) {
		let openId = $('#selectCourseForGrades').val();
		
		for (let i=0; i< students.length;i++){
			let s = students[i];
			// 서버에서 받은 점수가 null이거나 정의되지 않은 경우 0으로 기본값을 설정합니다.
			// (이전 쿼리에서 가져온 필드명: finalTestScore, midTestScore, taskScore)
			const midScore = s.midTest || "";
            const finalScore = s.finalTest || "";
            const taskScore = s.task || "";
			
			const scoreTotal = midScore + finalScore + taskScore;
			
			$('#ScoreList').append(
				"<tr data-enroll-id='" + s.enrollId + "'>" +
					"<td>"+s.memberNumber+"</td>" +
					"<td>"+s.memberName+"</td>" +
					// 💡 중간 점수 입력 필드: value에 midScore를 넣습니다.
						"<td><input type='number' name='scoreList["+i+"].midTest' class='form-input mid-score' style='width: 80px;' min='0' max='100' value='" + midScore + "'></td>" +
						// 💡 기말 점수 입력 필드: value에 finalScore를 넣습니다.
						"<td><input type='number' name='scoreList["+i+"].finalTest' class='form-input final-score' style='width: 80px;' min='0' max='100' value='" + finalScore + "'></td>" +
						// 💡 과제 점수 입력 필드: value에 taskScore를 넣습니다.
						"<td><input type='number' name='scoreList["+i+"].task' class='form-input task-score' style='width: 80px;' min='0' max='100' value='" + taskScore + "'></td>" +
						// 💡 총점 표시: 초기 계산된 총점을 표시합니다. (클래스 추가: total-score)
						"<td><span class='total-score' style='font-weight: 600;'>" + scoreTotal + "</span></td>"+
						// Hidden Input 필드는 기존과 동일하게 유지
						"<input type='hidden' name='scoreList["+i+"].enrollId' value='"+s.enrollId+"'>" +
						"<input type='hidden' name='scoreList["+i+"].memberNumber' value='"+s.memberNumber+"'>" +
					"</tr>"
			);
		//이벤트 핸들러 연결 함수 호출
		scoreCalculation();
		}
	}else {
		$('#ScoreList').append("<tr><td colspan='6' class='text-center'>등록된 학생이 없습니다.</td></tr>");
	}
}
//이벤트 연결 함수
function scoreCalculation() {
	//중복 등록 방지
	$('#ScoreList').off('keyup change','.form-input');
	//keyup change','.form-input 이벤트가 발생하면 calculateTotalScore 실행
	$('#ScoreList').on('keyup change','.form-input',calculateTotalScore);
}

//입력된 점수 총점 계산 calculateTotalScore 함수
function calculateTotalScore(){
	let $input = $(this);
	
	let $tr=$input.closest('tr');
	
	let total=0;
	
	let $scoreInput = $tr.find('.form-input');
	
	
	const mid = parseInt($scoreInput.eq(0).val()) || 0;
	const final = parseInt($scoreInput.eq(1).val()) || 0;
	const task = parseInt($scoreInput.eq(2).val()) || 0;
	
	total = mid + final + task;
	const $totalSpan = $tr.children('td').eq(5).find('span');
	$totalSpan.text(total);
	
}


//출석관리 출석 증빙서류 처리 (출석처리, 반려)
$(document).ready(function(){
	$('.attend-action').click(function(){
		const clickedButton = $(this); // 클릭된 버튼 요소 저장
		const attendId = $(this).data('attend-id'); //data-attend-id="${attendStuList.attendId}" 값
		const studentName = $(this).data('student-name'); //data-student-name="${attendStuList.memberName}" 값
		let attendAccept='';
		if($(this).is('#attendAcceptWH')) {
			attendAccept='WH';
		} else if($(this).is('#attendAcceptR')){
			attendAccept='R';
		}
		const actionText = attendAccept == 'WH' ? '출석처리' : '반려';
		if (confirm(`${studentName}의 처리를 [${actionText}]로 진행하시겠습니까?`)) {
		            
            // 2. AJAX 요청
            $.ajax({
                url: '/updateAttendanceAccept', 
                type: 'POST',
                data: {
                    attendId: attendId, 
                    attendAccept: attendAccept // JS에서 결정된 상태 값 전송
                },
                success: function(result) {
					if(result=='SUCCESS'){
						alert(`${actionText} 처리 완료!`);
						//새로고침 대신 해당 카드 요소 제거
						clickedButton.closest('.attendance-request-item').fadeOut(400, function() {
							$(this).remove(); 
						});
					} else {
						alert("처리실패:서버 오류");
					}
                    
                },
                error: function(xhr, status, error) {
                    alert('처리 중 오류가 발생했습니다.');
                }
            });
		}
	})
})
<<<<<<< HEAD

=======
>>>>>>> chattingTest2
