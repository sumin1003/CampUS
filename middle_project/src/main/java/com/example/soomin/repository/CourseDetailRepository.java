package com.example.soomin.repository;

import java.util.List;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.soomin.domain.CourseDetailVO;

import jakarta.servlet.http.HttpSession;

public interface CourseDetailRepository {

	//강의상세보기 
	public CourseDetailVO showCourseDetail(Integer openId);
		
	//강의상세보기에 강의평	
	public List<CourseDetailVO> enrollmentReviewList(Integer openId);
	
	//강의평작성 저장
	public void enrollReviewSave(CourseDetailVO vo);
	
	//EnrollId
	public Integer getReviewEnrollId(Integer openId, Integer memberNumber);

}
