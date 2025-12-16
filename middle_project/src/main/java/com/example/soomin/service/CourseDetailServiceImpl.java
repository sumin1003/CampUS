package com.example.soomin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
<<<<<<< HEAD
=======
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;
>>>>>>> chattingTest2

import com.example.soomin.domain.CourseDetailVO;
import com.example.soomin.repository.CourseDetailRepository;

@Service
public class CourseDetailServiceImpl implements CourseDetailService{
	
	@Autowired
	private CourseDetailRepository courseDetailRepository;
	
	//강의상세보기
	public CourseDetailVO showCourseDetail(Integer openId) {
		CourseDetailVO result = courseDetailRepository.showCourseDetail(openId);
		return result;
	}
	
	//강의상세보기에 강의평
	public List<CourseDetailVO> enrollmentReviewList(Integer openId) {
		List<CourseDetailVO> result = courseDetailRepository.enrollmentReviewList(openId);
		return result;
	}
	
	//강의평작성 저장
	public void enrollReviewSave(CourseDetailVO vo) {
		courseDetailRepository.enrollReviewSave(vo);
	}
	
	//EnrollId
	public Integer getReviewEnrollId(Integer openId, Integer memberNumber) {
		return courseDetailRepository.getReviewEnrollId(openId,memberNumber);
	}
}
