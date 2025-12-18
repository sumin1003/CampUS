package com.example.soomin.repository;

import java.util.Map;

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
	
	//출석 증빙서류제출 저장
	public void insertFile(AttendanceFileVO fvo) {
		
		log.info("[AttendanceFileRepositoryImpl - insertFile ] 요청");
		sess.insert("com.example.soomin.repository.AttendanceFileRepository.insertFile",fvo);
		
	}
	
	//출석 증빙서류파일 교수,학사팀 화면 미리보기
	public AttendanceFileVO getAttendFile(Integer attendId) {
		AttendanceFileVO result = sess.selectOne("com.example.soomin.repository.AttendanceFileRepository.getAttendFile", attendId);
		return result;
	}
}
