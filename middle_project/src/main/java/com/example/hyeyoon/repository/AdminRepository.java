package com.example.hyeyoon.repository;

import java.util.HashMap;
import java.util.List;

import com.example.hyeyoon.domain.AdminVO;
import com.example.hyeyoon.domain.CourseVO;
import com.example.hyeyoon.domain.MajorVO;
import com.example.hyeyoon.domain.MemberVO;
import com.example.hyeyoon.domain.Open_courseVO;


public interface AdminRepository {
	
	// 관리자 로그인 확인 함수
	public int adminLogin(AdminVO vo);
	
	
	// 관리자 대시보드 - 전체 학생 수
	public int getTotalStudent();
	
	// 관리자 대시보드 - 전체 개설 강의 수 (해당 학기)
	public int getTotalCourse(String semester);
	
	
	// 관리자 승인 관리 대시보드 - 출석인정 승인 대기목록
	public List<HashMap> getAllowAttendanceList();
	
	// 관리자 승인관리 대시보드 - 출결 승인처리
	public int updateAttendanceY(int member_number, String attend_date);
	
	// 관리자 승인관리 대시보드 - 출결 반려처리
	public int updateAttendanceR(int member_number, String attend_date);
	
	
	// 관리자 학생정보 수정 대시보드 - 학생 조회
	public MemberVO searchStudentInfo(int stdNum);
	
	// 관리자 학생정보 수정 대시보드 - 학생 정보 수정
	public int updateStudentInfo(MemberVO vo);
	
	// 관리자 학생정보 수정 대시보드 - 학과 전체 조회
	public List<MajorVO> getMajorList();
	
	
	// 관리자 개설강의 관리 - 학기 선택지 옵션 가져오기
	public List<HashMap> getSemesterOption();
	
	// 관리자 개설강의 관리 - 전체, 전공, 교양 강의 수 조회
	public HashMap getTotalCourseBySemester(String semester);
	
	// 관리자 개설강의 관리 - 학기별 개설강의 전체 조회
	public List<HashMap> getCourseListBySemesterPaging(HashMap searchParams);
	
	// 관리자 개설강의 관리 - 전체 개설강의 개수 (검색 결과 포함)
	public int getCourseListCount(HashMap searchParams);
	
	// 관리자 개설강의 관리 - 학과 선택에 따른 교수 선택지 조회
	public List<MemberVO> searchProfByMajorId(String major_id);
	
	// 관리자 개설강의 관리 - 강의코드가 존재하는지 조회
	public CourseVO checkCourseId(CourseVO vo);
	
	// 관리자 개설강의 관리 - 강의코드 존재하면 open_course 테이블에 insert
	public int insertOpenCourse(Open_courseVO vo);
	
	// 관리자 개설강의 관리 - 새로운 강의코드일 경우 course 테이블에도 insert
	public int insertCourse(CourseVO vo);
	
	
	// 관리자 통계 대시보드 - 학과별 학생 총 수
	public List<HashMap> getMajorTotalStudent();
	
	// 관리자 통계 대시보드 - 학기별 강의 총 수
	public List<HashMap> getSemestarTotalCourse();
	
	// 관리자 통계 대시보드 - 전공, 학년별 평균 성적
	public List<HashMap> getMajorGradeScoreAvg();
}
