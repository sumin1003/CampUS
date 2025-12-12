<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix='c' uri='http://java.sun.com/jsp/jstl/core'%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>강의 상세보기 - CampUS</title>
  <link rel="stylesheet" href="/css/common.css">
  <link rel="stylesheet" href="/css/styles.css">
  <link rel="stylesheet" href="/css/course_detail_style.css">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="/js/soominJS/course_detail.js"></script>
<style>
/* 기본 별 스타일 */
.star {
    display: inline-block;
    font-size: 20px;
    line-height: 1;
}
/* 꽉 찬 별 */
.full-star {
    color: gold; 
}
/* 빈 별 */
.empty-star {
    color: lightgray;
}
/* ***** 반 별 구현 - 겹치는 별 방식 (가장 흔함) ***** */
.half-star {
    /* 1. 기본적으로 빈 별 색상으로 표시됩니다. */
    color: lightgray;
    position: relative;
    display: inline-block;
}
.half-star::after {
    /* 2. 가상 요소에 꽉 찬 별을 하나 더 넣습니다. */
    content: '★'; 
    position: absolute;
    top: 0;
    left: 0;
    color: gold;
    /* 3. 핵심: 텍스트의 반만 보이도록 clip 속성을 사용 */
    /* width 50%를 적용해도 텍스트는 잘리지 않으므로 clip을 사용합니다. */
    /* 별의 크기(20px)를 가정하고, 절반인 10px까지만 보이게 설정합니다. */
    clip: rect(0px, 10px, 20px, 0px); /* (top, right, bottom, left) */
    /* 참고: clip 속성은 곧 clip-path로 대체되지만, 아직 널리 쓰입니다. */
}
</style>

