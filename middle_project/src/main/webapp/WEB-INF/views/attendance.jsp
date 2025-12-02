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
<title>출석관리 - CampUS</title>
<link rel="stylesheet" href="/css/common.css">
<link rel="stylesheet" href="/css/attendance_style.css">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
</head>
<body>
	<header class="header">
		<div class="header-content">
			<a href="dashboard.jsp" class="logo">CampUS</a>
			<nav>
				<ul class="nav-menu">
					<li><a href="dashboard.jsp">대시보드</a></li>
					<li><a href="timetable.jsp">시간표</a></li>
					<li><a href="courses.jsp">강의조회</a></li>
					<li><a href="community.jsp">커뮤니티</a></li>
					<li><a href="attendance.jsp" class="active">출석관리</a></li>
					<li><a href="graduation.jsp">졸업관리</a></li>
					<li><a href="chat.jsp">채팅</a></li>
				</ul>
			</nav>
			<div class="user-menu">
				<div class="user-info">
					<div class="user-name">홍길동</div>
					<div class="user-role">20210001 · 컴퓨터공학과</div>
				</div>
				<a href="mypage.jsp" class="btn btn-outline">마이페이지</a>
				<!-- 빈칸발견 -->
				<a href="login.jsp" class="btn btn-outline">로그아웃</a>
				<!-- 빈칸발견 -->
			</div>
		</div>
	</header>

	<main class="main-content">
		<div class="container">
			<div class="attendance-header">
				<div class="page-header">
					<h1 class="page-title">출석관리</h1>
					<p class="page-description">출석 현황 및 증빙서류 제출</p>
				</div>
			</div>

			<div class="grid grid-3">
				<div class="card">
					<div class="stat-card">
						<div class="stat-icon success">✓</div>
						<div>
							<div class="stat-value">
								<c:choose>
									<c:when test="${TotalDays > 0}">
										<fmt:formatNumber
											value="${((TotalDays-AttendanceSummaryList[0].absenceCount-(AttendanceSummaryList[0].lateCount/2)) * 100 /TotalDays)}"
											pattern="#" />%
              		</c:when>
									<c:otherwise>
              			0%
              		</c:otherwise>
								</c:choose>
							</div>
							<div class="stat-label">전체 출석률</div>
						</div>
					</div>
				</div>

				<div class="card">
					<div class="stat-card">
						<div class="stat-icon warning">⏰</div>
						<div>
							<div class="stat-value">${AttendanceSummaryList[0].lateCount}회</div>
							<div class="stat-label">지각</div>
						</div>
					</div>
				</div>

				<div class="card">
					<div class="stat-card">
						<div class="stat-icon danger">✗</div>
						<!-- 빈칸발견 -->
						<div>
							<div class="stat-value">${AttendanceSummaryList[0].absenceCount}회</div>
							<div class="stat-label">결석</div>
						</div>
					</div>
				</div>
			</div>

			<div class="card">
				<div class="card-header">
					<h3 class="card-title">과목별 출석 현황</h3>
				</div>

				<c:forEach var="SummaryList" items="${AttendanceSummaryList}">
					<c:set var="detaillist" value="false" />
					<div class="course-attendance">
						<div class="attendance-summary">
							<div class="course-name">${SummaryList.courseName}</div>
							<span class="badge badge-success"> <fmt:formatNumber
									value="${((SummaryList.openTotalDays-SummaryList.absenceCount-(SummaryList.absenceCount/2))*100/SummaryList.openTotalDays)}"
									pattern="#" />%
							</span>
							<!-- 빈칸발견 -->
						</div>
						<div class="progress">
							<div class="progress-bar" style="width: ${((SummaryList.openTotalDays-SummaryList.absenceCount-(SummaryList.absenceCount/2))*100/SummaryList.openTotalDays)}%;"></div>
						</div>
						<div class="attendance-grid">
							<div class="attendance-stat-box">
								<div class="attendance-stat-label">총 수업</div>
								<div class="attendance-stat-value">${SummaryList.openTotalDays}회</div>
							</div>
							<div class="attendance-stat-box">
								<div class="attendance-stat-label">출석</div>
								<div class="attendance-stat-value"
									style="color: var(--success);">${SummaryList.openTotalDays-SummaryList.absenceCount}회</div>
							</div>
							<div class="attendance-stat-box">
								<div class="attendance-stat-label">지각</div>
								<div class="attendance-stat-value"
									style="color: var(--warning);">${SummaryList.lateCount}회</div>
							</div>
							<div class="attendance-stat-box">
								<div class="attendance-stat-label">결석</div>
								<div class="attendance-stat-value" style="color: var(--danger);">${SummaryList.absenceCount}회</div>
							</div>
						</div>


						<div class="attendance-detail-section">
							<h4 style="font-weight: 600; margin-bottom: 16px;">지각/결석 내역</h4>
							<c:set var="printedIds" value="" />

							<c:forEach var="AttendDetailList" items="${AttendanceDetailList}">
								<c:set var="currentKey"
									value="${AttendDetailList.attendDate}-${AttendDetailList.attendCondition}" />
								<c:if test="${SummaryList.openId == AttendDetailList.openId 
                 							&& not fn:contains(printedIds, currentKey)}">

									<c:set var="detaillist" value="true" />

									<div class="attendance-date-item">
										<div class="attendance-date-info">
											<div class="attendance-date">${AttendDetailList.attendDate}</div>
											<div class="attendance-status late">${AttendDetailList.attendCondition}</div>
										</div>
										<button class="btn btn-tertiary"
											onclick="openAttendanceModal('${SummaryList.courseName}', '${AttendDetailList.attendDate}')">
											증빙서류 제출</button>
									</div>

									<c:set var="printedIds" value="${printedIds},${currentKey}" />
								</c:if>
							</c:forEach>
						</div>
					</div>
				</c:forEach>

			</div>
	</main>

	<div id="attendanceModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3 class="modal-title">증빙서류 제출</h3>
				<p
					style="color: var(--text-secondary); font-size: 14px; margin-top: 8px;">결석
					또는 지각에 대한 증빙서류를 제출하세요.</p>
			</div>
			<!-- form태그 action="saveAttendReason" method='post' enctype='multipart/form-data' 추가 -->
			<form action="saveAttendReason" method='post' enctype='multipart/form-data'>
				<div class="form-group">
					<label class="form-label" for="course">과목</label> 
					<input type="text" id="course" name="courseName" class="form-input" readonly>  <!-- name="courseName" 추가-->
				</div>

				<div class="form-group">
					<label class="form-label" for="date">날짜</label> 
					<input type="text" id="date" name="attendDate" class="form-input" readonly> <!-- name="attendDate" 추가 -->
				</div>

				<div class="form-group">
					<label class="form-label" for="reason">사유</label>
					<textarea id="reason" name="attendFileReason" class="form-textarea"
						placeholder="결석/지각 사유를 입력하세요"></textarea> <!-- name="attendFileReason" 추가 -->
				</div>

				<div class="form-group">
					<label class="form-label" for="file">증빙서류</label> 
					<input type="file" id="file" name="file" class="form-input"
						accept=".pdf,.jpg,.jpeg,.png"> <!--name="file" 추가 -->
					<p
						style="color: var(--text-secondary); font-size: 12px; margin-top: 8px;">PDF,
						JPG, PNG 파일만 업로드 가능합니다.</p>
				</div>

				<div class="modal-footer">
					<!-- 빈칸발견 -->
					<button type="button" class="btn btn-outline"
						onclick="document.getElementById('attendanceModal').classList.remove('active')">취소</button>
					<button type="submit" class="btn btn-primary">제출하기</button>
					<!-- 빈칸발견 -->
				</div>
			</form>
		</div>
	</div>

	<script>
		function openAttendanceModal(course, date) {
			document.getElementById('course').value = course;
			document.getElementById('date').value = date;
			document.getElementById('attendanceModal').classList.add('active');
		}
	</script>
</body>
</html>
