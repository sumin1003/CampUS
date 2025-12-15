<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix='c' uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>졸업관리 - CampUS</title>
<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="/css/graduation_style.css">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

<script src="/js/minwoongJS/graduation.js"></script>

</head>
<body>
	<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="main-content">
		<div class="container">
			<div class="page-header">
				<h1 class="page-title">졸업관리</h1>
				<p class="page-description">전체 이수학점 및 성적 확인</p>
			</div>

			<div class="grid grid-2">
				<div class="overall-progress">
					<div class="overall-progress-value">${studentCredit}/130</div>
					<div class="overall-progress-label">전체 이수학점</div>
					<div class="progress"
						style="max-width: 400px; margin: 0 auto 16px;">
						<div class="progress-bar"></div>
					</div>
					<span class="badge badge-warning"></span>
					<p style="color: var(--text-secondary); margin-top: 16px;">졸업까지
						24학점 남았습니다.</p>
				</div>

				<div class="total-gpa-card">
					<div class="total-gpa-label">전 학년 총 평점</div>
					<div class="total-gpa-value">${studentGPA}</div>
					<div class="total-gpa-max">/ 4.5</div>
				</div>
			</div>

			<div class="card">
				<div class="card-header">
					<h3 class="card-title">학기별 성적</h3>
					<p class="card-description">학기별 이수 과목 및 성적</p>
				</div>
				<c:forEach var="semesterMap" items="${semesterMap}">
					<div class="semester-grade-card">
						<div class="semester-header">
							<div class="semester-title">${semesterMap.key}학기</div>
							<span class="semester-gpa">${semesterGpaMap[semesterMap.key]}
								/ 4.5</span>
						</div>
						<!-- <div style="display:flex; justify-content:center; align-items:center;"> -->
						<div style="display: none;">
							<c:forEach var="hashMap" items="${semesterMap.value}">
								<div class="course-grade-item" >
									<div class="course-grade-info">
										<div class="course-grade-name">${hashMap.COURSE_NAME }</div>
										<div class="course-grade-details">${hashMap.MAJOR_CORE}
											· ${hashMap.COURSE_CREDIT }학점</div>
									</div>
									<div class="course-grade-badge ${hashMap.ENROLL_GRADE }">${hashMap.ENROLL_GRADE }</div>
								</div>
							</c:forEach>
						</div>
						<div>
							<button class="btn btn-outline detail">자세히 보기</button>
						</div>
					</div>
					<!-- end of semester-grade-card  -->
				</c:forEach>
			</div>
		</div>
	</main>
</body>
</html>
