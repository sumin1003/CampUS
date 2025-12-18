<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>마이페이지 - CampUS</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/common.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/mypage_style.css">
</head>
<body>
	<jsp:include page="/WEB-INF/views/common/header.jsp" />

	<main class="main-content">
		<div class="container">
			<div class="page-header">
				<h1 class="page-title">마이페이지</h1>
				<p class="page-description">회원정보 관리</p>
			</div>

			<div class="tabs">
				<ul class="tab-list">
					<li><button class="tab-button active"
							onclick="showTab('profile')">회원정보</button></li>
					<li><button class="tab-button" onclick="showTab('password')">비밀번호
							변경</button></li>
					<li><button class="tab-button" onclick="showTab('settings')">설정</button></li>
					<li><button class="tab-button" onclick="showTab('activity')">내
							활동</button></li>

				</ul>
			</div>

			<!-- 회원정보 탭 -->
			<div id="profile-tab" class="tab-content active">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">회원 정보</h3>
					</div>
					<form id="LoginInfoForm" action="/mypage/updateLoginInfo"
						method="post">
						<div class="form-group">
							<label class="form-label">이메일</label> <input type="email"
								class="form-input" name="email" value="${member_email}">
						</div>

						<div class="form-group">
							<label class="form-label">전화번호</label> <input type="text"
								class="form-input" name="phone" value="${member_phone}">
						</div>

						<div class="form-group">
							<label class="form-label">학번</label> <input type="text"
								class="form-input" value="${MEMBER_NUMBER}" readonly>
						</div>

						<div class="form-group">
							<label class="form-label">이름</label> <input type="text"
								class="form-input" value="${member_name}" readonly>
						</div>

						<div class="form-group">
							<label class="form-label">학과</label> <input type="text"
								class="form-input" value="${major_id}" readonly>
						</div>

						<div class="form-group">
							<label class="form-label">입학년도</label> <input type="text"
								class="form-input" value="${member_ay}" readonly>
						</div>

						<div id="updateMessage"></div>

						<button type="submit" class="btn btn-primary">수정하기</button>

					</form>
				</div>
			</div>

			<!-- 비밀번호 탭 -->
			<div id="password-tab" class="tab-content">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">비밀번호 변경</h3>
						<p class="card-description">계정 보안을 위해 주기적으로 변경해주세요</p>
					</div>
					<form id="passwordForm" action="/mypage/updatePassword"
						method="post">
						<div class="form-group">
							<label class="form-label">현재 비밀번호</label> <input type="password"
								class="form-input" name="currentPassword" placeholder="현재 비밀번호">
						</div>

						<div class="form-group">
							<label class="form-label">새 비밀번호</label> <input type="password"
								class="form-input" name="newPassword" placeholder="새 비밀번호">
						</div>

						<div class="form-group">
							<label class="form-label">새 비밀번호 확인</label> <input
								type="password" class="form-input" name="confirmPassword"
								placeholder="새 비밀번호 확인">
						</div>

						<div id="passwordMessage"></div>

						<button type="submit" class="btn btn-primary">비밀번호 변경</button>
					</form>
				</div>
			</div>

			<!-- 설정 탭 -->
			<div id="settings-tab" class="tab-content">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">알림 설정</h3>
					</div>
					<div class="settings-list">
						<label><span>학사 공지 알림</span> <input type="checkbox"
							checked></label> <label><span>커뮤니티 댓글 알림</span> <input
							type="checkbox" checked></label> <label><span>채팅
								메시지 알림</span> <input type="checkbox" checked></label> <label><span>출석
								알림</span> <input type="checkbox" checked></label>
					</div>
				</div>

				<div class="danger-zone">
					<h3>⚠️ 위험 구역</h3>
					<p>계정을 삭제하면 다음 데이터가 영구적으로 삭제됩니다:</p>
					<ul style="margin: 10px 0; padding-left: 20px;">
						<li>모든 친구 관계 및 채팅 메시지</li>
						<li>작성한 게시글 및 댓글</li>
						<li>개인정보 (이메일, 전화번호 등)</li>
					</ul>
					<p style="color: #dc3545; font-weight: 600;">이 작업은 되돌릴 수 없습니다.</p>
					<button id="deleteAccountBtn" type="button" class="btn">회원
						탈퇴</button>
				</div>
			</div>

			<div id="activity-tab" class="tab-content">
				<div class="card">
					<div class="accordion">

						<div class="accordion-item" id="posts-accordion">
							<button class="accordion-header myPosts-header">
								<span>📌 내가 쓴 게시글</span> <span class="arrow">▼</span>
							</button>
							<div class="accordion-content">
								<div id="myPostsContainer">게시글 목록을 불러옵니다...</div>
								<button id="deleteSelectedPosts"
									class="btn btn-danger btn-sm float-right"
									style="margin-top: 10px; display: none;">선택 삭제</button>
							</div>
						</div>

						<div class="accordion-item" id="comments-accordion">
							<button class="accordion-header myComments-header">
								<span>💬 내가 쓴 댓글</span> <span class="arrow">▼</span>
							</button>
							<div class="accordion-content">
								<div id="myCommentsContainer">댓글 목록을 불러옵니다...</div>
								<button id="deleteSelectedComments"
									class="btn btn-danger btn-sm float-right"
									style="margin-top: 10px; display: none;">선택 삭제</button>
							</div>
						</div>

					</div>
				</div>
			</div>


		</div>
	</main>

	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
	<script src="/js/joohyunJS/mypage.js"></script>
</body>
</html>
