<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>마이페이지 - CampUS</title>
  <link rel="stylesheet" href="/css/common.css">
  <link rel="stylesheet" href="/css/mypage_styles.css">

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
          <li><button class="tab-button active" onclick="showTab('profile')">회원정보</button></li>
          <li><button class="tab-button" onclick="showTab('password')">비밀번호 변경</button></li>
          <li><button class="tab-button" onclick="showTab('settings')">설정</button></li>
        </ul>
      </div>

      <!-- 회원정보 탭 -->
      <div id="profile-tab" class="tab-content active">
        <div class="card">
          <div class="card-header">
            <h3 class="card-title">회원 정보</h3>
          </div>
          <form>
            <div class="form-group">
              <label class="form-label">이메일</label>
              <input type="email" class="form-input" value="${member_email}" readonly>
            </div>

            <div class="form-group">
              <label class="form-label">학번</label>
              <input type="text" class="form-input" value="${member_number}" placeholder="학번을 입력하세요">
            </div>

            <div class="form-group">
              <label class="form-label">이름</label>
              <input type="text" class="form-input" value="${member_name}" placeholder="이름을 입력하세요">
            </div>

            <div class="form-group">
              <label class="form-label">전화번호</label>
              <input type="text" class="form-input" value="${member_phone}" placeholder="학번을 입력하세요">
            </div>

            <div class="form-group">
              <label class="form-label">학과</label>
              <input type="text" class="form-input" value="${major_id}" placeholder="학번을 입력하세요">
            </div>

            <div class="form-group">
              <label class="form-label">입학년도</label>
              <input type="text" class="form-input" value="${member_ay}" placeholder="입학년도를 입력하세요">
            </div>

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
          <form>
            <div class="form-group">
              <label class="form-label">현재 비밀번호</label>
              <input type="password" class="form-input" placeholder="현재 비밀번호">
            </div>

            <div class="form-group">
              <label class="form-label">새 비밀번호</label>
              <input type="password" class="form-input" placeholder="새 비밀번호 (8자 이상)">
            </div>

            <div class="form-group">
              <label class="form-label">새 비밀번호 확인</label>
              <input type="password" class="form-input" placeholder="새 비밀번호 확인">
            </div>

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
          <div style="display: flex; flex-direction: column; gap: 16px;">
            <label style="display: flex; align-items: center; justify-content: space-between;">
              <span>학사 공지 알림</span>
              <input type="checkbox" checked>
            </label>
            <label style="display: flex; align-items: center; justify-content: space-between;">
              <span>커뮤니티 댓글 알림</span>
              <input type="checkbox" checked>
            </label>
            <label style="display: flex; align-items: center; justify-content: space-between;">
              <span>채팅 메시지 알림</span>
              <input type="checkbox" checked>
            </label>
            <label style="display: flex; align-items: center; justify-content: space-between;">
              <span>출석 알림</span>
              <input type="checkbox" checked>
            </label>
          </div>
        </div>

        <div class="danger-zone">
          <h3>⚠️ 위험 구역</h3>
          <p style="color: var(--text-secondary); margin-bottom: 16px;">
            계정을 삭제하면 모든 데이터가 영구적으로 삭제되며 복구할 수 없습니다.
          </p>
          <button class="btn" style="background: var(--danger); color: white;" onclick="confirm('정말로 탈퇴하시겠습니까?')">
            회원 탈퇴
          </button>
        </div>
      </div>
      
    </div>
  </main>


  <script>
    function showTab(tabName) {
      // 모든 탭 숨기기
      document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
      });
      document.querySelectorAll('.tab-button').forEach(btn => {
        btn.classList.remove('active');
      });

      // 선택된 탭 보이기
      document.getElementById(tabName + '-tab').classList.add('active');
      event.target.classList.add('active');
    }
  </script>
</body>
</html>
