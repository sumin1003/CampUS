package com.example.soomin.domain;

import lombok.Data;

@Data
public class ProfessorDashboardVO {

	//대시보드 상위
	private Integer totalCourses; //담당강의
	private Integer totalStudents; //수강학생
	private Integer totalAdvisees; //지도학생
	private String openSemester;
	
	//담당 강의탭
	private Integer openId;
	private String courseId;
	private String courseName;
	private String majorCore; //전공/교양
	private String openDate;
	private String openTime;
	private Integer enrolledCount; //수강인원
	
	//출석관리 탭
	private Integer attendId;
	private String memberNumber; //학번 및 교수번호
	private String memberName;
	//private String courseName;
	private String attendDate;
	private String attendCondition;
	private String attendReason;
	private String fileOriginName;
	private String attendAccept;
	private String majorName;
	
	//성적관리 탭
	private Integer enrollId;
	private Integer midTest;
	private Integer finalTest;
	private Integer task;
	private Integer totalScore; //계산
	private String enrollGrade;
	
	
	//지도학생 관리 탭
	private String memberAY;
	private Integer memberCredit;
	private String memberEmail;
	private String memberPhone;
	private String currentYear;
	private String memberCondition;
<<<<<<< HEAD
	private String totalGradePoint;
=======
>>>>>>> chattingTest2
}
