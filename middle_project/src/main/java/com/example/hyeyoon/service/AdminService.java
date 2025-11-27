package com.example.hyeyoon.service;

import com.example.hyeyoon.domain.AdminVO;


// AdminService 인터페이스
public interface AdminService {
	
	// 관리자 로그인 확인 함수
	public int adminLogin(AdminVO vo);
	
}
