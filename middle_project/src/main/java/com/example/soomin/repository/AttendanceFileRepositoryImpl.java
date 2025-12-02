package com.example.soomin.repository;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.soomin.domain.AttendanceFileVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class AttendanceFileRepositoryImpl implements AttendanceFileRepository{
	
	@Autowired
	private SqlSessionTemplate sess;
	
	public void insertFile(AttendanceFileVO fvo) {
		
		log.info("[AttendanceFileRepositoryImpl - insertFile ] 요청");
		sess.insert("com.example.soomin.repository.AttendanceFileRepository.insertFile",fvo);
		
	}
}
