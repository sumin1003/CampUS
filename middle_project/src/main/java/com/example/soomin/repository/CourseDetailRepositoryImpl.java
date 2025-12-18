package com.example.soomin.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.soomin.domain.CourseDetailVO;

@Repository
public class CourseDetailRepositoryImpl implements CourseDetailRepository{
	
	@Autowired
	private SqlSessionTemplate sess;
	
	//강의상세보기 
	public CourseDetailVO showCourseDetail(Integer openId){
		CourseDetailVO result = sess.selectOne("com.example.soomin.repository.CourseDetailRepository.showCourseDetail",openId);
		return result;
	}
		
	//강의상세보기에 강의평	
	public List<CourseDetailVO> enrollmentReviewList(Integer openId){
		List<CourseDetailVO> enrollResult = sess.selectList("com.example.soomin.repository.CourseDetailRepository.enrollmentReview",openId);
		return enrollResult;
	}
	
	//강의평작성 저장
	public void enrollReviewSave(CourseDetailVO vo) {
		sess.insert("com.example.soomin.repository.CourseDetailRepository.enrollReviewSave", vo);
	}
	
	//EnrollId
	public Integer getReviewEnrollId(Integer openId, Integer memberNumber) {
		Map<String, Object> params = new HashMap<>();
        params.put("openId", openId);       
        params.put("memberNumber", memberNumber);
        Integer enrollId = sess.selectOne("com.example.soomin.repository.CourseDetailRepository.getEnrollIdForReview",params);
		return enrollId;
	}
}
