package com.example.soomin.domain;

import java.sql.Date;

import lombok.Data;

@Data
public class AttendanceVO {
	// 출석내용
	private Integer memberNumber;
	private String openId;
	private String courseName;
	private Integer openTotalDays;
	private Integer lateCount;
	private Integer absenceCount;

	// 출석일 상세 내역
	private Date attendDate;
	private String attendCondition;

	// 증빙서류제출
	private Integer attendId;
	private Integer enrollId;
	private String attendAccept;
	private String attendFileReason;
	
	private String memberName; //학생이름
<<<<<<< HEAD
	private String professorName; //교수이름
=======
>>>>>>> chattingTest2
}
