<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    
    <meta name="_csrf" content="${_csrf.token}"/>
	<meta name="_csrf_header" content="${_csrf.headerName}"/>
    
    <title>회원가입 - 정보 입력 및 학생 인증</title>
    <link rel="stylesheet" href="css/styles.css">
    <link rel="stylesheet" href="css/signup_step2.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    
    <script>
	    const contextPath = '${pageContext.request.contextPath}';
	</script>
</head>
<body class="auth-page">

    <div class="auth-container">
        <div class="auth-card">
            
            <div class="auth-header">
                <h1 class="auth-logo">CampUS</h1>
                <p class="auth-subtitle">회원가입 (2/2)</p>
            </div>
            
            <div class="signup-progress">
                <div class="progress-step completed">
                    <div class="step-number">✓</div>
                    <div class="step-label">약관동의</div>
                </div>
                <div class="progress-line completed"></div>
                <div class="progress-step active">
                    <div class="step-number">2</div>
                    <div class="step-label">정보입력 및 학생 인증</div>
                </div>
            </div>
            
            <c:if test="${param.error != null}">
                <div class="alert alert-error">
                    <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <circle cx="12" cy="12" r="10"></circle>
                        <line x1="15" y1="9" x2="9" y2="15"></line>
                        <line x1="9" y1="9" x2="15" y2="15"></line>
                    </svg>
                    <span>
                        <c:choose>
                            <c:when test="${param.error == 'notMatched'}">입력하신 정보가 등록된 학생 정보와 일치하지 않습니다.</c:when>
                            <c:when test="${param.error == 'alreadyMember'}">이미 가입된 학번입니다.</c:when>
                            <c:when test="${param.error == 'duplicateId'}">이미 사용 중인 아이디입니다.</c:when>
                            <c:when test="${param.error == 'duplicateEmail'}">이미 사용 중인 이메일입니다.</c:when>
                            <c:when test="${param.error == 'authRequired'}">학적 인증을 완료해주세요.</c:when>
                            <c:otherwise>회원가입 중 오류가 발생했습니다.</c:otherwise>
                        </c:choose>
                    </span>
                </div>
            </c:if>

			<form action="${pageContext.request.contextPath}/member/signup" method="POST" class="auth-form" id="signupForm">
			    
			    <!-- ✅ CSRF 토큰 hidden input 추가 (Spring Security용) -->
			    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
			    
			    <!-- ⭐ hidden 필드 추가 -->
			    <input type="hidden" name="member_role" value="STUDENT">
			    <input type="hidden" name="isAuthenticated" id="isAuthenticated" value="false">
			    <input type="hidden" name="isIdChecked" id="isIdChecked" value="false">
			    
			    <!-- ============================================ -->
			    <!-- 로그인 정보 입력 섹션 -->
			    <!-- ============================================ -->
			    <h3 style="margin: 0 0 1rem 0; color: var(--text-primary);">로그인 정보</h3>
			    
			    <div class="form-group">
			        <label for="memberId" class="form-label">로그인 아이디 <span class="required">*</span></label>
			        <div class="input-with-button">
			            <input type="text" id="memberId" name="member_id" class="form-input" 
			                   placeholder="로그인에 사용할 아이디를 입력하세요" 
			                   maxlength="20" required>
			            <button type="button" class="btn btn-outline btn-sm" id="checkIdBtn">중복확인</button>
			        </div>
			        <span id="idStatus" class="form-help">영문/숫자 조합 5~20자. 중복 확인이 필요합니다.</span>
			    </div>
			
			    <div class="form-group">
			        <label for="password" class="form-label">비밀번호 <span class="required">*</span></label>
			        <input type="password" id="password" name="member_password" class="form-input" 
			               placeholder="비밀번호를 입력하세요" required>
			        <span class="form-help">영문, 숫자, 특수문자 조합 8-20자</span>
			    </div>
			
			    <div class="form-group">
			        <label for="passwordConfirm" class="form-label">비밀번호 확인 <span class="required">*</span></label>
			        <input type="password" id="passwordConfirm" class="form-input" 
			               placeholder="비밀번호를 다시 입력하세요" required>
			        <span id="passwordMatchError" class="text-danger" style="display:none;">비밀번호가 일치하지 않습니다.</span>
			    </div>
			
			    <hr style="margin: 2rem 0; border-color: var(--border);">
			    
			    <!-- ============================================ -->
			    <!-- 학생 인증 섹션 -->
			    <!-- ============================================ -->
			    <div class="form-notice">
			        <i class="fas fa-info-circle" style="font-size: 1.25rem;"></i>
			        <p>
			            **학생 인증**을 위해 입력하신 정보는 학교 학적 DB와 대조됩니다. 정확히 입력해주세요.
			        </p>
			    </div>
			    
			    <div class="form-group">
			        <label for="memberName" class="form-label">이름 <span class="required">*</span></label>
			        <input type="text" id="memberName" name="member_name" class="form-input" 
			               placeholder="본인 이름을 입력하세요" required>
			    </div>
			
			    <div class="form-group">
			        <label for="memberNumber" class="form-label">학번 <span class="required">*</span></label>
			        <div class="input-with-button">
			            <input type="number" id="memberNumber" name="member_number" class="form-input" 
			                   placeholder="학번을 입력하세요 (예: 20241234)" required>
			            <button type="button" id="authBtn" class="btn btn-primary btn-sm">학적 인증하기</button>
			        </div>
			        <span id="authStatus" class="form-help">학적 정보 인증에 성공해야 회원가입이 완료됩니다.</span>
			    </div>
			
			    <hr style="margin: 2rem 0; border-color: var(--border);">
			    
			    <!-- ============================================ -->
			    <!-- 연락처 정보 섹션 -->
			    <!-- ============================================ -->
			    <h3 style="margin: 0 0 1rem 0; color: var(--text-primary);">연락처 정보</h3>
			    
			    <div class="form-group">
			        <label for="memberEmail" class="form-label">이메일 <span class="required">*</span></label>
			        <input type="email" id="memberEmail" name="member_email" class="form-input" 
			               placeholder="example@email.com" required>
			        <span class="form-help">로그인 계정 복구에 사용됩니다</span>
			    </div>
			    
			    <div class="form-group">
			        <label for="phone" class="form-label">전화번호 <span class="required">*</span></label>
			        <input type="tel" id="phone" name="member_phone" class="form-input" 
			               placeholder="010-0000-0000" pattern="[0-9]{3}-[0-9]{4}-[0-9]{4}" required>
			        <span class="form-help">형식: 010-0000-0000</span>
			    </div>
			    
			    <div class="form-actions">
			        <button type="button" class="btn btn-outline" onclick="history.back()">이전</button>
			        <button type="submit" class="btn btn-primary" id="submitBtn" disabled>가입 완료</button>
			    </div>
			</form>
            
            <div class="auth-links">
                이미 계정이 있으신가요? <a href="${pageContext.request.contextPath}/login">로그인</a>
            </div>

        </div>
    </div>
    
    <script src="js/joohyunJS/signup_step2.js"></script>
</body>
</html>