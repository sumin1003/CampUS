package com.example.test.repository;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.test.domain.AttendanceFileVO;
import com.example.test.domain.AttendanceVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class AttendanceRepositoryImpl implements AttendanceRepository{
	
	@Autowired
	private SqlSessionTemplate sess;
	
	public List<AttendanceVO> AttendanceList(long member_number) {
		List<AttendanceVO> result = sess.selectList("com.example.joohyun.repository.AttendanceRepository.AttendanceList",member_number);
		log.info("[AttendanceRepositoryImpl-AttendanceList"+result);
		return result;

	}
	
	public List<AttendanceVO> AttendanceDetailList(long member_number) {
		List<AttendanceVO> result = sess.selectList("com.example.joohyun.repository.AttendanceRepository.AttendanceDetailList",member_number);
		log.info("[AttendanceRepositoryImpl-AttendanceDetailList"+result);
		return result;

	}
	
	public Integer AttendanceTotalDays(long member_number) {
		Integer result = sess.selectOne("com.example.joohyun.repository.AttendanceRepository.AttendanceTotalDays",member_number);
		log.info("[AttendanceRepositoryImpl-AttendanceTotalDays"+result);
		return result;
	}
	public Integer AttendanceTotal(long member_number) {
		Integer result = sess.selectOne("com.example.joohyun.repository.AttendanceRepository.AttendanceTotal",member_number);
		log.info("[AttendanceRepositoryImpl-AttendanceTotal"+result);
		return result;
	}
	
	public void updateAttendanceAccept(AttendanceFileVO fvo) {
		sess.update("com.example.joohyun.repository.AttendanceRepository.updateAttendanceAccept",fvo);
	}
}

