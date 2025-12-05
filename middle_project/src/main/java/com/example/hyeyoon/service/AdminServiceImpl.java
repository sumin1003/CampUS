package com.example.hyeyoon.service;

import java.util.HashMap;
import java.util.List;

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
	
	
	// 관리자 대시보드 - 전체 학생 수
	public int getTotalStudent() {
		return adminRepo.getTotalStudent();
	}
	
	// 관리자 대시보드 - 전체 개설 강의 수 (해당 학기)
	public int getTotalCourse(String semester) {
		return adminRepo.getTotalCourse(semester);
	}
	
	
	// 관리자 통계 대시보드 - 학과별 학생 총 수
	public List<HashMap> getMajorTotalStudent() {
		return adminRepo.getMajorTotalStudent();
	}
	
	// 관리자 통계 대시보드 - 학기별 강의 총 수
	public List<HashMap> getSemestarTotalCourse() {
		return adminRepo.getSemestarTotalCourse();
	}

}
