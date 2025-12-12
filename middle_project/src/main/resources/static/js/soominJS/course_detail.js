/**
 * 
 */
$(function(){
	// 모달 ID를 사용하여 $modal 변수 선언
	const modal = $('#reviewModal');
	//'작성 완료' 버튼 ID를 사용하여 $submitBtn 변수 선언
	const submitBtn = $('#submitReviewBtn');
	console.log(submitBtn.length);

	const enrollId = $('#reviewEnrollId').val();
	console.log("Enroll ID from Hidden Input:", enrollId);
	let openId=$('#reviewOpenId').val();
	    console.log("Open ID from Hidden Input:", openId);
	if(submitBtn.length) {
		
		//$(document).on("click","#reviewModal .modal-footer button:eq(1)" , function(e) {
		submitBtn.on('click', function(e){	
			e.preventDefault();
			console.log('작성 완료 버튼 클릭 감지. AJAX 시작.');
			
			//데이터정보수집

			//let enrollId=$('#reviewEnrollId').val();
			let reviewContent=$('#reviewContent').val();
			//'reviewScore'인 라디오 버튼들 중에서 현재 체크된 버튼이 가진 점수(값)
			let selectedScore=$('input[name="rating"]:checked').val();
			let reviewScore=selectedScore?parseInt(selectedScore):0;
			
			if(reviewScore == 0 || reviewContent == '') {
				alert('별점과 상세평가를 모두 작성해주세요.');
				return;
			}
			//유효성 검사
			//alert("enrollId: "+enrollId)
			if (!enrollId || enrollId.trim() == '') {
                 alert('수강 정보가 유효하지 않아 리뷰를 작성할 수 없습니다. 관리자에게 문의하세요.');
                 return;
            }
			
			//서버 전송 데이터 객체 준비
			/*const reviewData = {
				openId: openId,
				//enrollId: enrollIdValue,
				reviewScore: reviewScore,
				reviewContent: reviewContent
			}*/
			
			//ajax 요청
			$.ajax({
				url : '/enrollReview'
				, type : 'post'
				, data : {
							enrollId: enrollId,  
							openId: openId,      
					        reviewScore: reviewScore,
					        reviewContent: reviewContent
				}

				, success : function(result) {
					alert('강의평이 성공적으로 작성되었습니다.');
					modal.removeClass('active'); 
					window.location.reload();
				},
				error : function(err) {
					console.error("AJAX Error:", err);
					alert('리뷰 작성 중 오류가 발생했습니다. 잠시 후 다시 시도해 주세요.');
				}
				
			})
		})
	}
	
	
})





















// $(function(){ ... }) 이 구문 자체가 DOMContentLoaded와 동일합니다.
/*$(function(){
	// 🌟 '작성 완료' 버튼 ID 참조
	    const $submitBtn = $('#submitReviewBtn');
	    
	    // 모달 닫기 처리를 위해 modal 객체 참조
	    const $modal = $('#reviewModal'); 
	    
	    if ($submitBtn.length) { // 버튼이 존재하는지 확인 (jQuery 방식)
	        $submitBtn.on('click', function(e) {
	            e.preventDefault(); 
	            
	            // 🌟 디버깅용: 이 메시지가 콘솔에 찍히면 이벤트 연결은 성공한 것
	            console.log('작성 완료 버튼 클릭 감지.'); 
	            
	            // 1. 데이터 수집 및 유효성 검사
	            const openId = $('#reviewOpenId').val();
	            const enrollId = $('#reviewEnrollId').val();
	            const content = $('#reviewContent').val().trim();
	const $submitBtn = $('#submitReviewBtn');
	const $modal = $('#reviewModal'); 
	
	$submitBtn.on('click', function(e) {
		e.preventDefault(); 

		// 1. 데이터 수집 및 유효성 검사 (기존과 동일)
		const openId = $('#reviewOpenId').val();
		const enrollId = $('#reviewEnrollId').val();
		const content = $('#reviewContent').val().trim();
		const isAnonymous = $('#isAnonymous').prop('checked') ? 'Y' : 'N';
		const selectedScore = $('input[name="reviewScore"]:checked').val();
		const score = selectedScore ? parseInt(selectedScore) : 0;

		if (score === 0 || content === '') {
			alert('별점과 상세평가를 모두 작성해주세요.');
			return;
		}

		// 2. 서버로 전송할 데이터 객체 준비
		const reviewData = {
			openId: openId,
			enrollId: enrollId, 
			reviewScore: score,
			reviewContent: content,
			isAnonymous: isAnonymous
		};

		// 3. 🌟🌟🌟 jQuery $.ajax() 요청 (JSON 대신 폼 데이터 전송) 🌟🌟🌟
		$.ajax({
			url: '/enrollReview',
			type: 'POST',
			// ContentType을 명시적으로 'application/x-www-form-urlencoded'로 두거나 생략 (jQuery 기본값)
			// JSON.stringify() 대신 데이터 객체 자체를 보냅니다.
			data: reviewData, 
			
			success: function(response) {
				// 서버가 리다이렉트가 아닌 성공 메시지(HTML/String)를 반환한다고 가정
				alert('강의평이 성공적으로 작성되었습니다.');
				$modal.removeClass('active'); 
				window.location.reload(); 
			},
			
			error: function(jqXHR, textStatus, errorThrown) {
				console.error("AJAX Error:", textStatus, errorThrown);
				alert('리뷰 작성 중 오류가 발생했습니다. 잠시 후 다시 시도해 주세요.');
				}
			})
		})
	}
})*/