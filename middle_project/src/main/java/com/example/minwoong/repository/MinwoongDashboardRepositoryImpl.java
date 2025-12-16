package com.example.minwoong.repository;

import java.util.HashMap;
import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class MinwoongDashboardRepositoryImpl implements MinwoongDashboardRepository {
	@Autowired
	private SqlSessionTemplate sess;

	@Override
	public List<HashMap> selectEnrollment(HashMap hm) {
		List<HashMap> eList = sess.selectList("mappers.minwoongMapper.StudentDashBoardMapper.selectEnrollment", hm);
		return eList;
	}
	
	public List<HashMap> selectMostViewedPost() {
		List<HashMap> pList = sess.selectList("mappers.minwoongMapper.StudentDashBoardMapper.selectMostViewedPost");
		return pList;
	}

	

}
