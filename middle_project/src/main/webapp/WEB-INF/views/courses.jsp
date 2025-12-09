<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix='c' uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>강의조회 - CampUS</title>
<link rel="stylesheet" href="/css/common.css">
<link rel="stylesheet" href="/css/courses.css">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="/js/minwoongJS/courses.js"></script>
</head>
<body>
	<header class="header">
		<div class="header-content">
			<a href="/dashboard" class="logo">CampUS</a>
			<nav>
				<ul class="nav-menu">
					<li><a href="/dashboard">대시보드</a></li>
					<li><a href="/timetable">시간표</a></li>
					<li><a href="/courses" class="active">강의조회</a></li>
					<li><a href="/community">커뮤니티</a></li>
					<li><a href="/attendance">출석관리</a></li>
					<li><a href="/graduation">졸업관리</a></li>
					<li><a href="/chat">채팅</a></li>
				</ul>
			</nav>
			<div class="user-menu">
				<div class="user-info">
					<div class="user-name">홍길동</div>
					<div class="user-role">20210001 · 컴퓨터공학과</div>
				</div>
				<a href="/mypage" class="btn btn-outline">마이페이지</a> <a href="/login"
					class="btn btn-outline">로그아웃</a>
			</div>
		</div>
	</header>

	<main class="main-content">
		<div class="container">
			<div class="page-header">
				<h1 class="page-title">강의조회</h1>
				<p class="page-description">수강 중인 강의 목록</p>
			</div>

			<div class="search-box">
				<div class="search-input-wrapper">
					<span class="search-icon">🔍</span> <select name="searchType"
						class="form-select" style="width: 100px">
						<option value="">--선택--</option>
						<option value="courseName">강의명</option>
						<option value="profName">교수명</option>
						<option value="courseId">강의코드</option>
					</select> <input type="text" name="searchKey"
						class="form-input search-input" placeholder="강의명, 교수명, 강의코드로 검색"
						style="width: 90%">
				</div>
			</div>

			<div class="grid grid-2" searchType="" searchKey="">
				<c:forEach var="cList" items="${coursesList}" begin="1" end="12">
					<div class="course-card">
						<div class="course-header">
							<div class="course-icon">📚</div>
							<div class="course-info">
								<div class="course-title">${cList.COURSE_NAME}</div>
								<div class="course-code">${cList.COURSE_ID}</div>
							</div>
							<!-- <span class="badge badge-warning"> ${cList.MAJOR_CORE} </span> -->
							<span class="major-core">${cList.MAJOR_CORE}</span>
						</div>
						<div class="course-details">
							<div class="course-detail-row">
								<span class="course-detail-label">교수</span> <span
									class="course-detail-value">${cList.MEMBER_NAME}</span>
							</div>
							<div class="course-detail-row">
								<span class="course-detail-label">학점</span> <span
									class="course-detail-value">${cList.COURSE_CREDIT}학점</span>
							</div>
							<div class="course-detail-row">
								<span class="course-detail-label">학기</span> <span
									class="course-detail-value">${cList.OPEN_SEMESTER}학기</span>
							</div>
							<div class="course-detail-row">
								<span class="course-detail-label">시간</span> <span
									class="course-detail-value">${cList.OPEN_TIME}</span>
							</div>
							<div class="course-detail-row">
								<span class="course-detail-label">강의실</span> <span
									class="course-detail-value">${cList.OPEN_CLASSROOM}</span>
							</div>
						</div>
						<button class="btn btn-primary" style="width: 100%;"
							onclick="window.open('course_detail.jsp', '_blank')">강의
							상세보기</button>
					</div>
				</c:forEach>
			</div>
			<!-- end of courseList -->
			<div class="pagination">
				<!-- 
				<a href="#" class="page-btn">&lt</a>
				 -->
				<c:forEach var="i" begin="1" end="${pageNum }">
					<a href="#" class="page-btn">${i}</a>
				</c:forEach>
				<!-- 
				<a href="#" class="page-btn">&gt</a>
				 -->
			</div>
		</div>
	</main>
</body>
</html>
