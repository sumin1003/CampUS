<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>비밀번호 찾기 - CampUS</title>
    <link rel="stylesheet" href="/css/styles.css">
    <link rel="stylesheet" href="/css/login_style.css">
    <link rel="stylesheet" href="/css/find_password_style.css">
</head>
<body>
    <div class="find-password-container">
        <div class="find-password-card">
            <!-- 헤더 -->
            <div class="login-header">
                <div class="login-logo">CampUS</div>
                <div class="login-subtitle">비밀번호 찾기</div>
            </div>


            <!-- 메시지 표시 영역 -->
            <c:if test="${msg != null}">
                <div class="alert ${msg.contains('전송') ? 'alert-success' : (msg.contains('변경') ? 'alert-success' : 'alert-error')}">
                    ${msg}
                </div>
            </c:if>

            <!-- STEP 1: 아이디 + 이메일 입력 및 인증번호 발송 -->
            <div class="step-container">
                <div class="step-title">1단계: 본인 인증</div>
                <div class="step-description">
                    가입 시 등록한 아이디와 이메일을 입력해주세요.
                </div>

                <form action="/password/sendCode" method="post">
                    <div class="form-group">
                        <label class="form-label" for="memberId">아이디 <span class="required">*</span></label>
                        <input 
                            type="text" 
                            id="memberId" 
                            name="memberId" 
                            class="form-input"
                            placeholder="아이디를 입력하세요"
                            value="${memberId}"
                            required
                        >
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="email">이메일 <span class="required">*</span></label>
                        <input 
                            type="email" 
                            id="email" 
                            name="email" 
                            class="form-input"
                            placeholder="example@email.com"
                            value="${email}"
                            required
                        >
                    </div>

                    <button type="submit" class="btn btn-primary btn-full">
                        인증번호 받기
                    </button>
                </form>
            </div>

            <!-- STEP 2: 인증번호 입력 및 비밀번호 변경 -->
            <!-- memberId가 있으면 (인증번호 발송 성공 시) 이 폼을 표시 -->
            <div id="step2-form" class="step-container ${memberId != null ? 'active' : ''}">
                <div class="step-title">2단계: 비밀번호 변경</div>
                <div class="step-description">
                    이메일로 전송된 인증번호를 입력하고 새 비밀번호를 설정해주세요.
                </div>

                <form action="/password/reset" method="post">
                    <!-- 히든 필드로 memberId 전달 -->
                    <input type="hidden" name="memberId" value="${memberId}">
                    <input type="hidden" name="email" value="${email}">

                    <div class="form-group">
                        <label class="form-label" for="code">인증번호 <span class="required">*</span></label>
                        <input 
                            type="text" 
                            id="code" 
                            name="code" 
                            class="form-input"
                            placeholder="6자리 인증번호 입력"
                            maxlength="6"
                            required
                        >
                        <small class="form-help">이메일로 전송된 6자리 숫자를 입력하세요. (유효시간: 10분)</small>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="newPassword">새 비밀번호 <span class="required">*</span></label>
                        <input 
                            type="password" 
                            id="newPassword" 
                            name="newPassword" 
                            class="form-input"
                            placeholder="새 비밀번호를 입력하세요"
                            minlength="8"
                            required
                        >
                        <small class="form-help">8자 이상의 비밀번호를 입력하세요.</small>
                    </div>

                    <div class="form-group">
                        <label class="form-label" for="confirmPassword">비밀번호 확인 <span class="required">*</span></label>
                        <input 
                            type="password" 
                            id="confirmPassword" 
                            name="confirmPassword" 
                            class="form-input"
                            placeholder="비밀번호를 다시 입력하세요"
                            minlength="8"
                            required
                        >
                    </div>

                    <button type="submit" class="btn btn-primary btn-full">
                        비밀번호 변경
                    </button>
                </form>
            </div>

            <!-- 로그인 페이지로 돌아가기 -->
            <div class="back-to-login">
                <a href="/login">← 로그인 페이지로 돌아가기</a>
            </div>
        </div>
    </div>

<script src="/js/joohyunJS/find_password.js"></script>
</body>
</html>