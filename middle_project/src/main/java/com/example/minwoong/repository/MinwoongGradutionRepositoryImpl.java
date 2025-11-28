package com.example.minwoong.repository;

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
		int studentCredit = 65;
		//int studentCredit = sess.selectOne("mappers.minwoongMapper.GraduationMapper.getStudentCredit", studentID);
		//log.info("[[[[[[[[[[[[[[[[[[[Repo Credit 확인하기 : " + studentCredit);
		return studentCredit;
	}

	
	@Override
	public List<MinwoongEnrollVO> getStudentGPA(Integer studentID) {
		//List<MinwoongEnrollVO> eList = sess.selectList("mappers.minwoongMapper.GraduationMapper.getStudentGPA", studentID);
		
		//for (MinwoongEnrollVO vo : eList) {
			//log.info("[[[[[[[[[[[[[Repo EnrollVO 값 확인하기 : "+vo.toString());
		//}
		
		return null;
	}
	
}
