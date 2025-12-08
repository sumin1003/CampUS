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
    <!-- Tailwind CSS를 사용하지 않는 환경을 가정하여 일반 CSS 링크 유지 -->
    <link rel="stylesheet" href="css/styles.css"> 
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    <!-- 임시 스타일 (Tailwind 대체) -->
    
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
                <div class="alert alert-error" style="background-color: #fee; border: 1px solid #fcc; padding: 12px; margin-bottom: 20px; border-radius: 4px; color: #c00;">
                    <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" style="display: inline-block; vertical-align: middle; margin-right: 8px;">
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

            <!-- ⭐ form action 경로 확인: /member/signup -->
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
			        <span id="passwordMatchError" class="text-danger" style="display:none; color: red;">비밀번호가 일치하지 않습니다.</span>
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
			    
			    <!-- ⭐ 이메일 필드 추가 (필수!) -->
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
    
    <script>
    document.addEventListener('DOMContentLoaded', function() {
        const passwordInput = document.getElementById('password');
        const passwordConfirmInput = document.getElementById('passwordConfirm');
        const passwordMatchError = document.getElementById('passwordMatchError');
        const memberIdInput = document.getElementById('memberId');
        const checkIdBtn = document.getElementById('checkIdBtn');
        const idStatus = document.getElementById('idStatus');
        const authBtn = document.getElementById('authBtn');
        const memberNumberInput = document.getElementById('memberNumber');
        const memberNameInput = document.getElementById('memberName');
        const authStatus = document.getElementById('authStatus');
        const submitBtn = document.getElementById('submitBtn');
        const isAuthenticatedField = document.getElementById('isAuthenticated');
        const isIdCheckedField = document.getElementById('isIdChecked');
        const form = document.getElementById('signupForm');
        
        const contextPath = '${pageContext.request.contextPath}' || '';
        console.log('Context Path:', contextPath);
        
        // ✅ CSRF 토큰 가져오기
        const csrfTokenMeta = document.querySelector('meta[name="_csrf"]');
        const csrfHeaderMeta = document.querySelector('meta[name="_csrf_header"]');
        
        const csrfToken = csrfTokenMeta ? csrfTokenMeta.getAttribute('content') : '';
        const csrfHeader = csrfHeaderMeta ? csrfHeaderMeta.getAttribute('content') : 'X-CSRF-TOKEN';
        
        console.log('🔐 CSRF 설정:');
        console.log('  - Header:', csrfHeader);
        console.log('  - Token:', csrfToken ? '존재함 (길이: ' + csrfToken.length + ')' : '❌ 없음');
        
        if (!csrfToken) {
            console.warn('⚠️ CSRF 토큰이 없습니다. 개발 환경이거나 CSRF가 비활성화되어 있을 수 있습니다.');
        }
        
        // --- 아이디 입력 변경 감지 시 중복 확인 상태 초기화 ---
        memberIdInput.addEventListener('input', function() {
            isIdCheckedField.value = 'false';
            idStatus.textContent = '영문/숫자 조합 5~20자. 중복 확인이 필요합니다.';
            idStatus.style.color = 'var(--text-secondary)';
            checkFormValidity();
        });

        // --- 1. 아이디 중복 확인 (AJAX) ---
        checkIdBtn.addEventListener('click', function() {
            const memberId = memberIdInput.value.trim();
            
            console.log('=== 아이디 중복 확인 시작 ===');
            console.log('입력된 아이디:', memberId);
            
            if (memberId.length < 5) {
                alert('아이디는 5자 이상 입력해야 합니다.');
                return;
            }

            const checkIdUrl = contextPath + '/member/checkId?memberId=' + encodeURIComponent(memberId);
            console.log('요청 URL:', checkIdUrl);

            fetch(checkIdUrl, {
                method: 'GET',
                headers: {
                    'Content-Type': 'application/json'
                }
            })
            .then(response => {
                console.log('응답 상태:', response.status);
                console.log('응답 Content-Type:', response.headers.get('Content-Type'));
                
                if (!response.ok) {
                    throw new Error('서버 응답 오류: ' + response.status);
                }
                return response.json();
            })
            .then(data => {
                console.log('응답 데이터:', JSON.stringify(data, null, 2));
                
                if (data.isAvailable === true) {
                    alert('✅ 사용 가능한 아이디입니다.');
                    isIdCheckedField.value = 'true';
                    memberIdInput.readOnly = true;
                    checkIdBtn.disabled = true;
                    checkIdBtn.textContent = '확인 완료';
                    idStatus.textContent = '✅ 사용 가능한 아이디입니다.';
                    idStatus.style.color = 'green';
                } else {
                    alert('❌ 이미 사용 중인 아이디입니다.');
                    isIdCheckedField.value = 'false';
                    idStatus.textContent = '❌ 이미 사용 중인 아이디입니다.';
                    idStatus.style.color = 'red';
                }
                checkFormValidity();
            })
            .catch(error => {
                console.error('아이디 중복 확인 오류:', error);
                alert('서버 오류가 발생했습니다: ' + error.message);
                isIdCheckedField.value = 'false';
                checkFormValidity();
            });
        });

        // --- 2. 비밀번호 일치 확인 ---
        function checkPasswordMatch() {
            const isMatch = passwordInput.value === passwordConfirmInput.value;
            if (!isMatch && passwordConfirmInput.value.length > 0) {
                passwordMatchError.style.display = 'block';
                return false;
            } else {
                passwordMatchError.style.display = 'none';
                return true;
            }
        }
        passwordConfirmInput.addEventListener('keyup', checkPasswordMatch);

        // --- 3. 학적 인증 처리 (AJAX) ---
        authBtn.addEventListener('click', function() {
            const memberNumber = memberNumberInput.value.trim();
            const memberName = memberNameInput.value.trim();
        
            console.log('=== 학적 인증 시작 ===');
            console.log('입력된 학번:', memberNumber);
            console.log('입력된 이름:', memberName);
        
            if (!memberNumber || !memberName) {
            	authStatus.textContent = '❌ 학번과 이름을 모두 입력해주세요.';
                authStatus.style.color = 'red';
                return;
            }
            
            const authData = {
                member_number: memberNumber,
                member_name: memberName
            };
        
            const authUrl = contextPath + '/member/authenticateStudent';
            console.log('요청 URL:', authUrl);
            console.log('요청 본문:', JSON.stringify(authData));
        
            // ✅ 헤더 구성 (CSRF 토큰이 있으면 포함)
            const headers = { 'Content-Type': 'application/json' };
            if (csrfToken && csrfHeader) {
                headers[csrfHeader] = csrfToken;
                console.log('CSRF 헤더 추가:', csrfHeader, '=', csrfToken.substring(0, 20) + '...');
            } else {
                console.warn('⚠️ CSRF 토큰이 없어 헤더를 생략합니다.');
            }
        
            fetch(authUrl, {
                method: 'POST',
                headers: headers,
                body: JSON.stringify(authData)
            })
            .then(response => {
                console.log('응답 상태:', response.status);
                console.log('응답 Content-Type:', response.headers.get('Content-Type'));
                
                // ✅ HTML 응답 감지
                const contentType = response.headers.get('Content-Type');
                if (contentType && contentType.includes('text/html')) {
                    return response.text().then(html => {
                        console.error('❌ HTML 응답 받음:', html.substring(0, 200));
                        throw new Error('서버가 HTML을 반환했습니다. 인증 오류일 수 있습니다.');
                    });
                }
                
                if (!response.ok) {
                    throw new Error('서버 응답 오류: ' + response.status);
                }
                return response.json();
            })
            .then(data => {
                console.log('응답 데이터:', JSON.stringify(data, null, 2));
                
                if (data.alreadyRegistered) {
                    authStatus.textContent = '❌ 이미 가입된 학번입니다.';
                    authStatus.style.color = 'red';
                    isAuthenticatedField.value = 'false';
                    memberNumberInput.readOnly = true; // 입력 차단
                    memberNameInput.readOnly = true;
                    authBtn.disabled = true;
                } else if (data.isVerified === true) {
                    //alert('✅ 학생 학적 인증이 완료되었습니다.');
                    isAuthenticatedField.value = 'true';
                    authBtn.disabled = true;
                    authBtn.textContent = '인증 완료';
                    memberNumberInput.readOnly = true;
                    memberNameInput.readOnly = true;
                    authStatus.textContent = '✅ 인증 완료! 가입을 완료할 수 있습니다.';
                    authStatus.style.color = 'green';
                } else {
                    //alert('❌ 인증에 실패했습니다. 학번과 이름을 확인해주세요.');
                    isAuthenticatedField.value = 'false';
                    authStatus.textContent = '❌ 인증 실패! 입력 정보를 확인해주세요.';
                    authStatus.style.color = 'red';
                }
                checkFormValidity();
            })
            .catch(error => {
                console.error('학적 인증 오류:', error);
                alert('학적 인증 중 오류가 발생했습니다.\n\n' + error.message + '\n\n페이지를 새로고침한 후 다시 시도해주세요.');
                isAuthenticatedField.value = 'false';
                checkFormValidity();
            });
        });

        // --- 4. 폼 유효성 검사 및 버튼 활성화 ---
        function checkFormValidity() {
            const requiredInputs = form.querySelectorAll('[required]');
            let isAllFieldsFilled = true;
            requiredInputs.forEach(input => {
                if (input.type !== 'hidden' && !input.value) isAllFieldsFilled = false;
            });
            
            const isFormComplete = isAllFieldsFilled &&
                                   checkPasswordMatch() &&
                                   isIdCheckedField.value === 'true' &&
                                   isAuthenticatedField.value === 'true';
            
            submitBtn.disabled = !isFormComplete;
        }

        document.querySelectorAll('.auth-form input').forEach(input => {
            input.addEventListener('change', checkFormValidity);
            input.addEventListener('keyup', checkFormValidity);
        });
        
        // --- 5. 전화번호 자동 하이픈 추가 ---
        document.getElementById('phone').addEventListener('input', function(e) {
            let value = e.target.value.replace(/[^0-9]/g, '');
            if (value.length > 3 && value.length <= 7) {
                value = value.slice(0, 3) + '-' + value.slice(3);
            } else if (value.length > 7) {
                value = value.slice(0, 3) + '-' + value.slice(3, 7) + '-' + value.slice(7, 11);
            }
            e.target.value = value;
        });

        checkFormValidity();
    });

    // --- 6. 최종 폼 제출 시 유효성 재확인 ---
    document.getElementById('signupForm').addEventListener('submit', function(e) {
        const password = document.getElementById('password').value;
        const passwordConfirm = document.getElementById('passwordConfirm').value;
        const isAuthenticated = document.getElementById('isAuthenticated').value;
        const isIdChecked = document.getElementById('isIdChecked').value;
        
        console.log('=== 폼 제출 시도 ===');
        console.log('비밀번호 일치:', password === passwordConfirm);
        console.log('학적 인증:', isAuthenticated);
        console.log('아이디 확인:', isIdChecked);
        
        if (password !== passwordConfirm) {
            e.preventDefault();
            alert('비밀번호가 일치하지 않습니다.');
            return;
        }
        if (isAuthenticated !== 'true') {
            e.preventDefault();
            alert('학적 인증을 완료해주세요.');
            return;
        }
        if (isIdChecked !== 'true') {
            e.preventDefault();
            alert('아이디 중복 확인을 완료해주세요.');
            return;
        }
        
        console.log('✅ 폼 제출 시작');
    });
	</script>

</body>
</html>