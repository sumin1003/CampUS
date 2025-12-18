package com.example.minwoong.domain;

import lombok.Data;

@Data
public class MinwoongEnrollVO {
	private Integer enroll_id;
	private Integer member_number;
	private Integer open_id;
	private Integer enroll_final_test;
	private Integer enroll_mid_test;
	private Integer enroll_task;
	private String enroll_grade;
}
