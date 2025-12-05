package com.example.test.repository;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.test.domain.ProfessorDashboardVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class ProfessorDashboardRepositoryImpl implements ProfessorDashboardRepository{

	@Autowired
	private SqlSessionTemplate sess;
	
	//교수대시보드 헤더
	public List<ProfessorDashboardVO> ProfDashboardList(long member_number) {
		List<ProfessorDashboardVO> result = sess.selectList("com.example.joohyun.repository.ProfessorDashboardRepository.ProfDashboardList",member_number);
		log.info("[ProfessorDashboardRepositoryImpl -ProfDashboardList] 요청"+result);
		return result;
	}
	
	//담당강의
	public List<ProfessorDashboardVO> AssignedCoursesList(long member_number) {
		List<ProfessorDashboardVO> result = sess.selectList("com.example.joohyun.repository.ProfessorDashboardRepository.AssignedCoursesList",member_number);
		return result;
	}
	
	//출석체크학생리스트
	public List<ProfessorDashboardVO> studentsList(long openId) {
		List<ProfessorDashboardVO> result = sess.selectList("", openId);
		return result;
	}
}
