package com.example.soomin.service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.domain.AttendanceVO;

public interface AttendanceService {

	//학생 출석관리 전체 조회
	public List<AttendanceVO> AttendanceList(Integer member_number);
	
	//학생 출석관리 과목별 조회
	public List<AttendanceVO> AttendanceDetailList(Integer member_number);
	
	//개설강의 별 총 수업 일수 
	public Integer AttendanceTotalDays(Integer member_number);
	
	//과목별 지각,결석 합산(사용안함)
	public Integer AttendanceTotal(Integer member_number);
	
	//증빙서류제출에 따른 파일 저장 및 ATTEND_ACCEPT 'WP'로 변경하여 교수에게 전달
	public void insertAttendaceReason(AttendanceFileVO fvo);
	
	//교수용 SSE 연결 생성
	public SseEmitter createEmitterForProfessor(Integer member_number);
	public void sendAttendanceAlert(Integer professorMemberNumber, String studentName);

	//특정 교수에게 새 증빙서류 알림 전송
	public void notifyNewDocumentToProfessor(Integer member_number, AttendanceVO vo);
	
	//출석 증빙서류파일 교수,학사팀 화면 미리보기
	public AttendanceFileVO getAttendFile(Integer attendId);
<<<<<<< HEAD
	
	// 학사팀 SSE 연결 생성 메소드 추가
	public SseEmitter createEmitterForAdmin(Integer memberNumber);
	
	// 학사팀 알림 전송 메소드 추가
	public void notifyAttendanceApprovalToAdmin(AttendanceVO vo);
	
	AttendanceVO getAttendanceDetailsForNotification(Integer attendId);
=======
>>>>>>> chattingTest2
}

