// signup_step2.jsp JavaScript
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
  
  // contextPath는 JSP에서 전역 변수로 설정됨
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
        //alert('✅ 사용 가능한 아이디입니다.');
        isIdCheckedField.value = 'true';
        //memberIdInput.readOnly = true;
        //checkIdBtn.disabled = true;
        //checkIdBtn.textContent = '확인 완료';
        idStatus.textContent = '✅ 사용 가능한 아이디입니다.';
        idStatus.style.color = 'green';
      } else {
        //alert('❌ 이미 사용 중인 아이디입니다.');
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
        isAuthenticatedField.value = 'true';
        authBtn.disabled = true;
        authBtn.textContent = '인증 완료';
        memberNumberInput.readOnly = true;
        memberNameInput.readOnly = true;
        authStatus.textContent = '✅ 인증 완료! 가입을 완료할 수 있습니다.';
        authStatus.style.color = 'green';
      } else {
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