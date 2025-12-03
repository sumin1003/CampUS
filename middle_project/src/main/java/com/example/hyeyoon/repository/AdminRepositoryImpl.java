package com.example.hyeyoon.repository;

import java.util.HashMap;
import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.hyeyoon.domain.AdminVO;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Repository
public class AdminRepositoryImpl implements AdminRepository{
	
	@Autowired
	private SqlSessionTemplate sess;   // 매퍼 연결용 객체 생성

	
	// 관리자 로그인 확인 함수
	@Override
	public int adminLogin(AdminVO vo) {
		
		int result = sess.selectOne("mappers.hyeyoonMapper.AdminMapper.adminLogin", vo);
		
		log.info("[AdminRepositoryImpl - adminLogin() 호출 : "+result);
		
		return result;
	}
	
	// 관리자 통계 대시보드 - 학과별 학생 총 수
	public List<HashMap> getMajorTotalStudent() {
		
		List<HashMap> result = sess.selectList("mappers.hyeyoonMapper.AdminMapper.getMajorTotalStudent");
		
		log.info("AdminRepositoryImpl - getMajorTotalStudent() 호출 : "+result.toString());
		
		return result;
	}
	
}