</head>
<body>
  <jsp:include page="/WEB-INF/views/common/header.jsp" />

  <main class="main-content">
    <div class="container">
      <div class="course-detail-container">
        <button class="btn btn-outline" onclick="window.history.back()" style="margin-bottom: 20px;">← 뒤로가기</button><!-- 빈칸발견 -->

        <div class="course-detail-header">
          <div class="course-detail-title">${showCourseDetail.courseName}</div>
          <div class="course-detail-code">강의코드:${showCourseDetail.courseId}</div>
        </div>

        <div class="course-info-grid">
          <div class="course-info-card">
            <div class="course-info-label">교수</div>
            <div class="course-info-value">${showCourseDetail.memberName}</div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">학점</div>
            <div class="course-info-value">${showCourseDetail.courseCredit}학점</div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">강의 종류</div>
            <div class="course-info-value">
        
            	<c:choose>
	              	<c:when test="${showCourseDetail.majorCore =='전공'}">
	              		<c:set var="badgeClass" value="badge-primary"/>
	              	</c:when>
	              	<c:when test="${showCourseDetail.majorCore =='교양'}">
	              		<c:set var="badgeClass" value="badge-warning"/>
	              	</c:when>
              	</c:choose>
             <span class="badge ${badgeClass}">${showCourseDetail.majorCore}</span><!-- 빈칸발견 -->
            </div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">개설 학기</div>
            <div class="course-info-value">${showCourseDetail.openSemester}학기</div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">강의 시간</div>
            <div class="course-info-value">${showCourseDetail.openTime}</div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">강의실</div>
            <div class="course-info-value">${showCourseDetail.openClassroom}</div>
          </div>
        </div>

        <div class="rating-section">
          <div class="rating-header">
            <h3 style="font-weight: 600; font-size: 20px;">강의평</h3>
           <!--  <button class="btn btn-primary" onclick="showTab('modal')">강의평 작성</button> --><!-- 빈칸발견 -->
			<button class="btn btn-primary" id="openReviewModalBtn">강의평 작성</button>
          </div>

          <div class="rating-score">
			<c:set var="totalScore" value="${showCourseDetail.totalReviewScore}" />
			<c:set var="reviewCount" value="${showCourseDetail.totalReviewConut}" />
            <div class="rating-number">${totalScore/reviewCount}</div>
            <div>
              <div class="rating-stars">
              	<c:choose>
				    <c:when test="${reviewCount > 0}">
				        <%-- 1. 정확한 평균 점수 계산 (예: 4.5) --%>
				        <c:set var="averageScore" value="${totalScore / reviewCount}" />
				        <%-- 2. 정수 부분 추출 (예: 4.5 -> 4) --%>
				        <c:set var="fullStars" value="${fn:substringBefore(averageScore, '.')}" />
				        <%-- 평균이 정수일 경우를 대비하여 값이 없으면 0으로 설정 --%>
				        <c:set var="fullStars" value="${empty fullStars ? 0 : fullStars}" />
				        <c:set var="fullStarsInt" value="${fullStars}" /> <%-- 정수형으로 사용하기 위해 변수 하나 더 설정 --%>
				        <%-- 3. 소수점 이하 확인 (averageScore - fullStarsInt): .5, .1 등을 계산 --%>
				        <c:set var="fraction" value="${averageScore - fullStarsInt}" />
				        <%-- 4. 반 별 여부 결정: 소수점이 0.5 이상인지 판단 (true 또는 false) --%>
				        <c:set var="hasHalfStar" value="${fraction >= 0.5 ? true : false}" />
				        <%-- ***** 별표 출력 로직 ***** --%>   
				        <%-- A. 꽉 찬 별 (Full Stars) 출력 --%>
				        <c:forEach begin="1" end="${fullStarsInt}">
				            <span class="star full-star">★</span>
				        </c:forEach>
				        <%-- B. 반 별 (Half Star) 출력 --%>
				       	<c:if test="${hasHalfStar}">
						    <span class="star half-star">★</span> 
						</c:if>
				        <%-- C. 빈 별 (Empty Stars) 출력 --%>
				        <%-- 이미 출력된 별의 개수 (정수별 + 반별 여부) 만큼을 5에서 빼서 빈 별 개수를 구합니다. --%>
				        <c:set var="totalPrintedStars" value="${fullStarsInt + (hasHalfStar ? 1 : 0)}" />
				        <c:set var="emptyStarsCount" value="${5 - totalPrintedStars}" />
				        
				        <c:forEach begin="1" end="${emptyStarsCount}">
				            <span class="star empty-star">★</span>
				        </c:forEach>
				    </c:when>
				    <c:otherwise>
				        <%-- 리뷰가 없을 때 (기존과 동일) --%>
				        <c:forEach begin="1" end="5">
				            <span class="star empty-star">★</span>
				        </c:forEach>
				    </c:otherwise>
				</c:choose>
              </div>
              <div style="color: var(--text-secondary); font-size: 14px;">총 ${showCourseDetail.totalReviewConut}개의 평가</div>
            </div>
          </div>
			
          <div style="margin-top: 32px;">
          <c:forEach var="enrollmentReview" items="${enrollmentReview}">
            <div class="review-item">
              <div class="review-header">
              
                <div class="review-author">익명</div>
                <div class="review-date">${enrollmentReview.reviewDate}</div>
              </div>
              <div class="review-stars">
              <c:set var="score" value="${enrollmentReview.reviewScore}" />
              	<c:forEach begin="1" end="${score}">
       			<span style="color: gold;">★</span>
			    </c:forEach>
			    
			    <c:forEach begin="${score + 1}" end="5">
			        <span style="color: lightgray;">★</span>
			    </c:forEach>
              </div>
              <div class="review-content">
                ${enrollmentReview.reviewContent}
              </div>
            </div>
            </c:forEach>
          </div>
        </div>
      </div>
    </div>
  </main>
  
  <!-- 강의평 작성 모달 -->
  <div class="modal" id="reviewModal">
    <div class="modal-content">
      <div class="modal-header">
        <h2>강의평 작성</h2>
        <button class="modal-close">&times;</button>
      </div>
      <div class="modal-body">
      	<input type="hidden" id="reviewOpenId" name="openId" value="${openId}">
		<input type="hidden" id="reviewEnrollId" name="enrollId" value="${enrollId}">
        <div class="form-group">
          <label>별점</label>
          <div class="star-rating">
            <input type="radio" id="star5" name="rating" value="5">
            <label for="star5" class="star">★</label>
            <input type="radio" id="star4" name="rating" value="4">
            <label for="star4" class="star">★</label>
            <input type="radio" id="star3" name="rating" value="3">
            <label for="star3" class="star">★</label>
            <input type="radio" id="star2" name="rating" value="2">
            <label for="star2" class="star">★</label>
            <input type="radio" id="star1" name="rating" value="1">
            <label for="star1" class="star">★</label>
          </div>
        </div>
        <div class="form-group">
          <label>상세평가</label>
          <textarea class="form-textarea" id="reviewContent" rows="6" placeholder="강의에 대한 솔직한 평가를 작성해주세요.&#10;&#10;- 강의 내용의 질&#10;- 교수님의 강의 방식&#10;- 과제 및 시험 난이도&#10;- 전반적인 만족도"></textarea>
        </div>
        <div class="form-group">
          <!-- <label class="checkbox-label">
            <input type="checkbox"> -->
            <span style="font-size: 13px;color:gray;">강의평은 익명으로 작성됩니다.</span>
          <!-- </label> -->
        </div>
      </div>
      <div class="modal-footer">
        <button class="btn btn-outline" id="cancelReviewBtn">취소</button><!-- 빈칸발견 -->
        <button class="btn btn-primary" id="submitReviewBtn">작성 완료</button><!-- id="submitReviewBtn" 추가 -->
      </div>
    </div>
  </div>
  
  <script>
		//강의평 작성이 눌러졌을때
		$(document).on('click', '#openReviewModalBtn', function() {
	    	$('#reviewModal').addClass('active');
		});
	
		const modal = document.getElementById('reviewModal');
		const openBtn = document.querySelector('.btn.btn-primary'); // "강의평 작성" 버튼
		const closeBtn = document.querySelector('.modal-close');
		const cancelBtn = document.querySelector('.btn.btn-outline');
		
		 // 모달 열기 (강의평작성이 열림)
		 /* openBtn.addEventListener('click', () => {
		   modal.classList.add('active');
		 }); */
		openBtn.addEventListener('click', () => {
			modal.classList.add('active');
		});
		 // 모달 닫기 (X 버튼)
		closeBtn.addEventListener('click', () => {
			modal.classList.remove('active');
		 });
		
		 // 모달 닫기 (취소 버튼)
		$(document).on('click', '#cancelReviewBtn', function () {
			$('#reviewModal').removeClass('active');
		});		
		
		 // 모달 외부 클릭 시 닫기
		window.addEventListener('click', (e) => {
			if (e.target === modal) {
				modal.classList.remove('active');
			}
		});
	</script>

</body>
</html>
