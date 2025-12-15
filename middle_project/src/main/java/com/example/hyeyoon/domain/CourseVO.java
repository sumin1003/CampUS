package com.example.hyeyoon.domain;

import lombok.Data;


@Data
public class CourseVO {
	private String course_id; // 강의코드
	private String major_id;  // 학과코드
	private String course_name; // 강의명
	private int course_credit;  // 이수학점
	private String major_core;  // 전공 or 교양
}
