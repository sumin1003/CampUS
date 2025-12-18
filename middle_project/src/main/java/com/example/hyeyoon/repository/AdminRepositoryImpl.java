package com.example.hyeyoon.repository;

import java.util.HashMap;
import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.hyeyoon.domain.AdminVO;
import com.example.hyeyoon.domain.CourseVO;
import com.example.hyeyoon.domain.MajorVO;
import com.example.hyeyoon.domain.MemberVO;
import com.example.hyeyoon.domain.Open_courseVO;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Repository
public class AdminRepositoryImpl implements AdminRepository{
	
	@Autowired
	private SqlSessionTemplate sess;   // 매퍼 연결용 객체 생성

	
	// 관리자 로그인 확인 함수
	@Override
	public int adminLogin(AdminVO vo) {

		int result = sess.selectOne("mappers.hyeyoonMapper.AdminMapper.adminLogin", vo);
		
		log.info("[AdminRepositoryImpl - adminLogin() 호출 : "+result);
		sess.close();
		return result;
	}
	
	
	// 관리자 대시보드 - 전체 학생 수
	public int getTotalStudent() {
		
		int result = sess.selectOne("mappers.hyeyoonMapper.AdminMapper.getTotalStudent");
		
		return result;
	}
	
	// 관리자 대시보드 - 전체 개설 강의 수 (해당 학기)
	public int getTotalCourse(String semester) {
		
		int result = sess.selectOne("mappers.hyeyoonMapper.AdminMapper.getTotalCourse", semester);
		
		return result;
	}
	
	
	// 관리자 승인 관리 대시보드 - 출석인정 승인 대기목록
	public List<HashMap> getAllowAttendanceList() {
		
		List<HashMap> result = sess.selectList("mappers.hyeyoonMapper.AdminMapper.getAllowAttendanceList");
		
		log.info("AdminRepositoryImpl - getAllowAttendanceList() 호출 : "+result.toString());
		
		return result;
	}
	
	// 관리자 승인관리 대시보드 - 출결 승인처리
	public int updateAttendanceY(int member_number, String attend_date) {
		
		HashMap attendInfo = new HashMap();
		attendInfo.put("member_number", member_number);
		attendInfo.put("attend_date", attend_date);
		
		int result = sess.update("mappers.hyeyoonMapper.AdminMapper.updateAttendanceY", attendInfo);

		log.info("AdminRepositoryImpl - updateAttendanceY() 호출 : "+result);
		
		return result;
	}
	
	// 관리자 승인관리 대시보드 - 출결 반려처리
	public int updateAttendanceR(int member_number, String attend_date) {
		
		HashMap attendInfo = new HashMap();
		attendInfo.put("member_number", member_number);
		attendInfo.put("attend_date", attend_date);
		
		int result = sess.update("mappers.hyeyoonMapper.AdminMapper.updateAttendanceR", attendInfo);
		
		log.info("AdminRepositoryImpl - updateAttendanceY() 호출 : "+result);
		
		return result;
	}
	
	
	// 관리자 학생정보 수정 대시보드 - 학생 조회
	public MemberVO searchStudentInfo(int stdNum) {
		
		MemberVO result = sess.selectOne("mappers.hyeyoonMapper.AdminMapper.searchStudentInfo", stdNum);
		
		//log.info("AdminRepositoryImpl - searchStudentInfo() 호출 : "+result.toString());
		
		return result;
		
	}
	
	
	// 관리자 학생정보 수정 대시보드 - 학생 정보 수정
	public int updateStudentInfo(MemberVO vo) {
		int result = sess.update("mappers.hyeyoonMapper.AdminMapper.updateStudentInfo", vo);
		
		return result;
	}
	
	
	// 관리자 학생정보 수정 대시보드 - 학과 전체 조회
	public List<MajorVO> getMajorList() {
		
		List<MajorVO> result = sess.selectList("mappers.hyeyoonMapper.AdminMapper.getMajorList");
		
		return result;
		
	}
	
	
	// 관리자 개설강의 관리 - 학기 선택지 옵션 가져오기
	public List<HashMap> getSemesterOption() {
		List<HashMap> result = sess.selectList("mappers.hyeyoonMapper.AdminMapper.getSemesterOption");
		
		return result;
	}
	
	// 관리자 개설강의 관리 - 전체, 전공, 교양 강의 수 조회
	public HashMap getTotalCourseBySemester(String semester) {
		HashMap result = sess.selectOne("mappers.hyeyoonMapper.AdminMapper.getTotalCourseBySemester", semester);
		
		return result;
	}
	
	// 관리자 개설강의 관리 - 학기별 개설강의 전체 조회
	public List<HashMap> getCourseListBySemesterPaging(HashMap searchParams) {
		List<HashMap> result = sess.selectList("mappers.hyeyoonMapper.AdminMapper.getCourseListBySemesterPaging", searchParams);
	
		return result;
	}
	
	// 관리자 개설강의 관리 - 전체 개설강의 개수 (검색 결과 포함)
	public int getCourseListCount(HashMap searchParams) {
		int result = sess.selectOne("mappers.hyeyoonMapper.AdminMapper.getCourseListCount", searchParams);
		
		return result;
	}
	
	// 관리자 개설강의 관리 - 학과 선택에 따른 교수 선택지 조회
	public List<MemberVO> searchProfByMajorId(String major_id) {
		List<MemberVO> result = sess.selectList("mappers.hyeyoonMapper.AdminMapper.searchProfByMajorId", major_id);
		
		return result;
	}
	
	
	// 관리자 개설강의 관리 - 강의코드가 존재하는지 조회
	public CourseVO checkCourseId(CourseVO vo) {
		CourseVO result = sess.selectOne("mappers.hyeyoonMapper.AdminMapper.checkCourseId", vo);
		
		return result;
	}
	
	// 관리자 개설강의 관리 - 강의코드 존재하면 open_course 테이블에 insert
	public int insertOpenCourse(Open_courseVO vo) {
		int result = sess.insert("mappers.hyeyoonMapper.AdminMapper.insertOpenCourse", vo);
		
		return result;
	}
	
	// 관리자 개설강의 관리 - 새로운 강의코드일 경우 course 테이블에도 insert
	public int insertCourse(CourseVO vo) {
		int result = sess.insert("mappers.hyeyoonMapper.AdminMapper.insertCourse", vo);
		
		return result;
	}
	
	
	
	// 관리자 통계 대시보드 - 학과별 학생 총 수
	public List<HashMap> getMajorTotalStudent() {
		
		List<HashMap> result = sess.selectList("mappers.hyeyoonMapper.AdminMapper.getMajorTotalStudent");
		
//		log.info("AdminRepositoryImpl - getMajorTotalStudent() 호출 : "+result.toString());
		
		return result;
	}
	
	// 관리자 통계 대시보드 - 학기별 강의 총 수
	public List<HashMap> getSemestarTotalCourse() {

		List<HashMap> result = sess.selectList("mappers.hyeyoonMapper.AdminMapper.getSemestarTotalCourse");
		
		log.info("AdminRepositoryImpl - getSemestarTotalCourse() 호출 : "+result.toString());
		
		return result;	
	}
	
	
	// 관리자 통계 대시보드 - 전공, 학년별 평균 성적
	public List<HashMap> getMajorGradeScoreAvg() {
		
		List<HashMap> result = sess.selectList("mappers.hyeyoonMapper.AdminMapper.getMajorGradeScoreAvg");
		
		log.info("AdminRepositoryImpl - getMajorGradeScoreAvg() 호출 : "+result.toString());
		
		return result;
		
	}
}
