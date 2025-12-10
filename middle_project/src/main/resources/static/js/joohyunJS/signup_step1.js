// signup_step1.jsp JavaScript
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