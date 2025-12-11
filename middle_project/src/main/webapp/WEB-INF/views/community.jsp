<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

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
	<jsp:include page="/WEB-INF/views/common/header.jsp" />
  <!-- <header class="header">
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
  </header> -->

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
            name="keyword"
            placeholder="게시글 검색"
          >
        </div>
      </div>

      <div class="tabs">
        <ul class="tab-list">
          <li><button class="tab-button active"data-category="">전체</button></li>
          <li><button class="tab-button" data-category="스터디">스터디</button></li>
          <li><button class="tab-button" data-category="질문">질문</button></li>
          <li><button class="tab-button" data-category="동아리">동아리</button></li>
          <li><button class="tab-button" data-category="맛집">맛집</button></li>
          <li><button class="tab-button" data-category="마타">🛒마타</button></li>
          <li><button class="tab-button" data-category="대타">🎋대타</button></li>
        </ul>
      </div>
      
      <!-- 게시글 목록 영역 -->
     <div id="post-list-area">
      <c:forEach var="post" items="${postList}">
    <div class="post-card" onclick="location.href='/post_detail?post_id=${post.post_id}'">
        <!-- 카테고리 배지 -->
        <div class="post-header">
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

       <!-- 제목 -->
        <div class="post-title">${post.post_title}</div>
        
        <!-- 내용 미리보기 -->
        <div class="post-content">
          <c:choose>
                  <c:when test="${fn:length(post.post_content) > 200}">
                    ${fn:substring(post.post_content, 0, 200)}...
                  </c:when>
                  <c:otherwise>
                    ${post.post_content}
                  </c:otherwise>
                </c:choose>
              </div>
        
        <!-- 작성자 정보 & 통계 -->
        <div class="post-footer">
            <div class="post-author">
                <span>${post.post_nickname}</span>
                <span><fmt:formatDate value="${post.post_date}" pattern="yyyy-MM-dd HH:mm:ss"/></span>
            </div>
            <div class="post-stats">
                 <span>👍 ${post.post_like != null ? post.post_like : 0}</span>
                 <span>💬 ${post.comment_count != null ? post.comment_count : 0}</span>
                 <span>👁 ${post.post_view != null ? post.post_view : 0}</span>
            </div>
        </div>
    </div>
</c:forEach>
</div>
		<!--   <div class="post-card" onclick="window.location.href='post-detail.jsp'">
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
	

    
        </div> -->
  
  </main>
	<!-- 글쓰기 모달 -->
  <div id="writePostModal" class="modal">
    <div class="modal-content" style="max-width: 700px;">
      <div class="modal-header">
        <h3 class="modal-title">게시글 작성</h3>
      </div>
      <form action="/community_write" method="post" enctype="multipart/form-data">
      <!-- 세션에서 member_number 가져오기 - hidden으로 전송 -->
      <input type="hidden" name="member_number" value="${sessionScope.loginMember.member_number}">
      
        <div class="form-group">
          <label class="form-label" for="nickname">닉네임</label>
          <!-- 세션에 저장된 이름을 기본값으로 -->
          <input type="text" id="nickname" name="post_nickname" class="form-input" placeholder="게시글에 표시될 닉네임" value="길동이">
        </div>

        <div class="form-group">
          <label class="form-label" for="category">카테고리</label>
          <select id="category" name="post_category" class="form-select">
            <option value="">카테고리 선택</option>
            <option value="스터디">스터디</option>
            <option value="질문">질문</option>
            <option value="동아리">동아리</option>
            <option value="맛집">맛집</option>
            <option value="마타">🛒마타</option>
            <option value="대타">🎋대타</option>
          </select>
        </div>

        <div class="form-group">
          <label class="form-label" for="title">제목</label>
          <input type="text" id="title" name="post_title" class="form-input" placeholder="제목을 입력하세요">
        </div>

        <div class="form-group">
          <label class="form-label" for="content">내용</label>
          <textarea id="content" name="post_content" class="form-textarea" style="min-height: 200px;" placeholder="내용을 입력하세요"></textarea>
        </div>

        <div class="form-group">
          <label class="form-label" for="images">이미지 첨부</label>
          <input type="file" id="file" name="post_file" class="form-input" accept="image/*" multiple>
          <p style="color: var(--text-secondary); font-size: 12px; margin-top: 8px;">최대 5개까지 첨부 가능합니다.</p>
        </div>

        <div class="modal-footer">
          <button type="button" class="btn btn-outline" onclick="document.getElementById('writePostModal').classList.remove('active')">취소</button>
          <button type="submit" class="btn btn-primary">작성하기</button>
        </div>
      </form>
    </div>
  </div>
  <script>
console.log("===> community.jsp 로딩 완료");
console.log("===> 검색 입력창:", document.querySelector(".search-input"));
console.log("===> 탭 버튼들:", document.querySelectorAll(".tab-button"));
console.log("===> 게시글 영역:", document.querySelector("#post-list-area"));
</script>
  
  <script src="/js/minjungJS/minjung_community.js"></script>
</body>
</html>
