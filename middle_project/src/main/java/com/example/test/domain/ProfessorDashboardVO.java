package com.example.test.domain;

import lombok.Data;

@Data
public class ProfessorDashboardVO {

	//대시보드 상위
	private Integer totalCourses; //담당강의
	private Integer totalStudents; //수강학생
	private Integer totalAdvisees; //지도학생
	
	//담당 강의탭
	private Integer openId;
	private String courseId;
	private String courseName;
	private String majorCore; //전공/교양
	private String openTime;
	private Integer enrolledCount; //수강인원
	
	//출석관리 탭
	private Integer attendId;
	private String studentNumber; //MEMBER-MEMBER_ID (학번)
	private String studentName;
	//private String courseName;
	private String attendDate;
	private String attedCondition;
	private String attedReason;
	private String fileOriginName;
	
	
	//성적관리 탭
	private Integer enrollId;
	private Integer midTest;
	private Integer finalTest;
	private Integer task;
	private Integer toralScore; //계산
	
	
	//지도학생 관리 탭
	
	
}
