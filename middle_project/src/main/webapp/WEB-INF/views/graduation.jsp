<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>졸업관리 - CampUS</title>
<link rel="stylesheet" href="/css/common.css">
<link rel="stylesheet" href="/css/graduation_style.css">

</head>
<body>
	<header class="header">
		<div class="header-content">
			<a href="dashboard" class="logo">CampUS</a>
			<nav>
				<ul class="nav-menu">
					<li><a href="dashboard">대시보드</a></li>
					<li><a href="timetable">시간표</a></li>
					<li><a href="courses">강의조회</a></li>
					<li><a href="community">커뮤니티</a></li>
					<li><a href="attendance">출석관리</a></li>
					<li><a href="graduation" class="active">졸업관리</a></li>
					<li><a href="chat">채팅</a></li>
				</ul>
			</nav>
			<div class="user-menu">
				<div class="user-info">
					<div class="user-name">홍길동</div>
					<div class="user-role">20210001 · 컴퓨터공학과</div>
				</div>
				<a href="mypage" class="btn btn-outline">마이페이지</a> <a href="login"
					class="btn btn-outline">로그아웃</a>
			</div>
		</div>
	</header>

	<main class="main-content">
		<div class="container">
			<div class="page-header">
				<h1 class="page-title">졸업관리</h1>
				<p class="page-description">전체 이수학점 및 성적 확인</p>
			</div>

			<div class="grid grid-2">
				<div class="overall-progress">
					<div class="overall-progress-value">90/114</div>
					<div class="overall-progress-label">전체 이수학점</div>
					<div class="progress"
						style="max-width: 400px; margin: 0 auto 16px;">
						<div class="progress-bar" style="width: 50%;"></div>
					</div>
					<span class="badge badge-warning">79%</span>
					<p style="color: var(--text-secondary); margin-top: 16px;">졸업까지
						24학점 남았습니다.</p>
				</div>

				<div class="total-gpa-card">
					<div class="total-gpa-label">전 학년 총 평점</div>
					<div class="total-gpa-value">3.82</div>
					<div class="total-gpa-max">/ 4.5</div>
				</div>
			</div>

			<div class="card">
				<div class="card-header">
					<h3 class="card-title">학기별 성적</h3>
					<p class="card-description">학기별 이수 과목 및 성적</p>
				</div>

				<div class="semester-grade-card">
					<div class="semester-header">
						<div class="semester-title">2021학년도 1학기</div>
						<div class="semester-gpa">3.95 / 4.5</div>
					</div>
					<div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">자료구조</div>
								<div class="course-grade-details">전공필수 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-a-plus">A+</div>
						</div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">이산수학</div>
								<div class="course-grade-details">전공필수 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-a">A0</div>
						</div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">프로그래밍기초</div>
								<div class="course-grade-details">전공필수 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-a-plus">A+</div>
						</div>
					</div>
				</div>

				<div class="semester-grade-card">
					<div class="semester-header">
						<div class="semester-title">2021학년도 2학기</div>
						<div class="semester-gpa">3.75 / 4.5</div>
					</div>
					<div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">운영체제</div>
								<div class="course-grade-details">전공필수 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-a">A0</div>
						</div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">컴퓨터구조</div>
								<div class="course-grade-details">전공필수 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-b-plus">B+</div>
						</div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">알고리즘</div>
								<div class="course-grade-details">전공필수 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-a-plus">A+</div>
						</div>
					</div>
				</div>

				<div class="semester-grade-card">
					<div class="semester-header">
						<div class="semester-title">2022학년도 1학기</div>
						<div class="semester-gpa">3.85 / 4.5</div>
					</div>
					<div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">컴퓨터네트워크</div>
								<div class="course-grade-details">전공필수 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-b-plus">B+</div>
						</div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">데이터베이스설계</div>
								<div class="course-grade-details">전공필수 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-a">A0</div>
						</div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">소프트웨어공학</div>
								<div class="course-grade-details">전공선택 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-a-plus">A+</div>
						</div>
					</div>
				</div>

				<div class="semester-grade-card">
					<div class="semester-header">
						<div class="semester-title">2022학년도 2학기</div>
						<div class="semester-gpa">3.70 / 4.5</div>
					</div>
					<div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">인공지능</div>
								<div class="course-grade-details">전공선택 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-a-plus">A+</div>
						</div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">웹프로그래밍</div>
								<div class="course-grade-details">전공선택 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-b-plus">B+</div>
						</div>
						<div class="course-grade-item">
							<div class="course-grade-info">
								<div class="course-grade-name">모바일프로그래밍</div>
								<div class="course-grade-details">전공선택 · 3학점</div>
							</div>
							<div class="course-grade-badge grade-a">A0</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</main>
</body>
</html>
