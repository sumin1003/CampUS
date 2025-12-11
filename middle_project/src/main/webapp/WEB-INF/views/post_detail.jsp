<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>게시글 상세 - CampUS</title>
<link rel="stylesheet" href="/css/common.css">
<link rel="stylesheet" href="/css/post_detail_style.css">
<style>
</style>
</head>
<body>
	<jsp:include page="/WEB-INF/views/common/header.jsp" />
	<%-- <header class="header">
		<div class="header-content">
			<a href="dashboard.jsp" class="logo">CampUS</a>
			<nav>
				<ul class="nav-menu">
					<li><a href="dashboard.jsp">대시보드</a></li>
					<li><a href="timetable.jsp">시간표</a></li>
					<li><a href="courses.jsp">강의조회</a></li>
					<li><a href="community.jsp" class="active">커뮤니티</a></li>
					<li><a href="attendance.jsp">출석관리</a></li>
					<li><a href="graduation.jsp">졸업관리</a></li>
					<li><a href="chat.jsp">채팅</a></li>
				</ul>
			</nav>
			<!-- 헤더 부분 -->
			<div class="user-menu">
				<div class="user-info">
					<div class="user-name">${sessionScope.loginMember.member_name}</div>
					<div class="user-role">${sessionscope.loginMember.member_id}
						· ${sessionScope.loginMember.department}</div>
				</div>
				<a href="mypage.jsp" class="btn btn-outline">마이페이지</a> <a
					href="/logout" class="btn btn-outline">로그아웃</a>
			</div>
		</div>
	</header> --%>

	<main class="main-content">
		<div class="container">
			<div class="post-detail-container">
				<div id="postData" data-post-id="${post.post_id}"
					data-is-author="${isAuthor}"></div>
				<button class="btn btn-outline"
					onclick="window.location.href='/community'"
					style="margin-bottom: 20px;">← 목록으로</button>

				<div class="post-detail-card">
					<div class="post-detail-header">
						<div style="margin-bottom: 12px;">
							<c:set var="badgeClass">
								<c:choose>
									<c:when test="${post.post_category == '스터디'}">badge-primary</c:when>
									<c:when test="${post.post_category == '질문'}">badge-success</c:when>
									<c:when test="${post.post_category == '동아리'}">badge-danger</c:when>
									<c:when test="${post.post_category == '맛집'}">badge-warning</c:when>
									<c:when test="${post.post_category == '마타'}">badge-primary</c:when>
									<c:when test="${post.post_category == '대타'}">badge-success</c:when>
									<c:otherwise>badge-primary</c:otherwise>
								</c:choose>
							</c:set>
							<span class="badge ${badgeClass}">${post.post_category}</span>
						</div>
						<h1 class="post-detail-title">${post.post_title}</h1>
						<div class="post-detail-meta">
							<div class="post-detail-author">
								<span>${post.post_nickname}</span> <span> <fmt:formatDate
										value="${post.post_date}" pattern="yyyy-MM-dd HH:mm:ss" />
								</span>
							</div>
							<div class="post-detail-stats">
								<span>👍 ${post.post_like}</span> <span>💬 0</span>
								<!-- 댓글 기능은 나중에 -->
								<span>👁 ${post.post_view}</span>
							</div>
						</div>
					</div>

					<div class="post-detail-content">

						<div id="postContentText">
							<c:out value="${post.post_content}" escapeXml="false" />
						</div>

						<!--  <p>데이터베이스 과목 같이 공부하실 분 구합니다.</p>
            <p>주 2회 정도 만나서 공부하려고 합니다.</p>
            <p>중간고사 대비해서 함께 준비하면 좋을 것 같아요!</p>
            <p>관심있으신 분들은 댓글 남겨주세요 😊</p> -->


						<!--  <div class="post-detail-images">
            <div class="post-detail-image"></div>
            <div class="post-detail-image"></div>
          </div> -->

						<!-- 첨부 이미지가 있으면 표시 -->
						<c:if test="${not empty post.fileList}">
							<div style="margin-top: 16px;">
								<c:forEach var="file" items="${post.fileList}">
									<c:if test="${not empty file.post_file_md5}">
										<img
											src="${pageContext.request.contextPath}/minjung_files/community/${file.post_file_md5}"
											alt="${file.post_file_origin}"
											style="max-width: 100%; border-radius: 8px; margin-bottom: 12px;" />
									</c:if>
								</c:forEach>
							</div>
						</c:if>
					</div>
					<div class="post-detail-actions">
						<form action="/like" method="post" style="display: inline;">
							<button type="button" class="btn btn-primary">👍 좋아요
								${post.post_like}</button>
						</form>
						<form action="/share" method="post" style="display: inline;">
							<button type="button" class="btn btn-outline">공유하기</button>
						</form>
						<form action="/report" method="post" style="display: inline;">
							<button type="button" class="btn btn-outline">신고하기</button>
						</form>

						<c:if test="${isAuthor}">
							<button type="button" onclick="editPost()"
								class="btn btn-outline">수정</button>
							<button type="button" onclick="deletePost()"
								class="btn btn-outline">삭제</button>
						</c:if>
					</div>
				</div>

				<div class="comment-section">
					<h3 style="font-weight: 600; margin-bottom: 20px;">댓글 0개</h3>

					<div class="comment-input-area">
						<form action="/comment" method="post">
							<input type="hidden" name="post_id" value="${post.post_id}">
							<textarea class="form-textarea" name="comment_content"
								placeholder="댓글을 입력하세요" style="margin-bottom: 12px;"></textarea>
							<button type="submit" class="btn btn-primary">댓글 작성</button>
					</div>

					<!-- 댓글 목록은 나중에 구현 -->
					<!--<div class="comment-item">
						<div class="comment-header">
							<span class="comment-author">철수</span> <span class="comment-date">2024.01.15
								15:00</span>
						</div>
						<div class="comment-content">저도 참여하고 싶습니다!</div>
					</div>

					<div class="comment-item">
						<div class="comment-header">
							<span class="comment-author">영희</span> <span class="comment-date">2024.01.15
								15:30</span>
						</div>
						<div class="comment-content">언제 만나실 계획이신가요?</div>
					</div>

					<div class="comment-item">
						<div class="comment-header">
							<span class="comment-author">민수</span> <span class="comment-date">2024.01.15
								16:00</span>
						</div>
						<div class="comment-content">저도 같이 하고 싶어요! 연락 부탁드립니다.</div>
					</div>
				</div>
			</div>
		</div> -->
	</main>

	<script src="/js/minjungJS/minjung_post_detail.js"></script>
</body>
</html>
