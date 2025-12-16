package com.example.soomin.repository;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.example.soomin.domain.AttendanceVO;
import com.example.soomin.domain.ProfessorDashboardVO;

public interface ProfessorDashboardRepository {
	

	//교수대시보드 헤더
	public List<ProfessorDashboardVO> ProfDashboardList(Integer memberNumber);
	
	//담당강의
	//public List<ProfessorDashboardVO> AssignedCoursesList(Integer member_number);
	public List<ProfessorDashboardVO> AssignedCoursesList(Integer memberNumber);
<<<<<<< HEAD
=======
	
	//교수가 담당하는 모든 학기 목록
//	public List<String> getAllAssignedSemesters(Integer member_number);
>>>>>>> chattingTest2
	
	//출석체크학생리스트
	public List<ProfessorDashboardVO> studentsList(Integer openId);
	
	// 출석체크한 학생 리스트 저장
	public Integer saveAttendance (@Param("list") List<ProfessorDashboardVO> attendanceList);
	
	//성적관리 탭 학생 성적리스트 저장(학점변경)
	Integer saveScoreList (ProfessorDashboardVO vo);
	
	//출석관리 탭 'WP' 내역 가져오기
	public List<ProfessorDashboardVO> attendStudentList(Integer member_number);
	
	//출석관리 출석 증빙서류 처리(출석처리 및 반려)
	public String attendAccept(Integer attendId, String attendAccept);

	//지도학생 목록 리스트
	public List<ProfessorDashboardVO> mentorStuList(Integer memberNumber);
	
	//지도학생 목록 총점리스트
	public List<ProfessorDashboardVO> enrollGradeList(Integer memberNumber);
<<<<<<< HEAD

=======
	
>>>>>>> chattingTest2
}
