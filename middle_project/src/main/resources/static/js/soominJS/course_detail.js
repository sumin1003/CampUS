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
<<<<<<< HEAD
		
		//$(document).on("click","#reviewModal .modal-footer button:eq(1)" , function(e) {
=======
>>>>>>> chattingTest2
		submitBtn.on('click', function(e){	
			e.preventDefault();
			console.log('작성 완료 버튼 클릭 감지. AJAX 시작.');
			
			//데이터정보수집
<<<<<<< HEAD

			//let enrollId=$('#reviewEnrollId').val();
=======
>>>>>>> chattingTest2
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
<<<<<<< HEAD
			
=======

>>>>>>> chattingTest2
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
<<<<<<< HEAD
	}	
})
=======
	}
})

>>>>>>> chattingTest2
