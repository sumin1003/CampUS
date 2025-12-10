<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>SNS 계정 연결</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
    <link rel="stylesheet" href="<c:url value='/css/sns_link.css'/>">
    <!-- Font Awesome 아이콘 라이브러리 추가 -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body class="auth-page">
    <div class="sns-link-container">
        <!-- SNS 타입에 맞는 아이콘 표시 -->
        <c:choose>
            <c:when test="${sessionScope.tempSnsType eq 'KAKAO'}"><i class="fas fa-comment sns-icon" style="color:#FEE500;"></i></c:when>
            <c:when test="${sessionScope.tempSnsType eq 'NAVER'}"><i class="fas fa-leaf sns-icon" style="color:#03C75A;"></i></c:when>
            <c:when test="${sessionScope.tempSnsType eq 'GOOGLE'}"><i class="fab fa-google sns-icon" style="color:#DB4437;"></i></c:when>
            <c:otherwise><i class="fas fa-link sns-icon"></i></c:otherwise>
        </c:choose>
        
        <div class="link-header">
            <h1>${sessionScope.tempSnsType} 계정 연결 필요</h1>
            <p>${sessionScope.tempSnsType} 계정으로 로그인했지만, 기존 학사 계정과의 연결 정보가 없습니다.</p>
            <p>기존 학사 계정 정보를 입력하여 ${sessionScope.tempSnsType} 계정과 연결해 주세요.</p>
        </div>
        
        <!-- ✅ 안내 메시지 추가 -->
        <div class="info-box">
            <p><strong>ℹ️ 인증 방법 안내</strong></p>
            <p>• <strong>학번/교수코드/관리자코드</strong>와 <strong>비밀번호</strong>로 본인 확인 후 연동됩니다.</p>
            <p>• 학생: 학번 입력 (예: 20210001)</p>
            <p>• 교수: 교수코드 입력 (예: 10000001)</p>
            <p>• 관리자: 관리자코드 입력</p>
        </div>
        
        <!-- 에러 메시지 출력 -->
        <c:if test="${param.error != null}">
            <div class="error-message">
                <c:choose>
                    <c:when test="${param.error eq 'authFailed'}">
                        <strong>연결 실패:</strong> 회원번호 또는 비밀번호가 일치하지 않거나, 이미 다른 SNS에 연동된 계정입니다.
                    </c:when>
                    <c:when test="${param.error eq 'sessionExpired'}">
                        <strong>세션 만료:</strong> SNS 인증 정보가 사라졌습니다. 다시 로그인해 주세요.
                    </c:when>
                    <c:otherwise>
                        계정 연결 중 알 수 없는 오류가 발생했습니다.
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>

        <!-- ✅ 핵심 수정: action="/sns/link", 입력 필드명 memberNumber로 변경 -->
        <form action="<c:url value='/sns/link'/>" method="post">
            
            <div class="link-form-group">
                <label for="memberNumber">회원 번호 (학번/교수코드/관리자코드)</label>
                <input type="number" id="memberNumber" name="memberNumber" class="link-input" 
                       placeholder="예: 20210001" required>
            </div>
            
            <div class="link-form-group">
                <label for="password">비밀번호</label>
                <input type="password" id="password" name="password" class="link-input" 
                       placeholder="기존 계정의 비밀번호 입력" required>
            </div>
            
            <!-- CSRF 토큰 필드 (Spring Security 사용 시 필수) -->
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
            
            <button type="submit" class="btn-link-submit">계정 연결 및 로그인</button>
        </form>
        
        <!-- 연동 건너뛰기 기능 -->
        <div style="margin-top: 20px;">
            <a href="<c:url value='/sns/skip'/>" class="btn-text">지금은 연동하지 않고 회원가입 진행</a>
        </div>
    </div>
</body>
</html>