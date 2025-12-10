package com.example.soomin.repository;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.domain.AttendanceVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class AttendanceRepositoryImpl implements AttendanceRepository{
	
	@Autowired
	private SqlSessionTemplate sess;
	
	public List<AttendanceVO> AttendanceList(Integer member_number) {
		List<AttendanceVO> result = sess.selectList("com.example.soomin.repository.AttendanceRepository.AttendanceList",member_number);
		log.info("[AttendanceRepositoryImpl-AttendanceList"+result);
		return result;

	}
	
	public List<AttendanceVO> AttendanceDetailList(Integer member_number) {
		List<AttendanceVO> result = sess.selectList("com.example.soomin.repository.AttendanceRepository.AttendanceDetailList",member_number);
		log.info("[AttendanceRepositoryImpl-AttendanceDetailList"+result);
		return result;

	}
	
	public Integer AttendanceTotalDays(Integer member_number) {
		Integer result = sess.selectOne("com.example.soomin.repository.AttendanceRepository.AttendanceTotalDays",member_number);
		log.info("[AttendanceRepositoryImpl-AttendanceTotalDays"+result);
		return result;
	}
	public Integer AttendanceTotal(Integer member_number) {
		Integer result = sess.selectOne("com.example.soomin.repository.AttendanceRepository.AttendanceTotal",member_number);
		log.info("[AttendanceRepositoryImpl-AttendanceTotal"+result);
		return result;
	}
	
	public void updateAttendanceAccept(AttendanceFileVO fvo) {
		sess.update("com.example.soomin.repository.AttendanceRepository.updateAttendanceAccept",fvo);
	}
}

