package com.example.soomin.service;
	
import java.util.List;

import com.example.soomin.domain.CourseDetailVO;

public interface CourseDetailService {

	//강의상세보기 
	public CourseDetailVO showCourseDetail(Integer openId);
		
	//강의상세보기에 강의평	
	public List<CourseDetailVO> enrollmentReviewList(Integer openId);
	
	//강의평작성 저장
	public void enrollReviewSave(CourseDetailVO vo);
	
	//EnrollId
	public Integer getReviewEnrollId(Integer openId, Integer memberNumber);

}
