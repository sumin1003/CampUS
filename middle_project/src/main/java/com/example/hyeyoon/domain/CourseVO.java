package com.example.hyeyoon.domain;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor   // 기본생성자
@AllArgsConstructor  // setter 생성자 (@Data 에 포함 안됨)
public class CourseVO {
	private String course_id; // 강의코드
	private String major_id;  // 학과코드
	private String course_name; // 강의명
	private int course_credit;  // 이수학점
	private String major_core;  // 전공 or 교양
}
