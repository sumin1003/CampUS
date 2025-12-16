<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix='c' uri='http://java.sun.com/jsp/jstl/core'%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>대시보드 - CampUS</title>
<link rel="stylesheet" href="css/dashboard_style.css">
<link rel="stylesheet" href="css/common.css">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="/js/minwoongJS/student_dashboard.js"></script>

</head>
<body>
	<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="main-content">
		<div class="container">
			<!-- 학교 행사 및 광고 슬라이더 -->
			<div class="slider-container">
				<div class="slider-wrapper" id="sliderWrapper">
					<div class="slide"
						style="background: linear-gradient(135deg, #5b7cfa 0%, #7c9aff 100%);">
						<div class="slide-content">
							<h2>🎓 2024학년도 1학기 수강신청</h2>
							<p>2024년 2월 5일 ~ 2월 9일</p>
						</div>
					</div>
					<div class="slide"
						style="background: linear-gradient(135deg, #ff7a5c 0%, #ff9a7c 100%);">
						<div class="slide-content">
							<h2>📚 중앙도서관 24시간 개방</h2>
							<p>시험기간 중 24시간 이용 가능합니다</p>
						</div>
					</div>
					<div class="slide"
						style="background: linear-gradient(135deg, #10b981 0%, #34d399 100%);">
						<div class="slide-content">
							<h2>🎉 대학축제 안내</h2>
							<p>5월 15일 ~ 5월 17일 개최</p>
						</div>
					</div>
					<div class="slide"
						style="background: linear-gradient(135deg, #f59e0b 0%, #fbbf24 100%);">
						<div class="slide-content">
							<h2>💼 취업박람회</h2>
							<p>6월 1일 대강당에서 진행</p>
						</div>
					</div>
				</div>
				<div class="slider-dots" id="sliderDots"></div>
			</div>

			<!-- 빠른 메뉴 -->
			<div class="quick-nav">
				<a href="timetable" class="quick-nav-item">
					<div class="quick-nav-icon">📅</div>
					<div class="quick-nav-label">시간표</div>
				</a> <a href="courses" class="quick-nav-item">
					<div class="quick-nav-icon">📚</div>
					<div class="quick-nav-label">강의조회</div>
				</a> <a href="community" class="quick-nav-item">
					<div class="quick-nav-icon">👥</div>
					<div class="quick-nav-label">커뮤니티</div>
				</a> <a href="attendance" class="quick-nav-item">
					<div class="quick-nav-icon">✓</div>
					<div class="quick-nav-label">출석관리</div>
				</a> <a href="graduation" class="quick-nav-item">
					<div class="quick-nav-icon">🎓</div>
					<div class="quick-nav-label">졸업관리</div>
				</a> <a href="chat" class="quick-nav-item">
					<div class="quick-nav-icon">💬</div>
					<div class="quick-nav-label">채팅</div>
				</a>
			</div>

			<div class="card" style="grid-column: span 2;">
				<div class="card-header">
					<h3 class="card-title">커뮤니티 인기글</h3>
					<p class="card-description">누적 조회수 TOP 5</p>
				</div>
				<div style="max-height: 300px; overflow-y: auto;">
					<c:forEach var="mostViewedPost" items="${mostViewedPost }">
						<div class="post-item">
							<div class="post-header">
								<span class="badge badge-primary post-category">${mostViewedPost.POST_CATEGORY}</span>
							</div>
							<div class="post-title">
								<a href="/post_detail?post_id=${mostViewedPost.POST_ID}"
									target="_self">${mostViewedPost.POST_TITLE}</a>
							</div>
							<div class="post-meta">
								<span>👍 ${mostViewedPost.POST_LIKE}</span> <span>💬
									${mostViewedPost.COMMENT_NUMBER}</span> <span>👁
									${mostViewedPost.POST_VIEW}</span>
							</div>
						</div>
					</c:forEach>
				</div>
			</div>


			<div class="grid grid-3">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">오늘의 일정</h3>
						<p class="card-description">오늘 수업 일정</p>
					</div>
					<div class="schedule">
						<c:forEach items="${todayClass}" var="todayClass">
							<div class="schedule-item">
								<div class="schedule-time">
									<span>⏰</span> <span>${todayClass.CLASS_TIME}</span> <span
										class="badge badge-primary major-core">${todayClass.MAJOR_CORE}</span>
								</div>
								<div class="schedule-name">${todayClass.COURSE_NAME}</div>
								<div class="schedule-room">📍 ${todayClass.OPEN_CLASSROOM}</div>
							</div>
						</c:forEach>
					</div>
				</div>

				<div class="card">
					<div class="card-header">
						<h3 class="card-title">출석 현황</h3>
						<p class="card-description">이번 학기 출석률</p>
					</div>

					<div class="stat-card">
						<c:set var="totalLate" value="0" />
						<c:set var="totalAbsence" value="0" />
						<c:set var="totalDays" value="0" />
						<c:forEach var="item" items="${AttendanceSummaryList}">
							<c:set var="totalLate" value="${totalLate + item.lateCount}" />
							<c:set var="totalAbsence"
								value="${totalAbsence + item.absenceCount}" />
							<c:set var="totalDays" value="${totalDays + item.openTotalDays}" />
						</c:forEach>
						<div class="stat-icon success">✓</div>
						<div>
							<div class="stat-value">
								<c:choose>
									<c:when test="${totalDays > 0}">
										<fmt:formatNumber
											value="${((totalDays-totalAbsence-(totalLate/2.0)) * 100 /totalDays)}"
											pattern="#.#" />%
              						</c:when>
									<c:otherwise>
				              			0%
				              		</c:otherwise>
								</c:choose>
							</div>
							<div class="stat-label">출석률</div>
						</div>
					</div>
					<div class="progress" style="margin: 16px 0;">
						<div class="progress-bar"
							style="width: ${((totalDays-totalAbsence-(totalLate/2.0)) * 100 /totalDays)}%;"></div>
					</div>
					<div class="attendance-stats">
						<div class="attendance-stat">
							<div class="attendance-stat-label">출석</div>
							<div class="attendance-stat-value" style="color: var(--success);">
								<fmt:formatNumber
									value="${totalDays-totalAbsence-(totalLate/2.0)}"
									maxFractionDigits="0" />
								일
							</div>
						</div>
						<div class="attendance-stat">
							<div class="attendance-stat-label">지각</div>
							<div class="attendance-stat-value" style="color: var(--warning);">${totalLate}</div>
						</div>
						<div class="attendance-stat">
							<div class="attendance-stat-label">결석</div>
							<div class="attendance-stat-value" style="color: var(--danger);">${totalAbsence}</div>
						</div>
						<div class="stat-label">총 출석일 : ${totalDays}일</div>
					</div>
					<a href="attendance" class="btn btn-outline"
						style="width: 100%; margin-top: 16px;">상세보기</a>
				</div>

				<div class="card">
					<div class="card-header">
						<h3 class="card-title">졸업 요건 진행도</h3>
						<p class="card-description">학점 이수 현황</p>
					</div>
					<div>
						<div class="requirement-item">
							<div class="requirement-header">
								<span class="requirement-label">전공</span> <span
									class="requirement-value">${creditMajorGeneral.majorCredit}/100 학점</span>
							</div>
							<div class="progress">
								<div class="progress-bar" style="width: ${creditMajorGeneral.majorProgressBar}%;"></div>
							</div>
						</div>
						
						<div class="requirement-item">
							<div class="requirement-header">
								<span class="requirement-label">교양</span> <span
									class="requirement-value">${creditMajorGeneral.generalCredit}/30 학점</span>
							</div>
							<div class="progress">
								<div class="progress-bar"
									style="width: ${creditMajorGeneral.generalProgressBar}%; background: var(--tertiary);"></div>
							</div>
						</div>
						<div
							style="padding-top: 16px; padding-bottom: 16px; border-top: 1px solid var(--border); display: flex; justify-content: space-between; font-weight: 600;">
							<span>총 이수학점</span> <span style="color: var(--primary);">${studentCredit }/130</span>
						</div>
						<div
							style="padding-top: 0px; border-top: 1px solid var(--border); display: flex; justify-content: space-between; font-weight: 600;">
							<a href="/graduation" class="btn btn-outline"
								style="width: 100%; margin-top: 16px;">상세보기</a>
						</div>
					</div>
				</div>

				<!-- <div class="card">
          <div class="card-header">
            <h3 class="card-title">학사 공지</h3>
            <p class="card-description">최근 공지사항</p>
          </div>
          <div style="max-height: 300px; overflow-y: auto;">
            <div class="notice-item">
              <div class="notice-title">
                <span class="notice-important">🔔</span>
                2024-1학기 수강신청 안내
              </div>
              <div class="notice-date">2024.01.15</div>
            </div>
            <div class="notice-item">
              <div class="notice-title">학사일정 변경 공지</div>
              <div class="notice-date">2024.01.14</div>
            </div>
            <div class="notice-item">
              <div class="notice-title">
                <span class="notice-important">🔔</span>
                장학금 신청 안내
              </div>
              <div class="notice-date">2024.01.13</div>
            </div>
            <div class="notice-item">
              <div class="notice-title">도서관 이용시간 변경</div>
              <div class="notice-date">2024.01.12</div>
            </div>
          </div>
          <button class="btn btn-outline" style="width: 100%; margin-top: 16px;">전체보기</button>
        </div> -->


			</div>
		</div>
	</main>

	<script>
    // 슬라이더 기능
    let currentSlide = 0;
    const slides = document.querySelectorAll('.slide');
    const sliderWrapper = document.getElementById('sliderWrapper');
    const dotsContainer = document.getElementById('sliderDots');

    // 도트 생성
    slides.forEach((_, index) => {
      const dot = document.createElement('div');
      dot.className = 'dot' + (index === 0 ? ' active' : '');
      dot.onclick = () => goToSlide(index);
      dotsContainer.appendChild(dot);
    });

    function goToSlide(index) {
      currentSlide = index;
      sliderWrapper.style.transform = `translateX(-${currentSlide * 100}%)`;
      
      document.querySelectorAll('.dot').forEach((dot, i) => {
        dot.classList.toggle('active', i === currentSlide);
      });
    }

    function nextSlide() {
      currentSlide = (currentSlide + 1) % slides.length;
      goToSlide(currentSlide);
    }

    // 자동 슬라이드
    setInterval(nextSlide, 5000);
  </script>
</body>
</html>
