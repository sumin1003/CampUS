<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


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
  <header class="header">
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
      <div class="user-menu">
        <div class="user-info">
          <div class="user-name">홍길동</div>
          <div class="user-role">20210001 · 컴퓨터공학과</div>
        </div>
        <a href="mypage.jsp" class="btn btn-outline">마이페이지</a>
        <a href="login.jsp" class="btn btn-outline">로그아웃</a>
      </div>
    </div>
  </header>

  <main class="main-content">
    <div class="container">
      <div class="post-detail-container">
        <button class="btn btn-outline" onclick="window.location.href='community.jsp'" style="margin-bottom: 20px;">← 목록으로</button>

        <div class="post-detail-card">
          <div class="post-detail-header">
            <div style="margin-bottom: 12px;">
              <span class="badge badge-primary">${post.post_category}</span>
            </div>
            <h1 class="post-detail-title">${post.post_title}</h1>
            <div class="post-detail-meta">
              <div class="post-detail-author">
                <span>${post.post_nickname}</span>
                <span>${post.post_date}</span>
              </div>
              <div class="post-detail-stats">
                <span>👍  ${post.post_like}</span>
                <span>💬 0</span>  <!-- 댓글 기능은 나중에 -->
                <span>👁 ${post.post_view}</span>
              </div>
            </div>
          </div>

          <div class="post-detail-content">
          ${post.post_content}
          
           <!--  <p>데이터베이스 과목 같이 공부하실 분 구합니다.</p>
            <p>주 2회 정도 만나서 공부하려고 합니다.</p>
            <p>중간고사 대비해서 함께 준비하면 좋을 것 같아요!</p>
            <p>관심있으신 분들은 댓글 남겨주세요 😊</p> -->
        

         <!--  <div class="post-detail-images">
            <div class="post-detail-image"></div>
            <div class="post-detail-image"></div>
          </div> -->
          
      <c:forEach var="file" items="${post.fileList}">
   		 <img src="/minjung_files/community/${file.post_file_md5}"
         style="max-width: 100%; border-radius: 8px; margin-bottom: 12px;" />
		</c:forEach>


          <div class="post-detail-actions">
            <button class="btn btn-primary">👍 좋아요 24</button>
            <button class="btn btn-outline">공유하기</button>
            <button class="btn btn-outline">신고하기</button>
          </div>
        </div>

        <div class="comment-section">
          <h3 style="font-weight: 600; margin-bottom: 20px;">댓글 8개</h3>
          
          <div class="comment-input-area">
            <textarea class="form-textarea" placeholder="댓글을 입력하세요" style="margin-bottom: 12px;"></textarea>
            <button class="btn btn-primary">댓글 작성</button>
          </div>

          <div class="comment-item">
            <div class="comment-header">
              <span class="comment-author">철수</span>
              <span class="comment-date">2024.01.15 15:00</span>
            </div>
            <div class="comment-content">저도 참여하고 싶습니다!</div>
          </div>

          <div class="comment-item">
            <div class="comment-header">
              <span class="comment-author">영희</span>
              <span class="comment-date">2024.01.15 15:30</span>
            </div>
            <div class="comment-content">언제 만나실 계획이신가요?</div>
          </div>

          <div class="comment-item">
            <div class="comment-header">
              <span class="comment-author">민수</span>
              <span class="comment-date">2024.01.15 16:00</span>
            </div>
            <div class="comment-content">저도 같이 하고 싶어요! 연락 부탁드립니다.</div>
          </div>
        </div>
      </div>
    </div>
  </main>
</body>
</html>
