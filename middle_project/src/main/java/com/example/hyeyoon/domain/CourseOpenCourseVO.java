package com.example.hyeyoon.domain;

import lombok.Data;


@Data
public class CourseOpenCourseVO {
	private String course_id; // 강의코드 - course, open_course
	
	private String major_id; // 학과코드 - course
	private String course_name; // 강의명 - course
	private String major_core; // 전공 or 교양 - course
	private int course_credit; // 학과 이수학점 - course
	
	private int member_number; // 학번 - open_course
	private String open_semester; // 개설학기 - open_course
	private String open_date; // 첫수업 날짜 - open_course
	private String open_time; // 개설 시간 - open_course
	private String open_classroom; // 강의실 - open_course
	private int open_total_days; // 총 수업 일수 - open_course
	private int open_total_student; // 수강학생 정원 - open_course
	
	// 새로운 강의 추가에서 사용 - courseVO 생성 후 리턴
	public CourseVO getCourseVO() {
		CourseVO cVO = new CourseVO(course_id, major_id, course_name, course_credit, major_core);
		
		return cVO;
	}
	
	// 새로운 강의 추가에서 사용 - open_courseVO 생성 후 리턴
	public Open_courseVO getOpen_courseVO() {
		Open_courseVO opVO = new Open_courseVO(0, course_id, member_number, open_semester, 
												open_date, open_time, open_classroom, 
												open_total_days, open_total_student);
		
		return opVO;
	}
}
