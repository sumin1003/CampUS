// 비밀번호 확인 검증 12/16
document.querySelector('#step2-form form')?.addEventListener('submit', function(e) {
	const password = document.getElementById('newPassword').value;
	const confirmPassword = document.getElementById('confirmPassword').value;

	if (password !== confirmPassword) {
		e.preventDefault();
		alert('비밀번호가 일치하지 않습니다.');
		return false;
	}

	// 비밀번호 강도 체크 (선택사항)
	if (password.length < 8) {
		e.preventDefault();
		alert('비밀번호는 8자 이상이어야 합니다.');
		return false;
	}
});

// 인증번호 입력란에 숫자만 입력되도록 제한
document.getElementById('code')?.addEventListener('input', function(e) {
	this.value = this.value.replace(/[^0-9]/g, '');
});