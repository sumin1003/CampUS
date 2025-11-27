package com.example.hyeyoon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hyeyoon.domain.AdminVO;
import com.example.hyeyoon.repository.AdminRepositoryImpl;


@Service
public class AdminServiceImpl implements AdminService{
	
	@Autowired
	private AdminRepositoryImpl adminRepo;  // AdminRepositoryImpl 객체 생성
	
	
	// 관리자 로그인 확인 함수
	@Override
	public int adminLogin(AdminVO vo) {
		
		return adminRepo.adminLogin(vo);
	}

}
