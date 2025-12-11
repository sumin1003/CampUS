<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>강의조회 - CampUS</title>
<link rel="stylesheet" href="/css/courses.css">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="/js/minwoongJS/courses.js"></script>
</head>
<body>
	<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="main-content">
		<div class="container">
			<div class="page-header">
				<h1 class="page-title">강의조회</h1>
				<p class="page-description">수강 중인 강의 목록</p>
			</div>

			<div class="search-box">
				<div class="search-input-wrapper">
					<span class="search-icon"></span> <select name="searchType"
						class="form-select" style="width: 100px">
						<option value="default">--선택--</option>
						<option value="courseName">강의명</option>
						<option value="profName">교수명</option>
						<option value="courseId">강의코드</option>
					</select> <input type="text" name="searchKey"
						class="form-input search-input" placeholder="강의명, 교수명, 강의코드로 검색"
						style="width: 90%">
				</div>
			</div>

			<div class="grid grid-2" data-searchType="default"
				data-searchKey="default" data-pageNum="1">
				<div class="course-card">
					<div class="course-header">
						<div class="course-icon">📚</div>
						<div class="course-info">
							<div class="course-title">강의명</div>
							<div class="course-code">강의코드</div>
						</div>
						<!-- <span class="badge badge-warning"> ${cList.MAJOR_CORE} </span> -->
						<span class="major-core">전공/필수</span>
					</div>
					<div class="course-details">
						<div class="course-detail-row">
							<span class="course-detail-label">교수</span> <span
								class="course-detail-value">교수 이름</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">학점</span> <span
								class="course-detail-value">3학점</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">학기</span> <span
								class="course-detail-value">2025-1학기</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">시간</span> <span
								class="course-detail-value">목 09:00~12:00</span>
						</div>
						<div class="course-detail-row">
							<span class="course-detail-label">강의실</span> <span
								class="course-detail-value">공학관 12호</span>
						</div>
					</div>
					<button class="btn btn-primary" style="width: 100%;"
						onclick="window.open('course_detail.jsp', '_blank')">강의
						상세보기</button>
				</div>
			</div>
			<!-- end of courseList -->
			<div class="pagination">

				<a href="#" class="page-btn">&lt</a> <a href="#" class="page-btn">1</a>
				<a href="#" class="page-btn">&gt</a>

			</div>
		</div>
	</main>
</body>
</html>
