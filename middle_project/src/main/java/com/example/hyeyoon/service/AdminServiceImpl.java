package com.example.hyeyoon.service;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hyeyoon.domain.AdminVO;
import com.example.hyeyoon.domain.CourseVO;
import com.example.hyeyoon.domain.MajorVO;
import com.example.hyeyoon.domain.MemberVO;
import com.example.hyeyoon.domain.Open_courseVO;
import com.example.hyeyoon.repository.AdminRepositoryImpl;


@Service
public class AdminServiceImpl implements AdminService{
	
	@Autowired
	private AdminRepositoryImpl adminRepo;  // AdminRepositoryImpl 객체 생성
	
	
	// 관리자 로그인 확인 함수
	@Override
	public int adminLogin(AdminVO vo) {
		
		return adminRepo.adminLogin(vo);
	}
	
	
	// 관리자 대시보드 - 전체 학생 수
	public int getTotalStudent() {
		return adminRepo.getTotalStudent();
	}
	
	// 관리자 대시보드 - 전체 개설 강의 수 (해당 학기)
	public int getTotalCourse(String semester) {
		return adminRepo.getTotalCourse(semester);
	}
	
	
	// 관리자 학생정보 수정 대시보드 - 학생 조회
	public MemberVO searchStudentInfo(int stdNum) {
		return adminRepo.searchStudentInfo(stdNum);
	}
	
	
	// 관리자 학생정보 수정 대시보드 - 학생 정보 수정
	public int updateStudentInfo(MemberVO vo) {
		return adminRepo.updateStudentInfo(vo);
	}
	
	
	// 관리자 학생정보 수정 대시보드 - 학과 전체 조회(select)
	public List<MajorVO> getMajorList() {
		return adminRepo.getMajorList();
	}
	
	
	// 관리자 승인관리 대시보드 - 출석 인정 대기목록
	public List<HashMap> getAllowAttendanceList() {
		return adminRepo.getAllowAttendanceList();
	}
	
	// 관리자 승인관리 대시보드 - 출결 승인 처리
	public int updateAttendanceY(int member_number, String attend_date) {
		return adminRepo.updateAttendanceY(member_number, attend_date);
	}
	
	// 관리자 승인관리 대시보드 - 출결 반려 처리
	public int updateAttendanceR(int member_number, String attend_date) {
		return adminRepo.updateAttendanceR(member_number, attend_date);
	}
	
	
	// 관리자 개설강의 관리 대시보드 - 학기 선택지 가져오기
	public List<HashMap> getSemesterOption() {
		return adminRepo.getSemesterOption();
	}
	
	// 관리자 개설강의 관리 대시보드 - 전체, 전공, 교양 강의 수 조회
	public HashMap getTotalCourseBySemester(String semester) {
		return adminRepo.getTotalCourseBySemester(semester);
	}
	
	// 관리자 개설강의 관리 대시보드 - 학기별 개설강의 전체 조회
	public List<HashMap> getCourseListBySemesterPaging(HashMap searchParams) {
		return adminRepo.getCourseListBySemesterPaging(searchParams);
	}
	
	// 관리자 개설강의 관리 대시보드 - 개설강의 전체 개수(검색 결과 포함)
	public int getCourseListCount(HashMap searchParams) {
		return adminRepo.getCourseListCount(searchParams);
	}
	
	// 관리자 개설강의 관리 대시보드 - 학과 선택에 따른 교수 선택지 조회
	public List<MemberVO> searchProfByMajorId(String major_id) {
		return adminRepo.searchProfByMajorId(major_id);
	}
	
	// 관리자 개설강의 관리 대시보드 - 강의 코드가 course 테이블에 존재하는지 조회
	public CourseVO checkCourseId(CourseVO vo) {
		return adminRepo.checkCourseId(vo);
	}
	
	// 강의코드 존재할 경우 open_course 테이블에만 insert
	public int insertOpenCourse(Open_courseVO vo) {
		return adminRepo.insertOpenCourse(vo);
	}
	
	// 새로운 강의코드일 경우 course 에도 insert
	public int insertCourse(CourseVO vo) {
		return adminRepo.insertCourse(vo);
	}
	
	
	// 관리자 통계 대시보드 - 학과별 학생 총 수
	public List<HashMap> getMajorTotalStudent() {
		return adminRepo.getMajorTotalStudent();
	}
	
	// 관리자 통계 대시보드 - 학기별 강의 총 수
	public List<HashMap> getSemestarTotalCourse() {
		return adminRepo.getSemestarTotalCourse();
	}
	
	// 관리자 통계 대시보드 - 전공별 학생 평균 성적
	public List<HashMap> getMajorGradeScoreAvg() {
		return adminRepo.getMajorGradeScoreAvg();
	}
	

}
