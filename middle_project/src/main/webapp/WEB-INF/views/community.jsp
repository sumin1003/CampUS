<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>커뮤니티 - CampUS</title>
  <link rel="stylesheet" href="/css/common.css">
  <link rel="stylesheet" href="/css/community_style.css">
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
      <div class="community-header">
        <div class="page-header">
          <h1 class="page-title">커뮤니티</h1>
          <p class="page-description">학생들과 소통하는 공간</p>
        </div>
        <button class="btn btn-primary" onclick="document.getElementById('writePostModal').classList.add('active')">✏️ 글쓰기</button>
      </div>

      <div class="search-box">
        <div class="search-input-wrapper">
          <span class="search-icon">🔍</span>
          <input 
            type="text" 
            class="form-input search-input" 
            placeholder="게시글 검색"
          >
        </div>
      </div>

      <div class="tabs">
        <ul class="tab-list">
          <li><button class="tab-button active">전체</button></li>
          <li><button class="tab-button">스터디</button></li>
          <li><button class="tab-button">질문</button></li>
          <li><button class="tab-button">동아리</button></li>
          <li><button class="tab-button">맛집</button></li>
          <li><button class="tab-button">🛒마타</button></li>
          <li><button class="tab-button">🎋대타</button></li>
        </ul>
      </div>

      <div class="post-card" onclick="window.location.href='post-detail.jsp'">
        <div class="post-header">
          <span class="badge badge-primary">스터디</span>
        </div>
        <div class="post-title">중간고사 스터디 모집합니다</div>
        <div class="post-content">데이터베이스 과목 같이 공부하실 분 구합니다. 주 2회 정도 만나서 공부하려고 합니다.</div>
        <div class="post-footer">
          <div class="post-author">
            <span>길동이</span>
            <span>2024.01.15</span>
          </div>
          <div class="post-stats">
            <span>👍 24</span>
            <span>💬 8</span>
            <span>👁 156</span>
          </div>
        </div>
      </div>

      <div class="post-card" onclick="window.location.href='post-detail.jsp'">
        <div class="post-header">
          <span class="badge badge-warning">맛집</span>
        </div>
        <div class="post-title">공학관 카페 추천해주세요</div>
        <div class="post-content">공학관 근처에 괜찮은 카페 있나요? 조용하고 공부하기 좋은 곳으로요!</div>
        <div class="post-footer">
          <div class="post-author">
            <span>철수</span>
            <span>2024.01.15</span>
          </div>
          <div class="post-stats">
            <span>👍 15</span>
            <span>💬 12</span>
            <span>👁 203</span>
          </div>
        </div>
      </div>

      <div class="post-card" onclick="window.location.href='post-detail.jsp'">
        <div class="post-header">
          <span class="badge badge-success">질문</span>
        </div>
        <div class="post-title">알고리즘 과제 질문있어요</div>
        <div class="post-content">다익스트라 알고리즘 구현 중인데 도움 부탁드립니다. 시간복잡도 개선 방법 아시는 분?</div>
        <div class="post-footer">
          <div class="post-author">
            <span>영희</span>
            <span>2024.01.14</span>
          </div>
          <div class="post-stats">
            <span>👍 8</span>
            <span>💬 5</span>
            <span>👁 89</span>
          </div>
        </div>
      </div>

      <div class="post-card" onclick="window.location.href='post-detail.jsp'">
        <div class="post-header">
          <span class="badge badge-danger">동아리</span>
        </div>
        <div class="post-title">동아리 신입생 모집</div>
        <div class="post-content">코딩 동아리에서 신입생을 모집합니다! 프로그래밍에 관심있는 분들 환영합니다.</div>
        <div class="post-footer">
          <div class="post-author">
            <span>민수</span>
            <span>2024.01.14</span>
          </div>
          <div class="post-stats">
            <span>👍 32</span>
            <span>💬 18</span>
            <span>👁 421</span>
          </div>
        </div>
      </div>
    </div>
  </main>

  <div id="writePostModal" class="modal">
    <div class="modal-content" style="max-width: 700px;">
      <div class="modal-header">
        <h3 class="modal-title">게시글 작성</h3>
      </div>
      <form>
        <div class="form-group">
          <label class="form-label" for="nickname">닉네임</label>
          <input type="text" id="nickname" class="form-input" placeholder="게시글에 표시될 닉네임" value="길동이">
        </div>

        <div class="form-group">
          <label class="form-label" for="category">카테고리</label>
          <select id="category" class="form-select">
            <option value="">카테고리 선택</option>
            <option value="study">스터디</option>
            <option value="question">질문</option>
            <option value="club">동아리</option>
            <option value="food">맛집</option>
            <option value="food">🛒마타</option>
            <option value="food">🎋대타</option>
          </select>
        </div>

        <div class="form-group">
          <label class="form-label" for="title">제목</label>
          <input type="text" id="title" class="form-input" placeholder="제목을 입력하세요">
        </div>

        <div class="form-group">
          <label class="form-label" for="content">내용</label>
          <textarea id="content" class="form-textarea" style="min-height: 200px;" placeholder="내용을 입력하세요"></textarea>
        </div>

        <div class="form-group">
          <label class="form-label" for="images">이미지 첨부</label>
          <input type="file" id="images" class="form-input" accept="image/*" multiple>
          <p style="color: var(--text-secondary); font-size: 12px; margin-top: 8px;">최대 5개까지 첨부 가능합니다.</p>
        </div>

        <div class="modal-footer">
          <button type="button" class="btn btn-outline" onclick="document.getElementById('writePostModal').classList.remove('active')">취소</button>
          <button type="submit" class="btn btn-primary">작성하기</button>
        </div>
      </form>
    </div>
  </div>
</body>
</html>
