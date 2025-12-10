<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>강의 상세보기 - CampUS</title>
  <link rel="stylesheet" href="/css/common.css">
  <link rel="stylesheet" href="/css/styles.css">
  <link rel="stylesheet" href="/css/course_detail_style.css">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
</head>
<body>
  <header class="header">
    <div class="header-content">
      <a href="dashboard.jsp" class="logo">CampUS</a>
      <nav>
        <ul class="nav-menu">
          <li><a href="dashboard.jsp">대시보드</a></li>
          <li><a href="timetable.jsp">시간표</a></li>
          <li><a href="courses.jsp" class="active">강의조회</a></li>
          <li><a href="community.jsp">커뮤니티</a></li>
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
        <a href="mypage.jsp" class="btn btn-outline">마이페이지</a><!-- 빈칸발견 -->
        <a href="login.jsp" class="btn btn-outline">로그아웃</a><!-- 빈칸발견 -->
      </div>
    </div>
  </header>

  <main class="main-content">
    <div class="container">
      <div class="course-detail-container">
        <button class="btn btn-outline" onclick="window.history.back()" style="margin-bottom: 20px;">← 뒤로가기</button><!-- 빈칸발견 -->

        <div class="course-detail-header">
          <div class="course-detail-title">데이터베이스시스템</div>
          <div class="course-detail-code">CS401</div>
        </div>

        <div class="course-info-grid">
          <div class="course-info-card">
            <div class="course-info-label">교수</div>
            <div class="course-info-value">김교수</div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">학점</div>
            <div class="course-info-value">3학점</div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">강의 종류</div>
            <div class="course-info-value">
              <span class="badge badge-primary">전공필수</span><!-- 빈칸발견 -->
            </div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">개설 학기</div>
            <div class="course-info-value">2024-1학기</div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">강의 시간</div>
            <div class="course-info-value">월/수 09:00-10:30</div>
          </div>

          <div class="course-info-card">
            <div class="course-info-label">강의실</div>
            <div class="course-info-value">공학관 301 (E301)</div>
          </div>
        </div>

        <div class="rating-section">
          <div class="rating-header">
            <h3 style="font-weight: 600; font-size: 20px;">강의평</h3>
            <button class="btn btn-primary" onclick="showTab('modal')">강의평 작성</button><!-- 빈칸발견 -->
          </div>

          <div class="rating-score">
            <div class="rating-number">4.5</div>
            <div>
              <div class="rating-stars">★★★★★</div>
              <div style="color: var(--text-secondary); font-size: 14px;">총 24개의 평가</div>
            </div>
          </div>

          <div style="margin-top: 32px;">
            <div class="review-item">
              <div class="review-header">
                <div class="review-author">익명</div>
                <div class="review-date">2024.01.10</div>
              </div>
              <div class="review-stars">★★★★★</div>
              <div class="review-content">
                교수님이 설명을 정말 잘해주세요. 과제는 좀 많지만 배우는 게 많습니다. 추천합니다!
              </div>
            </div>

            <div class="review-item">
              <div class="review-header">
                <div class="review-author">익명</div>
                <div class="review-date">2024.01.08</div>
              </div>
              <div class="review-stars">★★★★☆</div>
              <div class="review-content">
                내용이 어렵긴 하지만 교수님이 친절하게 가르쳐주십니다. 출석 체크 엄격해요.
              </div>
            </div>

            <div class="review-item">
              <div class="review-header">
                <div class="review-author">익명</div>
                <div class="review-date">2024.01.05</div>
              </div>
              <div class="review-stars">★★★★★</div>
              <div class="review-content">
                데이터베이스 기초부터 심화까지 체계적으로 배울 수 있어요. 시험은 공부 열심히 하면 잘 볼 수 있습니다.
              </div>
            </div>

            <div class="review-item">
              <div class="review-header">
                <div class="review-author">익명</div>
                <div class="review-date">2024.01.03</div>
              </div>
              <div class="review-stars">★★★★☆</div>
              <div class="review-content">
                프로젝트가 있는데 팀플이라 조원 잘 만나는 게 중요해요. 전반적으로 만족스러운 강의입니다.
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </main>
  
  <!-- 강의평 작성 모달 -->
  <div class="modal" id="reviewModal">
    <div class="modal-content">
      <div class="modal-header">
        <h2>강의평 작성</h2>
        <button class="modal-close">&times;</button>
      </div>
      <div class="modal-body">
        <div class="form-group">
          <label>별점</label>
          <div class="star-rating">
            <input type="radio" id="star5" name="rating" value="5">
            <label for="star5" class="star">★</label>
            <input type="radio" id="star4" name="rating" value="4">
            <label for="star4" class="star">★</label>
            <input type="radio" id="star3" name="rating" value="3">
            <label for="star3" class="star">★</label>
            <input type="radio" id="star2" name="rating" value="2">
            <label for="star2" class="star">★</label>
            <input type="radio" id="star1" name="rating" value="1">
            <label for="star1" class="star">★</label>
          </div>
        </div>
        <div class="form-group">
          <label>상세평가</label>
          <textarea class="form-textarea" rows="6" placeholder="강의에 대한 솔직한 평가를 작성해주세요.&#10;&#10;- 강의 내용의 질&#10;- 교수님의 강의 방식&#10;- 과제 및 시험 난이도&#10;- 전반적인 만족도"></textarea>
        </div>
        <div class="form-group">
          <label class="checkbox-label">
            <input type="checkbox">
            <span>익명으로 작성</span>
          </label>
        </div>
      </div>
      <div class="modal-footer">
        <button class="btn btn-outline">취소</button><!-- 빈칸발견 -->
        <button class="btn btn-primary">작성 완료</button><!-- 빈칸발견 -->
      </div>
    </div>
  </div>
  
  
	<script>
	  const modal = document.getElementById('reviewModal');
	  const openBtn = document.querySelector('.btn.btn-primary'); // "강의평 작성" 버튼
	  const closeBtn = document.querySelector('.modal-close');
	  const cancelBtn = document.querySelector('.btn.btn-outline');
	
	  // 모달 열기
	  openBtn.addEventListener('click', () => {
	    modal.classList.add('active');
	  });
	
	  // 모달 닫기 (X 버튼)
	  closeBtn.addEventListener('click', () => {
	    modal.classList.remove('active');
	  });
	
	  // 모달 닫기 (취소 버튼)
	  cancelBtn.addEventListener('click', () => {
	    modal.classList.remove('active');
	  });
	
	  // 모달 외부 클릭 시 닫기
	  window.addEventListener('click', (e) => {
	    if (e.target === modal) {
	      modal.classList.remove('active');
	    }
	  });
	</script>

  
</body>
</html>
