package com.example.soomin.repository;

import java.util.List;

import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.domain.AttendanceVO;

public interface AttendanceRepository {
	
	//학생 출석관리 전체 조회
	public List<AttendanceVO> AttendanceList(Integer memberNumber);
	
	//학생 출석관리 과목별 조회
	public List<AttendanceVO> AttendanceDetailList(Integer memberNumber);
	
	//개설강의 별 총 수업 일수 
	public Integer AttendanceTotalDays(Integer memberNumber);
	
	//과목별 지각,결석 합산(사용안함)
	public Integer AttendanceTotal(Integer memberNumber);
	
	//증빙서류제출에 따른 ATTEND_ACCEPT 'WP'로 변경하여 교수에게 전달
	public void updateAttendanceAccept(AttendanceFileVO fvo);
	
	//SSE 기능 - attend_id를 사용하여 해당 강의의 담당 교수 member_number를 조회
	public Integer findProfessorByAttendId(Integer attendId);
	
	// SSE 기능 - 알림에 필요한 학생 이름, 강의명, 출석일 등의 정보를 조회
	public AttendanceVO getAttendanceDetailsForNotification (Integer attendId);
<<<<<<< HEAD
	
	
=======
>>>>>>> chattingTest2

}
