package com.example.hyeyoon.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor  // 생성자 (@Data 에 포함 안됨)
public class Open_courseVO {
	private int open_id; // 시퀀스
	private String course_id; // 강의 코드
	private int member_number; // 담당교수 코드
	private String open_semester; // 개설 학기
	private String open_date;  // 첫수업 날짜
	private String open_time;  // 강의 시간
	private String open_classroom; // 강의실
	private int open_total_days;  // 총 수업일
	private int open_total_student; // 수강 정원
}
