package com.example.test.repository;

import java.util.List;

import com.example.test.domain.ProfessorDashboardVO;

public interface ProfessorDashboardRepository {
	
	//교수대시보드 헤더
	public List<ProfessorDashboardVO> ProfDashboardList(long member_number);
	
	//담당강의
	public List<ProfessorDashboardVO> AssignedCoursesList(long member_number);
	
	//출석체크학생리스트
	public List<ProfessorDashboardVO> studentsList(long openId);
}
