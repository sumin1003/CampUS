<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	
	<title>강의조회 - CampUS</title>
	<link rel="stylesheet" href="/css/common.css">
	<link rel="stylesheet" href="/css/courses_style.css">
</head>

<body>
	<header class="header">
		<div class="header-content">
			<a href="dashboard.jsp" class="logo">CampUS</a>
			<nav>
				<ul class="nav-menu">
					<li><a href="dashboard.jsp">대시보드</a></li>
					<li><a href="timetable.jsp">시간표</a></li>
					<li><a href="courses.jsp" class="active">강의조회</a></li>
					<li><a href="community.jsp">커뮤니티</a></li>
					<li><a href="attendance.jsp">출석관리</a></li>
					<li><a href="graduation.jsp">졸업관리</a></li>
					<li><a href="chat.jsp">채팅</a></li>
				</ul>
			</nav>
			<div class="user-menu">
				<div class="user-info">
					<div class="user-name">홍길동</div>
					<div class="user-role">20210001 · 컴퓨터공학과</div>
				</div>
				<a href="mypage.jsp" class="btn btn-outline">마이페이지</a> <a
					href="login.jsp" class="btn btn-outline">로그아웃</a>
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
					<span class="search-icon">🔍</span> <input type="text"
						class="form-input search-input" placeholder="강의명, 교수명, 강의코드로 검색">
				</div>
			</div>

			<div class="grid grid-2">
				<div class="course-card">
					<div class="course-header">
						<div class="course-icon">📚</div>
						<div class="course-info">
							<div class="course-title">데이터베이스</div>
							<div class="course-code">CS301</div>
						</div>
						<span class="badge badge-primary">전공필수</span>
					</div>
					<div class="course-details">
						<div class="course-detail-row">
							<span class="course-detail-label">교수</span> <span
								class="course-detail-value">김교수</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">학점</span> <span
								class="course-detail-value">3학점</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">시간</span> <span
								class="course-detail-value">월/수 09:00-10:30</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">강의실</span> <span
								class="course-detail-value">공학관 301</span>
						</div>
					</div>
					<button class="btn btn-primary" style="width: 100%;"
						onclick="window.open('course_detail.jsp', '_blank')">강의
						상세보기</button>
				</div>

				<div class="course-card">
					<div class="course-header">
						<div class="course-icon">📚</div>
						<div class="course-info">
							<div class="course-title">알고리즘</div>
							<div class="course-code">CS302</div>
						</div>
						<span class="badge badge-primary">전공필수</span>
					</div>
					<div class="course-details">
						<div class="course-detail-row">
							<span class="course-detail-label">교수</span> <span
								class="course-detail-value">이교수</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">학점</span> <span
								class="course-detail-value">3학점</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">시간</span> <span
								class="course-detail-value">화/목 11:00-12:30</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">강의실</span> <span
								class="course-detail-value">공학관 205</span>
						</div>
					</div>
					<button class="btn btn-primary" style="width: 100%;"
						onclick="window.open('course_detail.jsp', '_blank')">강의
						상세보기</button>
				</div>

				<div class="course-card">
					<div class="course-header">
						<div class="course-icon">📚</div>
						<div class="course-info">
							<div class="course-title">웹프로그래밍</div>
							<div class="course-code">CS303</div>
						</div>
						<span class="badge badge-warning">전공선택</span>
					</div>
					<div class="course-details">
						<div class="course-detail-row">
							<span class="course-detail-label">교수</span> <span
								class="course-detail-value">박교수</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">학점</span> <span
								class="course-detail-value">3학점</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">시간</span> <span
								class="course-detail-value">월/금 14:00-15:30</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">강의실</span> <span
								class="course-detail-value">정보관 401</span>
						</div>
					</div>
					<button class="btn btn-primary" style="width: 100%;"
						onclick="window.open('course_detail.jsp', '_blank')">강의
						상세보기</button>
				</div>

				<div class="course-card">
					<div class="course-header">
						<div class="course-icon">📚</div>
						<div class="course-info">
							<div class="course-title">인공지능</div>
							<div class="course-code">CS304</div>
						</div>
						<span class="badge badge-warning">전공선택</span>
					</div>
					<div class="course-details">
						<div class="course-detail-row">
							<span class="course-detail-label">교수</span> <span
								class="course-detail-value">최교수</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">학점</span> <span
								class="course-detail-value">3학점</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">시간</span> <span
								class="course-detail-value">화/목 14:00-15:30</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">강의실</span> <span
								class="course-detail-value">공학관 501</span>
						</div>
					</div>
					<button class="btn btn-primary" style="width: 100%;"
						onclick="window.open('course_detail.jsp', '_blank')">강의
						상세보기</button>
				</div>
			</div>
		</div>
	</main>
</body>
</html>
