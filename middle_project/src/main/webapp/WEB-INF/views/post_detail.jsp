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
	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
	<script type="text/javascript" src="/js/minjungJS/minjung_post_detail.js"></script>

</head>
<body>
	<jsp:include page="/WEB-INF/views/common/header.jsp" />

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
								<span>익명</span> <span> <fmt:formatDate
										value="${post.post_date}" pattern="yyyy-MM-dd HH:mm:ss" />
								</span>
							</div>
							<div class="post-detail-stats">
								<span>👍 ${post.post_like}</span> <span>💬 <c:out
										value="${commentsCount}" default="0" /></span> <span>👁
									${post.post_view}</span>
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
										<img src="/minjung_files/community/${file.post_file_md5}"
											alt="${file.post_file_origin}"
											style="max-width: 100%; border-radius: 8px; margin-bottom: 12px;"
											onerror="this.style.display='none'; console.error('이미지 로드 실패:',this.src);" />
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
					<%-- 댓글 개수를 Controller에서 받은 commentsCount 변수로 표시 --%>
					<h3 style="font-weight: 600; margin-bottom: 20px;">
						댓글 <span id="commentCountDisplay"><c:out
								value="${commentsCount}" default="0" /></span> 개
					</h3>

					<div class="comment-input-area">
						<%-- JS의 fetch와 일치하도록 form action을 /comments_insert로 수정합니다. --%>
						<form action="/comments_insert" method="post" id="commentForm">
							<input type="hidden" name="post_id" value="${post.post_id}">
							<textarea class="form-textarea" name="comments_content"
								placeholder="댓글을 입력하세요" style="margin-bottom: 12px;" required></textarea>
							<button type="button" class="btn btn-primary">댓글 작성</button>
						</form>
					</div>

					<%-- DB에서 불러온 댓글 목록을 표시하는 영역 --%>
					<div class="comment-list" id="commentListArea">
						<c:forEach var="comment" items="${commentsList}">
							<%-- data-comment-id: JS의 수정/삭제 기능을 위해 댓글 ID를 HTML 속성으로 저장 --%>
							<div class="comment-item"
								data-comment-id="${comment.comments_id}"
								data-member-number="${comment.member_number}">
								<div class="comment-header">
									<%-- CommentsVO에 있는 member_name을 사용하여 작성자 이름 출력 --%>
									<span class="comment-author">익명</span> <span
										class="comment-date"> <fmt:formatDate
											value="${comment.comments_date}" pattern="yyyy.MM.dd HH:mm" />
									</span>
								</div>
								<div class="comment-content">${comment.comments_content}</div>
								<div class="comment-actions">
									<%-- 로그인한 사용자와 댓글 작성자가 같을 때만 버튼 표시 --%>
									<c:if
										test="${not empty currentMemberNumber && comment.member_number == currentMemberNumber}">
										<button type="button" class="comment-edit-btn btn-outline"
											onclick="editComment(this)">수정</button>
										<button type="button" class="comment-delete-btn btn-outline"
											onclick="deleteComment(this)">삭제</button>
									</c:if>
								</div>
							</div>
						</c:forEach>
					</div>
				</div>

			</div>
		</div>
	</main>

</body>
</html>