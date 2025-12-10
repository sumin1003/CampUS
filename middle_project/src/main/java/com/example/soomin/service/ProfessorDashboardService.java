package com.example.soomin.service;

import java.util.List;

import com.example.soomin.domain.ProfessorDashboardVO;

public interface ProfessorDashboardService {
	
	//교수대시보드 헤더
	public List<ProfessorDashboardVO> ProfDashboardList(Integer member_number);
	
	//담당강의
	public List<ProfessorDashboardVO> AssignedCoursesList(Integer member_number);

	//출석체크학생리스트
	public List<ProfessorDashboardVO> studentsList(Integer openId);
	
	// 출석체크학생리스트에 수업날짜
	public List<String> getOpenDate(String openDate);
	
	// 출석체크한 학생 리스트 저장
	public Integer saveAttendance(List<ProfessorDashboardVO> attendanceList);
	
	// 성적관리 탭 학생 성적리스트 저장
	public Integer saveScore(List<ProfessorDashboardVO> scoreList);
	
	//출석관리 탭 'WP' 내역 가져오기
	public List<ProfessorDashboardVO> attendStudentList(Integer member_number);
}
