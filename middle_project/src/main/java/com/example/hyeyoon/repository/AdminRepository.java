package com.example.hyeyoon.repository;

import com.example.hyeyoon.domain.AdminVO;


public interface AdminRepository {
	
	// 관리자 로그인 확인 함수
	public int adminLogin(AdminVO vo);
}
