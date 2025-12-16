<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="ko">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<title>강의조회 - CampUS</title>
	<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
	<link rel="stylesheet" href="/css/courses.css">
	<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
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
					<select name="searchType" class="form-select" style="width: 100px">
						<option value="default">--선택--</option>
						<option value="courseName">강의명</option>
						<option value="profName">교수명</option>
						<option value="courseId">강의코드</option>
					</select> 
					<select name="semester" class="form-select" style="width: 130px; margin-left: 10px;">
						<option value="default">전체</option>
						<c:forEach var="semesterMap" items="${semesterMap}">
							<option value="${semesterMap.key}">${semesterMap.value }</option>
						</c:forEach>
					</select>
					<input type="text" name="searchKey" class="form-input search-input"
						placeholder="강의명, 교수명, 강의코드로 검색" style="width: 70%; margin-left: 10px;">
				</div>
			</div>

			<div class="grid grid-2" data-searchType="default"
				data-searchKey="default"></div>
			<!-- end of courseList -->
			<div class="pagination">
				<a href="#" class="page-btn">&lt</a> <a href="#" class="page-btn">1</a>
				<a href="#" class="page-btn">&gt</a>
			</div>
		</div>
	</main>
</body>
</html>
