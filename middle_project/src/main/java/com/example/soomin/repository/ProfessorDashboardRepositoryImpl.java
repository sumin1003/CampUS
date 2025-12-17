package com.example.soomin.repository;
	
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
	public List<ProfessorDashboardVO> ProfDashboardList(Integer memberNumber) {
		List<ProfessorDashboardVO> result = sess.selectList("com.example.soomin.repository.ProfessorDashboardRepository.ProfDashboardList",memberNumber);
		log.info("[ProfessorDashboardRepositoryImpl -ProfDashboardList] 요청"+result);
		return result;
	}

	public List<ProfessorDashboardVO> AssignedCoursesList(Integer memberNumber) {

		List<ProfessorDashboardVO> result = sess.selectList(
		"com.example.soomin.repository.ProfessorDashboardRepository.AssignedCoursesList",memberNumber);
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
            // vo는 단일 ProfessorDashboardVO 객체입니다.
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
	public List<ProfessorDashboardVO> attendStudentList(Integer memberNumber) {
		List<ProfessorDashboardVO> result = sess.selectList("com.example.soomin.repository.ProfessorDashboardRepository.attendStuList",memberNumber);
		log.info("[ProfessorDashboardRepositoryImpl -ProfDashboardList] 요청"+result);
		return result;
	}
	
	//출석관리 출석 증빙서류 처리(출석처리 및 반려)
	public String attendAccept(Integer attendId, String attendAccept) {
		//전달할 파라미터를 Map으로 구성
		Map<String, Object> map = new HashMap<>();
		map.put("attendId", attendId);
		map.put("attendAccept", attendAccept);
		//sess.update()의 반환 값을 int 변수에 저장
		int update = sess.update("com.example.soomin.repository.ProfessorDashboardRepository.attendAccept",map);
		String result;
		if(update==1) {
			result ="SUCCESS";
		} else {
			result = "FAIL";
		}
		return result;
	}
	
	//지도학생 목록 리스트
	public List<ProfessorDashboardVO> mentorStuList(Integer memberNumber) {
		List<ProfessorDashboardVO> result = sess.selectList("com.example.soomin.repository.ProfessorDashboardRepository.mentorStuList",memberNumber);
		return result;
	}
	
	//지도학생 목록 총점리스트
	public List<ProfessorDashboardVO> enrollGradeList(Integer memberNumber) {
		List<ProfessorDashboardVO> result = sess.selectList("com.example.soomin.repository.ProfessorDashboardRepository.enrollGradeList",memberNumber);
		return result;
	}


}