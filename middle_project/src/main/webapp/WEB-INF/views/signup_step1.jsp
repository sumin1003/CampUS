<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>회원가입 - 개인정보 동의</title>
  <link rel="stylesheet" href="css/styles.css">
</head>
<body class="auth-page">
  <div class="auth-container">
    <div class="auth-card">
      <div class="auth-header">
        <h1 class="auth-logo">CampUS</h1>
        <p class="auth-subtitle">회원가입 (1/2)</p>
      </div>

      <div class="signup-progress">
        <div class="progress-step active">
          <div class="step-number">1</div>
          <div class="step-label">약관동의</div>
        </div>
        <div class="progress-line"></div>
        <div class="progress-step">
          <div class="step-number">2</div>
          <div class="step-label">정보입력 및 인증</div> 
        </div>
      </div>

      <form class="auth-form" id="termsForm">
        <div class="terms-container">
          <div class="terms-item">
            <label class="checkbox-label">
              <input type="checkbox" id="agreeAll">
              <span class="checkbox-text">전체 동의</span>
            </label>
          </div>

          <div class="terms-divider"></div>

          <div class="terms-item">
            <label class="checkbox-label">
              <input type="checkbox" class="terms-checkbox required-term" required> 
              <span class="checkbox-text">[필수] 이용약관 동의</span>
            </label>
            <button type="button" class="btn-text view-terms">보기</button>
          </div>

          <div class="terms-item">
            <label class="checkbox-label">
              <input type="checkbox" class="terms-checkbox required-term" required>
              <span class="checkbox-text">[필수] 개인정보 수집 및 이용 동의</span>
            </label>
            <button type="button" class="btn-text view-terms">보기</button>
          </div>

          <div class="terms-item">
            <label class="checkbox-label">
              <input type="checkbox" class="terms-checkbox">
              <span class="checkbox-text">[선택] 마케팅 정보 수신 동의</span>
            </label>
            <button type="button" class="btn-text view-terms">보기</button>
          </div>

          <div class="terms-item">
            <label class="checkbox-label">
              <input type="checkbox" class="terms-checkbox">
              <span class="checkbox-text">[선택] 이벤트 및 혜택 알림 수신 동의</span>
            </label>
            <button type="button" class="btn-text view-terms">보기</button>
          </div>
        </div>

        <div class="form-actions">
          <button type="button" class="btn btn-outline" onclick="history.back()">이전</button>
          <button type="button" class="btn btn-primary" id="nextButton" disabled>다음</button>
        </div>
      </form>
    </div>
  </div>

  <div class="modal" id="termsModal">
    <div class="modal-content">
      <div class="modal-header">
        <h2>이용약관</h2>
        <button class="modal-close">&times;</button>
      </div>
      <div class="modal-body">
        <div class="terms-content">
          <h3>제1조 (목적)</h3>
          <p>본 약관은 UniLife(이하 "회사")가 제공하는 대학생활 통합 플랫폼 서비스의 이용과 관련하여 회사와 회원 간의 권리, 의무 및 책임사항을 규정함을 목적으로 합니다.</p>
          
          <h3>제2조 (정의)</h3>
          <p>1. "서비스"란 회사가 제공하는 대학생활 관련 모든 서비스를 의미합니다.</p>
          <p>2. "회원"이란 본 약관에 동의하고 회사와 서비스 이용계약을 체결한 자를 말합니다.</p>
          
          <h3>제3조 (약관의 효력 및 변경)</h3>
          <p>본 약관은 서비스를 이용하고자 하는 모든 회원에 대하여 그 효력을 발생합니다.</p>
        </div>
      </div>
      <div class="modal-footer">
        <button class="btn btn-primary" id="modalConfirmBtn">확인</button>
      </div>
    </div>
  </div>
  
<script>
    document.addEventListener('DOMContentLoaded', function() {
        const agreeAll = document.getElementById('agreeAll');
        const termCheckboxes = document.querySelectorAll('.terms-checkbox');
        // 필수 약관만 선택
        const requiredTerms = document.querySelectorAll('.required-term');
        const nextButton = document.getElementById('nextButton');

        // 약관 동의 상태 확인 및 버튼 활성화/비활성화
        function checkRequiredTerms() {
            let allRequiredChecked = true;
            requiredTerms.forEach(checkbox => {
                if (!checkbox.checked) {
                    allRequiredChecked = false;
                }
            });
            // 필수 약관이 모두 체크되어야 '다음' 버튼 활성화
            nextButton.disabled = !allRequiredChecked;
            return allRequiredChecked;
        }
        
        // --- 버튼 활성화/비활성화 로직 ---

        // 전체 동의 체크박스
        agreeAll.addEventListener('change', function() {
            termCheckboxes.forEach(checkbox => {
                checkbox.checked = this.checked;
            });
            checkRequiredTerms();
        });

        // 개별 약관 체크박스
        termCheckboxes.forEach(checkbox => {
            checkbox.addEventListener('change', function() {
                // 개별 약관 상태를 보고 '전체 동의' 상태 업데이트
                let allChecked = true;
                termCheckboxes.forEach(cb => {
                    if (!cb.checked) {
                        allChecked = false;
                    }
                });
                agreeAll.checked = allChecked;
                
                checkRequiredTerms();
            });
        });
        
        // '다음' 버튼 클릭 시 최종 확인 후 이동
        nextButton.addEventListener('click', function() {
            if (checkRequiredTerms()) {
                // 필수 약관 동의 완료 시, 다음 페이지로 이동
                // 다음 페이지 URL을 'signup_form' 또는 'signup_step2'로 지정합니다.
                location.href = 'signup_step2'; 
            } else {
                alert('필수 약관에 모두 동의해야 다음 단계로 진행할 수 있습니다.');
            }
        });

        // 초기 로드 시 확인
        checkRequiredTerms();
        
        
        // --- 모달 로직 (약관 보기 기능) ---
        const termsModal = document.getElementById('termsModal');
        const modalConfirmBtn = document.getElementById('modalConfirmBtn');
        const modalCloseBtn = document.querySelector('.modal-close');
        const viewButtons = document.querySelectorAll('.view-terms');
        
        // '보기' 버튼 클릭 시 모달 열기
        viewButtons.forEach(button => {
            button.addEventListener('click', function() {
                termsModal.classList.add('active');
            });
        });

        // 모달 닫기 함수
        function closeModal() {
            termsModal.classList.remove('active');
        }

        // '확인' 버튼 클릭 시 모달 닫기
        modalConfirmBtn.addEventListener('click', closeModal);

        // 'X' 버튼 클릭 시 모달 닫기
        modalCloseBtn.addEventListener('click', closeModal);

        // 모달 외부 클릭 시 닫기
        window.addEventListener('click', function(event) {
            if (event.target === termsModal) {
                closeModal();
            }
        });
    });
</script>
</body>
</html>