package com.example.hyeyoon.repository;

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
		
		int result = sess.selectOne("hyeyoonMapper.AdminMapper.adminLogin", vo);
		
		log.info("[AdminRepositoryImpl - adminLogin() 호출 : "+result);
		sess.close();
		return result;
	}
	
}
