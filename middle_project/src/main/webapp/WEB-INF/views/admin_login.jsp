<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>관리자 로그인 - CampUS</title>
  <link rel="stylesheet" href="/css/common.css">
  <link rel="stylesheet" href="/css/admin_login_style.css">
  
  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
  <script type="text/javascript" src="/js/hyeyoonJS/admin_login_js.js"></script>

</head>
<body>
  <div class="login-container">
    <div class="login-card">
      <div class="login-header">
        <div class="login-logo">CampUS</div>
        <span class="admin-badge">🔐 관리자 전용</span>
        <div class="login-subtitle">학사지원팀 로그인</div>
      </div>

      <form action="admin_dashboard" method="post">
        <div class="form-group">
          <label class="form-label" for="adminId">관리자 아이디</label>
          <input 
            type="text" 
            id="adminId" 
            name="admin_id"
            class="form-input" 
            placeholder="관리자 아이디를 입력하세요"
            required
          >
        </div>

        <div class="form-group">
          <label class="form-label" for="password">비밀번호</label>
          <input 
            type="password" 
            id="password" 
            name="admin_password"
            class="form-input" 
            placeholder="비밀번호를 입력하세요"
            required
          >
        </div>

        <button type="submit" class="btn btn-primary btn-login">로그인</button>
      </form>

      <div class="back-link">
        <a href="login.jsp">← 일반 로그인으로 돌아가기</a>
      </div>
    </div>
  </div>
</body>
</html>
