<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>교수 대시보드 - CampUS</title>
  <link rel="stylesheet" href="/css/common.css">
  <link rel="stylesheet" href="/css/professor_dashboard_style.css">
  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
</head>
<body>
  <header class="header">
    <div class="header-content">
      <a href="professor-dashboard.jsp" class="logo">CampUS</a>
      <nav>
        <ul class="nav-menu">
          <li></li>
        </ul>
      </nav>
      <div class="user-menu">
        <div class="user-info">
          <div class="user-name">김교수</div>
          <div class="user-role">컴퓨터공학과</div>
        </div>
        <a href="login.jsp" class="btn btn-outline">로그아웃</a><!-- 빈칸발견 -->
      </div>
    </div>
  </header>

  <main class="main-content">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">교수 대시보드</h1>
        <p class="page-description">담당 강의 및 지도학생 관리</p>
      </div>

      <div class="grid grid-3"><!-- 빈칸발견 -->
        <div class="card">
          <div class="stat-card">
            <div class="stat-icon primary">📚</div><!-- 빈칸발견 -->
            <div>
              <div class="stat-value">3</div>
              <div class="stat-label">담당 강의</div>
            </div>
          </div>
        </div>

        <div class="card">
          <div class="stat-card">
            <div class="stat-icon warning">👥</div><!-- 빈칸발견 -->
            <div>
              <div class="stat-value">125</div>
              <div class="stat-label">수강 학생</div>
            </div>
          </div>
        </div>

        <div class="card">
          <div class="stat-card">
            <div class="stat-icon success">🎓</div><!-- 빈칸발견 -->
            <div>
              <div class="stat-value">15</div>
              <div class="stat-label">지도학생</div>
            </div>
          </div>
        </div>
      </div>

      <div class="tabs">
        <ul class="tab-list">
          <li><button class="tab-button active" onclick="showTab('courses')">담당 강의</button></li><!-- 빈칸발견 -->
          <li><button class="tab-button" onclick="showTab('attendance')">출석 관리</button></li>
          <li><button class="tab-button" onclick="showTab('grades')">성적 관리</button></li>
          <li><button class="tab-button" onclick="showTab('advisee')">지도학생 관리</button></li>
        </ul>
      </div>

      <!-- 담당 강의 탭 -->
      <div id="courses-tab" class="tab-content active">
        <div class="grid grid-3">
          <div class="card">
            <div class="card-header">
              <h3 class="card-title">데이터베이스</h3>
              <span class="badge badge-primary">전공필수</span>
            </div>
            <div style="margin-bottom: 16px;">
              <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                <span style="color: var(--text-secondary);">수강 인원</span>
                <span style="font-weight: 600;">45명</span>
              </div>
              <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                <span style="color: var(--text-secondary);">시간</span>
                <span style="font-weight: 600;">월/수 09:00</span>
              </div>
            </div>
            <button class="btn btn-primary" style="width: 100%;" onclick="openAttendanceCheckModal('데이터베이스')">출석체크하기</button>
          </div>

          <div class="card">
            <div class="card-header">
              <h3 class="card-title">알고리즘</h3>
              <span class="badge badge-primary">전공필수</span>
            </div>
            <div style="margin-bottom: 16px;">
              <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                <span style="color: var(--text-secondary);">수강 인원</span>
                <span style="font-weight: 600;">38명</span>
              </div>
              <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                <span style="color: var(--text-secondary);">시간</span>
                <span style="font-weight: 600;">화/목 11:00</span>
              </div>
            </div>
            <button class="btn btn-primary" style="width: 100%;" onclick="openAttendanceCheckModal('알고리즘')">출석체크하기</button>
          </div>

          <div class="card">
            <div class="card-header">
              <h3 class="card-title">소프트웨어공학</h3>
              <span class="badge badge-warning">전공선택</span>
            </div>
            <div style="margin-bottom: 16px;">
              <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                <span style="color: var(--text-secondary);">수강 인원</span>
                <span style="font-weight: 600;">42명</span>
              </div>
              <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                <span style="color: var(--text-secondary);">시간</span>
                <span style="font-weight: 600;">수/금 14:00</span>
              </div>
            </div>
            <button class="btn btn-primary" style="width: 100%;" onclick="openAttendanceCheckModal('소프트웨어공학')">출석체크하기</button>
          </div>
        </div>
      </div>

      <!-- 출석 관리 탭 (증빙서류 처리) -->
      <div id="attendance-tab" class="tab-content">
        <div class="card">
          <div class="card-header">
            <h3 class="card-title">출석 증빙서류 처리</h3>
            <p class="card-description">학생들이 제출한 증빙서류를 확인하고 처리하세요</p>
          </div>

          <div class="attendance-request-item">
            <div class="request-header">
              <div class="request-info">
                <h4>홍길동 - 데이터베이스</h4>
                <div class="request-meta">
                  <span>20210001 · 컴퓨터공학과</span>
                  <span style="margin-left: 12px;">2024.01.10 (수) 지각</span>
                </div>
              </div>
            </div>
            <div class="request-reason">
              <strong>사유:</strong> 병원 진료로 인한 지각입니다. 진료확인서를 첨부합니다.
            </div>
            <div class="document-preview">
              📄 진료확인서.pdf
            </div>
            <div class="request-actions" style="margin-top: 16px;">
              <button class="btn btn-primary">출석 처리</button>
              <button class="btn btn-outline">반려</button>
            </div>
          </div>

          <div class="attendance-request-item">
            <div class="request-header">
              <div class="request-info">
                <h4>김철수 - 알고리즘</h4>
                <div class="request-meta">
                  <span>20210002 · 컴퓨터공학과</span>
                  <span style="margin-left: 12px;">2024.01.08 (월) 지각</span>
                </div>
              </div>
            </div>
            <div class="request-reason">
              <strong>사유:</strong> 교통사고로 인한 지각입니다. 사고확인서를 첨부합니다.
            </div>
            <div class="document-preview">
              📄 사고확인서.pdf
            </div>
            <div class="request-actions" style="margin-top: 16px;">
              <button class="btn btn-primary">출석 처리</button>
              <button class="btn btn-outline">반려</button>
            </div>
          </div>

          <div class="attendance-request-item">
            <div class="request-header">
              <div class="request-info">
                <h4>이영희 - 알고리즘</h4>
                <div class="request-meta">
                  <span>20210015 · 전자공학과</span>
                  <span style="margin-left: 12px;">2024.01.05 (금) 결석</span>
                </div>
              </div>
            </div>
            <div class="request-reason">
              <strong>사유:</strong> 독감으로 인한 결석입니다. 진단서를 첨부합니다.
            </div>
            <div class="document-preview">
              📄 진단서.pdf
            </div>
            <div class="request-actions" style="margin-top: 16px;">
              <button class="btn btn-primary">출석 처리</button>
              <button class="btn btn-outline">반려</button>
            </div>
          </div>
        </div>
      </div>

      <!-- 성적 관리 탭 -->
      <div id="grades-tab" class="tab-content">
        <div class="card">
          <div class="card-header">
            <h3 class="card-title">성적 입력</h3>
            <p class="card-description">과목별 학생 성적을 입력하고 저장하세요</p>
          </div>
          <form>
            <div class="form-group">
              <label class="form-label" for="selectCourseForGrades">과목 선택</label>
              <select id="selectCourseForGrades" class="form-select">
                <option value="">과목을 선택하세요</option>
                <option value="database">데이터베이스</option>
                <option value="algorithm">알고리즘</option>
                <option value="software">소프트웨어공학</option>
              </select>
            </div>

            <div style="margin-top: 20px;">
              <table class="table">
                <thead>
                  <tr>
                    <th>학번</th>
                    <th>이름</th>
                    <th>중간시험</th>
                    <th>기말시험</th>
                    <th>과제</th>
                    <th>총점</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td>20210001</td>
                    <td>홍길동</td>
                    <td><input type="number" class="form-input" style="width: 80px;" value="85"></td>
                    <td><input type="number" class="form-input" style="width: 80px;" value="90"></td>
                    <td><input type="number" class="form-input" style="width: 80px;" value="92"></td>
                    <td><span style="font-weight: 600;">267</span></td>
                  </tr>
                  <tr>
                    <td>20210002</td>
                    <td>김철수</td>
                    <td><input type="number" class="form-input" style="width: 80px;" value="78"></td>
                    <td><input type="number" class="form-input" style="width: 80px;" value="85"></td>
                    <td><input type="number" class="form-input" style="width: 80px;" value="80"></td>
                    <td><span style="font-weight: 600;">243</span></td>
                  </tr>
                  <tr>
                    <td>20210015</td>
                    <td>이영희</td>
                    <td><input type="number" class="form-input" style="width: 80px;" value="92"></td>
                    <td><input type="number" class="form-input" style="width: 80px;" value="88"></td>
                    <td><input type="number" class="form-input" style="width: 80px;" value="95"></td>
                    <td><span style="font-weight: 600;">275</span></td>
                  </tr>
                </tbody>
              </table>
              <button type="submit" class="btn btn-primary" style="margin-top: 20px;">저장하기</button>
            </div>
          </form>
        </div>
      </div>

      <!-- 지도학생 관리 탭 -->
      <div id="advisee-tab" class="tab-content">
        <div class="card">
          <div class="card-header">
            <h3 class="card-title">지도학생 목록</h3>
            <p class="card-description">컴퓨터공학과 지도학생 15명</p>
          </div>
          
          <div class="student-item">
            <div class="student-info">
              <h4>홍길동</h4>
              <div class="student-meta">20210001 · 3학년 · 재학</div>
            </div>
            <div style="display: flex; gap: 8px;">
              <button class="btn btn-outline">상세보기</button>
              <button class="btn btn-primary">휴학 승인 요청</button>
            </div>
          </div>

          <div class="student-item">
            <div class="student-info">
              <h4>김철수</h4>
              <div class="student-meta">20210002 · 3학년 · 휴학 신청 중</div>
            </div>
            <div style="display: flex; gap: 8px;">
              <button class="btn btn-primary">휴학 승인</button>
              <button class="btn btn-outline">반려</button>
            </div>
          </div>

          <div class="student-item">
            <div class="student-info">
              <h4>이영희</h4>
              <div class="student-meta">20210015 · 3학년 · 재학</div>
            </div>
            <div style="display: flex; gap: 8px;">
              <button class="btn btn-outline">상세보기</button>
              <button class="btn btn-primary">휴학 승인 요청</button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </main>

  <!-- 출석체크 모달 -->
  <div id="attendanceCheckModal" class="modal">
    <div class="modal-content" style="max-width: 600px;">
      <div class="modal-header">
        <h3 class="modal-title">데이터베이스 - 출석 체크</h3>
      </div>
      
      <form>
        <div class="form-group">
          <label class="form-label" for="attendanceDate">날짜 선택</label>
          <select id="attendanceDate" class="form-select">
            <option value="">날짜를 선택하세요</option>
            <option value="2024-05-03">2024.05.03 (금)</option>
            <option value="2024-05-06">2024.05.06 (월)</option>
            <option value="2024-05-08">2024.05.08 (수)</option>
          </select>
        </div>

        <div style="margin: 20px 0;">
          <table class="table">
            <thead>
              <tr>
                <th>학번</th>
                <th>이름</th>
                <th>지각</th>
                <th>결석</th>
              </tr>
            </thead>
            <tbody>
              <tr>
                <td>20210001</td>
                <td>홍길동</td>
                <td><input type="checkbox"></td>
                <td><input type="checkbox"></td>
              </tr>
              <tr>
                <td>20210002</td>
                <td>김철수</td>
                <td><input type="checkbox"></td>
                <td><input type="checkbox"></td>
              </tr>
              <tr>
                <td>20210015</td>
                <td>이영희</td>
                <td><input type="checkbox"></td>
                <td><input type="checkbox"></td>
              </tr>
            </tbody>
          </table>
        </div>

        <div class="modal-footer">
          <button type="button" class="btn btn-outline" onclick="document.getElementById('attendanceCheckModal').classList.remove('active')">취소</button>
          <button type="submit" class="btn btn-primary">제출하기</button>
        </div>
      </form>
    </div>
  </div>

  <script>
    function showTab(tabName) {
      document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
      });
      document.querySelectorAll('.tab-button').forEach(btn => {
        btn.classList.remove('active');
      });

      document.getElementById(tabName + '-tab').classList.add('active');
      event.target.classList.add('active');
    }

    function openAttendanceCheckModal(courseName) {
      document.querySelector('#attendanceCheckModal .modal-title').textContent = courseName + ' - 출석 체크';
      document.getElementById('attendanceCheckModal').classList.add('active');
    }
  </script>
</body>
</html>
