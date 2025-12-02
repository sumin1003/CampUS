<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	
	<title>채팅 - CampUS</title>
	
	<link rel="stylesheet" href="/css/common.css">
	<link rel="stylesheet" href="/css/chat_style.css">
	
	<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
	<script type="text/javascript" src="/js/hyeyoonJS/chat_js.js"></script>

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
					<li><a href="attendance.jsp">출석관리</a></li>
					<li><a href="graduation.jsp">졸업관리</a></li>
					<li><a href="chat.jsp" class="active">채팅</a></li>
				</ul>
			</nav>
			<div class="user-menu">
				<div class="user-info">
					<div class="user-name">${sessionScope.id}</div>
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
				<h1 class="page-title">채팅</h1>
				<p class="page-description">친구와 1:1 채팅</p>
			</div>

			<div class="chat-header-actions">
				<button class="btn btn-primary"
					onclick="document.getElementById('newChatModal').classList.add('active')">+
					새 채팅</button>
				<button class="btn btn-outline"
					onclick="document.getElementById('addFriendModal').classList.add('active')">+
					친구 추가</button>
				<button class="btn btn-outline"
					onclick="document.getElementById('friendListModal').classList.add('active')">친구
					목록</button>
			</div>

			<div class="chat-container">
				<div class="chat-sidebar">
					<div class="chat-sidebar-header">
						<h3 style="font-weight: 600;">💬 채팅</h3>
					</div>

					<div class="friend-item active">
						<div class="friend-avatar">김</div>
						<div class="friend-info">
							<div class="friend-name">김철수</div>
							<div class="friend-status">온라인</div>
						</div>
						<span class="friend-unread">3</span>
					</div>

					<div class="friend-item">
						<div class="friend-avatar">이</div>
						<div class="friend-info">
							<div class="friend-name">이영희</div>
							<div class="friend-status">5분 전</div>
						</div>
					</div>

					<div class="friend-item">
						<div class="friend-avatar">박</div>
						<div class="friend-info">
							<div class="friend-name">박민수</div>
							<div class="friend-status">1시간 전</div>
						</div>
						<span class="friend-unread">1</span>
					</div>

					<div class="friend-item">
						<div class="friend-avatar">정</div>
						<div class="friend-info">
							<div class="friend-name">정수진</div>
							<div class="friend-status">어제</div>
						</div>
					</div>
				</div>

				<div class="chat-main">
					<div class="chat-header">
						<h3 style="font-weight: 600;">김철수</h3>
						<p
							style="color: var(--text-secondary); font-size: 14px; margin-top: 4px;">온라인</p>
					</div>

					<div class="chat-messages">
						<div class="message">
							<div class="message-avatar">김</div>
							<div class="message-content">
								<div class="message-author">김철수</div>
								<div class="message-bubble">안녕! 오늘 과제 했어?</div>
								<div class="message-time">14:30</div>
							</div>
						</div>

						<div class="message mine">
							<div class="message-avatar">홍</div>
							<div class="message-content">
								<div class="message-author">나</div>
								<div class="message-bubble">아직 안 했어 ㅠㅠ</div>
								<div class="message-time">14:32</div>
							</div>
						</div>

						<div class="message">
							<div class="message-avatar">김</div>
							<div class="message-content">
								<div class="message-author">김철수</div>
								<div class="message-bubble">나도 아직인데 같이 할래?</div>
								<div class="message-time">14:35</div>
							</div>
						</div>

						<div class="message mine">
							<div class="message-avatar">홍</div>
							<div class="message-content">
								<div class="message-author">나</div>
								<div class="message-bubble">좋아! 언제 만날까?</div>
								<div class="message-time">14:40</div>
							</div>
						</div>

						<div class="message">
							<div class="message-avatar">김</div>
							<div class="message-content">
								<div class="message-author">김철수</div>
								<div class="message-bubble">오늘 저녁 6시에 도서관 어때?</div>
								<div class="message-time">14:42</div>
							</div>
						</div>

						<div class="message mine">
							<div class="message-avatar">홍</div>
							<div class="message-content">
								<div class="message-author">나</div>
								<div class="message-bubble">오케이! 그때 보자</div>
								<div class="message-time">14:45</div>
							</div>
						</div>
					</div>

					<div class="chat-input-area">
						<input type="text" class="form-input chat-input"
							placeholder="메시지를 입력하세요...">
						<button class="btn btn-primary">전송</button>
					</div>
				</div>
			</div>
		</div>
	</main>

	<div id="newChatModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3 class="modal-title">새 채팅 시작</h3>
			</div>
			<form>
				<div class="form-group">
					<label class="form-label" for="newChatFriendSearch">친구 검색</label> 
					<input
						type="text" id="newChatFriendSearch" class="form-input" name="search_friend"
						placeholder="채팅할 친구의 학번 또는 이름 입력">
				</div>

				<div style="margin: 20px 0;">
					<div
						style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">
						<div
							style="display: flex; justify-content: space-between; align-items: center;">
							<div>
								<div style="font-weight: 600;">최민호</div>
								<div style="color: var(--text-secondary); font-size: 14px;">20210045
									· 컴퓨터공학과</div>
							</div>
							<button type="button" class="btn btn-primary">채팅 시작</button>
						</div>
					</div>
				</div>

				<div class="modal-footer">
					<button type="button" class="btn btn-outline"
						onclick="document.getElementById('newChatModal').classList.remove('active')">닫기</button>
				</div>
			</form>
		</div>
	</div>

	<div id="addFriendModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3 class="modal-title">친구 추가</h3>
			</div>
			<form>
				<div class="form-group">
					<label class="form-label" for="friendSearch">학번 또는 이름으로 검색</label>
					<input type="text" id="friendSearch" class="form-input" name="search_friend"
						placeholder="학번 또는 이름 입력">
				</div>

				<div style="margin: 20px 0;">
					<div
						style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">
						<div
							style="display: flex; justify-content: space-between; align-items: center;">
							<div>
								<div style="font-weight: 600;">최민호</div>
								<div style="color: var(--text-secondary); font-size: 14px;">20210045
									· 컴퓨터공학과</div>
							</div>
							<button type="button" class="btn btn-primary">추가</button>
						</div>
					</div>
				</div>

				<div class="modal-footer">
					<button type="button" class="btn btn-outline"
						onclick="document.getElementById('addFriendModal').classList.remove('active')">닫기</button>
				</div>
			</form>
		</div>
	</div>

	<div id="friendListModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3 class="modal-title">친구 목록</h3>
			</div>

			<div style="max-height: 400px; overflow-y: auto;">
				<div
					style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">
					<div
						style="display: flex; justify-content: space-between; align-items: center;">
						<div style="display: flex; align-items: center; gap: 12px;">
							<div
								style="width: 40px; height: 40px; border-radius: 50%; background: var(--primary); color: white; display: flex; align-items: center; justify-content: center; font-weight: 600;">김</div>
							<div>
								<div style="font-weight: 600;">김철수</div>
								<div style="color: var(--text-secondary); font-size: 14px;">20210002
									· 컴퓨터공학과</div>
							</div>
						</div>
						<button type="button" class="btn btn-outline">삭제</button>
					</div>
				</div>

				<div
					style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">
					<div
						style="display: flex; justify-content: space-between; align-items: center;">
						<div style="display: flex; align-items: center; gap: 12px;">
							<div
								style="width: 40px; height: 40px; border-radius: 50%; background: var(--primary); color: white; display: flex; align-items: center; justify-content: center; font-weight: 600;">이</div>
							<div>
								<div style="font-weight: 600;">이영희</div>
								<div style="color: var(--text-secondary); font-size: 14px;">20210015
									· 전자공학과</div>
							</div>
						</div>
						<button type="button" class="btn btn-outline">삭제</button>
					</div>
				</div>

				<div
					style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">
					<div
						style="display: flex; justify-content: space-between; align-items: center;">
						<div style="display: flex; align-items: center; gap: 12px;">
							<div
								style="width: 40px; height: 40px; border-radius: 50%; background: var(--primary); color: white; display: flex; align-items: center; justify-content: center; font-weight: 600;">박</div>
							<div>
								<div style="font-weight: 600;">박민수</div>
								<div style="color: var(--text-secondary); font-size: 14px;">20210045
									· 컴퓨터공학과</div>
							</div>
						</div>
						<button type="button" class="btn btn-outline">삭제</button>
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" class="btn btn-outline"
					onclick="document.getElementById('friendListModal').classList.remove('active')">닫기</button>
			</div>
		</div>
	</div>
</body>
</html>
