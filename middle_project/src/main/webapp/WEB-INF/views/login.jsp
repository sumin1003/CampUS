<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>로그인 - CampUS</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login_style.css">
</head>
<body>
  <div class="login-container">
    <div class="login-card">
      <div class="login-header">
        <div class="login-logo">CampUS</div>
        <div class="login-subtitle">대학생활 통합 플랫폼</div>
      </div>

      <!-- 에러 메시지 표시 -->
      <c:if test="${param.error != null}">
        <div class="error-message" style="background-color: #fee; border: 1px solid #fcc; padding: 12px; margin-bottom: 15px; border-radius: 4px; color: #c00; text-align: center;">
          ❌ 아이디 또는 비밀번호가 올바르지 않습니다.
        </div>
      </c:if>

      <c:if test="${param.logout != null}">
        <div class="success-message" style="background-color: #efe; border: 1px solid #cfc; padding: 12px; margin-bottom: 15px; border-radius: 4px; color: #090; text-align: center;">
          ✅ 로그아웃되었습니다.
        </div>
      </c:if>

      <!-- SecurityConfig에 http.formLogin 설정된 폼 -->
      <form action="${pageContext.request.contextPath}/perform_login" method="POST">
        
        <!-- ✅ CSRF 토큰 추가 - 이게 핵심! -->
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
        
        <div class="form-group">
          <label class="form-label" for="memberId">아이디</label>
          <input
            type="text"
            id="memberId"
            name="memberId"
            class="form-input"
            placeholder="아이디를 입력하세요"
            required
            autofocus
          >
        </div>

        <div class="form-group">
          <label class="form-label" for="password">비밀번호</label>
          <input
            type="password"
            id="password"
            name="password"
            class="form-input"
            placeholder="비밀번호를 입력하세요"
            required
          >
        </div>

        <button type="submit" class="btn btn-primary btn-login">로그인</button>
      </form>

      <div class="auth-links">
        <a href="${pageContext.request.contextPath}/signup_step1">회원가입</a>
        <span class="divider">|</span>
        <a href="#">비밀번호 찾기</a>
      </div>

      <div class="divider">
        <span>또는</span>
      </div>

      <!-- 카카오 로그인 버튼 -->
      <button class="kakao-login-btn" onclick="window.location.href='${pageContext.request.contextPath}/oauth2/authorization/kakao'">
        <svg class="kakao-icon" viewBox="0 0 24 24">
          <path fill="currentColor" d="M12 3C6.5 3 2 6.6 2 11c0 2.8 1.9 5.3 4.7 6.7-.2.8-.7 2.8-.8 3.2-.1.5.2.5.4.4.3-.1 3.7-2.5 4.3-2.9.5.1 1 .1 1.4.1 5.5 0 10-3.6 10-8S17.5 3 12 3z"/>
        </svg>
        카카오톡으로 로그인
      </button>

    </div>
  </div>

  <script>
    // ✅ 페이지 로드 시 CSRF 토큰 확인 (디버깅용)
    document.addEventListener('DOMContentLoaded', function() {
      const csrfToken = document.querySelector('input[name="_csrf"]');
      if (csrfToken) {
        console.log('✅ CSRF 토큰 존재:', csrfToken.value.substring(0, 20) + '...');
      } else {
        console.error('❌ CSRF 토큰이 없습니다!');
      }
    });
  </script>
</body>
</html>