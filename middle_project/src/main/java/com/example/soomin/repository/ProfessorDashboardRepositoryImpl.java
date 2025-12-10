package com.example.soomin.repository;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.soomin.domain.ProfessorDashboardVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class ProfessorDashboardRepositoryImpl implements ProfessorDashboardRepository{

	@Autowired
	private SqlSessionTemplate sess;
	
	//교수대시보드 헤더
	public List<ProfessorDashboardVO> ProfDashboardList(Integer member_number) {
		List<ProfessorDashboardVO> result = sess.selectList("com.example.soomin.repository.ProfessorDashboardRepository.ProfDashboardList",member_number);
		log.info("[ProfessorDashboardRepositoryImpl -ProfDashboardList] 요청"+result);
		return result;
	}

	public List<ProfessorDashboardVO> AssignedCoursesList(Integer member_number) {

		List<ProfessorDashboardVO> result = sess.selectList(
		"com.example.soomin.repository.ProfessorDashboardRepository.AssignedCoursesList",member_number);
		log.info("[ProfessorDashboardRepositoryImpl -AssignedCoursesList] 요청 - 강좌 수: "+result.size());
		return result;
	}
	
	//출석체크학생리스트
	public List<ProfessorDashboardVO> studentsList(Integer openId) {
		List<ProfessorDashboardVO> result =sess.selectList("com.example.soomin.repository.ProfessorDashboardRepository.studentsList", openId);
		log.info("[ProfessorDashboardRepositoryImpl -studentsList] 요청"+result);
		return result;
	
	}

	// 출석체크한 학생 리스트 저장
	public Integer saveAttendance (List<ProfessorDashboardVO> attendanceList) {
		int totalRows = 0;
        
        // List를 순회하며 각 항목을 단일 INSERT 문으로 실행
        for (ProfessorDashboardVO vo : attendanceList) {
            // vo는 단일 ProfessorDashboardVO 객체
            totalRows += sess.insert("com.example.soomin.repository.ProfessorDashboardRepository.saveAttendance", vo);
        }
        
        // 반환 값은 삽입된 총 행의 수
        return totalRows;
	}
	
	//성적관리 탭 학생 성적리스트 저장(학점변경)
	public Integer saveScoreList (ProfessorDashboardVO vo) {
		return sess.update("com.example.soomin.repository.ProfessorDashboardRepository.saveScoreList",vo);
	}
	//출석관리 탭 'WP' 내역 가져오기
	public List<ProfessorDashboardVO> attendStudentList(Integer member_number) {
		List<ProfessorDashboardVO> result = sess.selectList("com.example.soomin.repository.ProfessorDashboardRepository.attendStuList",member_number);
		log.info("[ProfessorDashboardRepositoryImpl -ProfDashboardList] 요청"+result);
		return result;
	}
}