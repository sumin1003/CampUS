<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>출석관리 - CampUS</title>
  <link rel="stylesheet" href="/css/common.css">
  <link rel="stylesheet" href="/css/attendance_style.css">
  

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
          <li><a href="ㅍ" class="active">출석관리</a></li>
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
      <div class="attendance-header">
        <div class="page-header">
          <h1 class="page-title">출석관리</h1>
          <p class="page-description">출석 현황 및 증빙서류 제출</p>
        </div>
      </div>

      <div class="grid grid-3">
        <div class="card">
          <div class="stat-card">
            <div class="stat-icon success">✓</div>
            <div>
              <div class="stat-value">92%</div>
              <div class="stat-label">전체 출석률</div>
            </div>
          </div>
        </div>

        <div class="card">
          <div class="stat-card">
            <div class="stat-icon warning">⏰</div>
            <div>
              <div class="stat-value">2회</div>
              <div class="stat-label">지각</div>
            </div>
          </div>
        </div>

        <div class="card">
          <div class="stat-card">
            <div class="stat-icon danger">✗</div>
            <div>
              <div class="stat-value">1회</div>
              <div class="stat-label">결석</div>
            </div>
          </div>
        </div>
      </div>

      <div class="card">
        <div class="card-header">
          <h3 class="card-title">과목별 출석 현황</h3>
        </div>

        <div class="course-attendance">
          <div class="attendance-summary">
            <div class="course-name">데이터베이스</div>
            <span class="badge badge-success">93%</span>
          </div>
          <div class="progress">
            <div class="progress-bar" style="width: 93%;"></div>
          </div>
          <div class="attendance-grid">
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">총 수업</div>
              <div class="attendance-stat-value">15회</div>
            </div>
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">출석</div>
              <div class="attendance-stat-value" style="color: var(--success);">14회</div>
            </div>
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">지각</div>
              <div class="attendance-stat-value" style="color: var(--warning);">1회</div>
            </div>
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">결석</div>
              <div class="attendance-stat-value" style="color: var(--danger);">0회</div>
            </div>
          </div>

          <div class="attendance-detail-section">
            <h4 style="font-weight: 600; margin-bottom: 16px;">지각/결석 내역</h4>
            
            <div class="attendance-date-item">
              <div class="attendance-date-info">
                <div class="attendance-date">2024.01.10 (수)</div>
                <div class="attendance-status late">⏰ 지각</div>
              </div>
              <button class="btn btn-tertiary" onclick="openAttendanceModal('데이터베이스', '2024.01.10')">증빙서류 제출</button>
            </div>
          </div>
        </div>

        <div class="course-attendance">
          <div class="attendance-summary">
            <div class="course-name">알고리즘</div>
            <span class="badge badge-warning">87%</span>
          </div>
          <div class="progress">
            <div class="progress-bar" style="width: 87%;"></div>
          </div>
          <div class="attendance-grid">
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">총 수업</div>
              <div class="attendance-stat-value">15회</div>
            </div>
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">출석</div>
              <div class="attendance-stat-value" style="color: var(--success);">13회</div>
            </div>
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">지각</div>
              <div class="attendance-stat-value" style="color: var(--warning);">1회</div>
            </div>
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">결석</div>
              <div class="attendance-stat-value" style="color: var(--danger);">1회</div>
            </div>
          </div>

          <div class="attendance-detail-section">
            <h4 style="font-weight: 600; margin-bottom: 16px;">지각/결석 내역</h4>
            
            <div class="attendance-date-item">
              <div class="attendance-date-info">
                <div class="attendance-date">2024.01.08 (월)</div>
                <div class="attendance-status late">⏰ 지각</div>
              </div>
              <button class="btn btn-tertiary" onclick="openAttendanceModal('알고리즘', '2024.01.08')">증빙서류 제출</button>
            </div>

            <div class="attendance-date-item">
              <div class="attendance-date-info">
                <div class="attendance-date">2024.01.05 (금)</div>
                <div class="attendance-status absent">✗ 결석</div>
              </div>
              <button class="btn btn-tertiary" onclick="openAttendanceModal('알고리즘', '2024.01.05')">증빙서류 제출</button>
            </div>
          </div>
        </div>

        <div class="course-attendance">
          <div class="attendance-summary">
            <div class="course-name">웹프로그래밍</div>
            <span class="badge badge-success">100%</span>
          </div>
          <div class="progress">
            <div class="progress-bar" style="width: 100%;"></div>
          </div>
          <div class="attendance-grid">
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">총 수업</div>
              <div class="attendance-stat-value">15회</div>
            </div>
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">출석</div>
              <div class="attendance-stat-value" style="color: var(--success);">15회</div>
            </div>
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">지각</div>
              <div class="attendance-stat-value" style="color: var(--warning);">0회</div>
            </div>
            <div class="attendance-stat-box">
              <div class="attendance-stat-label">결석</div>
              <div class="attendance-stat-value" style="color: var(--danger);">0회</div>
            </div>
          </div>

          <div class="attendance-detail-section">
            <p style="color: var(--text-secondary); text-align: center;">지각/결석 내역이 없습니다.</p>
          </div>
        </div>
      </div>
    </div>
  </main>

  <div id="attendanceModal" class="modal">
    <div class="modal-content">
      <div class="modal-header">
        <h3 class="modal-title">증빙서류 제출</h3>
        <p style="color: var(--text-secondary); font-size: 14px; margin-top: 8px;">결석 또는 지각에 대한 증빙서류를 제출하세요.</p>
      </div>
      <form>
        <div class="form-group">
          <label class="form-label" for="course">과목</label>
          <input type="text" id="course" class="form-input" readonly>
        </div>

        <div class="form-group">
          <label class="form-label" for="date">날짜</label>
          <input type="text" id="date" class="form-input" readonly>
        </div>

        <div class="form-group">
          <label class="form-label" for="reason">사유</label>
          <textarea id="reason" class="form-textarea" placeholder="결석/지각 사유를 입력하세요"></textarea>
        </div>

        <div class="form-group">
          <label class="form-label" for="file">증빙서류</label>
          <input type="file" id="file" class="form-input" accept=".pdf,.jpg,.jpeg,.png">
          <p style="color: var(--text-secondary); font-size: 12px; margin-top: 8px;">PDF, JPG, PNG 파일만 업로드 가능합니다.</p>
        </div>

        <div class="modal-footer">
          <button type="button" class="btn btn-outline" onclick="document.getElementById('attendanceModal').classList.remove('active')">취소</button>
          <button type="submit" class="btn btn-primary">제출하기</button>
        </div>
      </form>
    </div>
  </div>

  <script>
    function openAttendanceModal(course, date) {
      document.getElementById('course').value = course;
      document.getElementById('date').value = date;
      document.getElementById('attendanceModal').classList.add('active');
    }
  </script>
</body>
</html>
