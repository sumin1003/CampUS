package com.example.soomin.domain;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class ProfAttendCheckListWrapper {
	
	//출석 확인 및 관리와 관련된 담은 데이터 
	private List<ProfessorDashboardVO> attendanceDataList = new ArrayList<>();
	//성적 입력 및 조회와 관련된 담은 데이터
	private List<ProfessorDashboardVO> scoreList = new ArrayList<>();
}

