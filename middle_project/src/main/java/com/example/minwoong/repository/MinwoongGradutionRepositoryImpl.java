package com.example.minwoong.repository;

import java.util.HashMap;
import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.minwoong.domain.MinwoongEnrollVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class MinwoongGradutionRepositoryImpl implements MinwoongGraduationRepository{
	@Autowired
	private SqlSessionTemplate sess;
	
	@Override
	public int getStudentCredit(Integer studentID) {
		int studentCredit = sess.selectOne("mappers.minwoongMapper.GraduationMapper.getStudentCredit", studentID);
		return studentCredit;
	}

	
	@Override
	public List<MinwoongEnrollVO> getStudentGPA(Integer studentID) {
		//log.info("[[[[[[[[[[[[[[[[[[[[[[[Repo getstudentGPA : " + studentID);
		List<MinwoongEnrollVO> eList = sess.selectList("mappers.minwoongMapper.GraduationMapper.getStudentGPA", studentID);
		//log.info("============== 전체 row 수 = {}", eList.size());
		/*
		for (MinwoongEnrollVO vo : eList) {
			log.info("[[[[[[[[[[[[[Repo EnrollVO 값 확인하기 : "+vo.toString());
		}
		*/
		return eList;
	}
	
	@Override
	public List<HashMap> getStudentEnrollment(Integer studentID) {
		//log.info("[[[[[[[[[[[[[[[[[[[[[[[Repo getstudentEnrollment : " + studentID);
		List<HashMap> eList = sess.selectList("mappers.minwoongMapper.GraduationMapper.getStudentEnrollment", studentID);
		//log.info("============== 전체 row 수 = {}", eList.size());
		/*
		for (HashMap hm : eList) {
			log.info("[[[[[[[[[[[[[Repo EnrollVO 값 확인하기 : "+ hm.toString());
		}
		*/
		return eList;
	}
	
	
}
