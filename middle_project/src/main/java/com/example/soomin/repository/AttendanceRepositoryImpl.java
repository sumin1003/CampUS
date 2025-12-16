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
	
	//학생 출석관리 전체 조회
	public List<AttendanceVO> AttendanceList(Integer memberNumber) {
		List<AttendanceVO> result = sess.selectList("com.example.soomin.repository.AttendanceRepository.AttendanceList",memberNumber);
		log.info("[AttendanceRepositoryImpl-AttendanceList"+result);
		return result;
	}
	
	//학생 출석관리 과목별 조회
	public List<AttendanceVO> AttendanceDetailList(Integer memberNumber) {
		List<AttendanceVO> result = sess.selectList("com.example.soomin.repository.AttendanceRepository.AttendanceDetailList",memberNumber);
		log.info("[AttendanceRepositoryImpl-AttendanceDetailList"+result);
		return result;
	}
	
	//개설강의 별 총 수업 일수 
	public Integer AttendanceTotalDays(Integer memberNumber) {
		Integer result = sess.selectOne("com.example.soomin.repository.AttendanceRepository.AttendanceTotalDays",memberNumber);
		log.info("[AttendanceRepositoryImpl-AttendanceTotalDays"+result);
		return result;
	}
	
	//과목별 지각,결석 합산(사용안함)
	public Integer AttendanceTotal(Integer memberNumber) {
		Integer result = sess.selectOne("com.example.soomin.repository.AttendanceRepository.AttendanceTotal",memberNumber);
		log.info("[AttendanceRepositoryImpl-AttendanceTotal"+result);
		return result;
	}
	
	//증빙서류제출에 따른 ATTEND_ACCEPT 'WP'로 변경하여 교수에게 전달
	public void updateAttendanceAccept(AttendanceFileVO fvo) {
		sess.update("com.example.soomin.repository.AttendanceRepository.updateAttendanceAccept",fvo);
	}
	
	//SSE 기능 - attend_id를 사용하여 해당 강의의 담당 교수 member_number를 조회
	public Integer findProfessorByAttendId(Integer attendId) {
		Integer result = sess.selectOne("com.example.soomin.repository.AttendanceRepository.findProfessorByAttendId", attendId);
		log.info("[AttendanceRepositoryImpl-findProfessorByAttendId"+result);
		return result;
		
	}
	// SSE 기능 - 알림에 필요한 학생 이름, 강의명, 출석일 등의 정보를 조회
	public AttendanceVO getAttendanceDetailsForNotification (Integer attendId) {
		AttendanceVO result = sess.selectOne("com.example.soomin.repository.AttendanceRepository.getAttendanceDetailsForNotification",attendId);
		log.info("[AttendanceRepositoryImpl-getAttendanceDetailsForNotification"+result);
		return result;
	}
<<<<<<< HEAD
	
	
=======
>>>>>>> chattingTest2
}

