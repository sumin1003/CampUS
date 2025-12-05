package com.example.test.repository;

import java.util.HashMap;
import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class MinwoongTimetableRepositoryImpl implements MinwoongTimetableRepository {
	@Autowired
	private SqlSessionTemplate sess;

	@Override
	public List<HashMap> selectCourseList() {
		List<HashMap> cList = sess.selectList("mappers.minwoongMapper.TimetableMapper.selectCourseList");
		return cList;
	}

	@Override
	public List<HashMap> selectCourseList(HashMap hm) {
		List<HashMap> cList = sess.selectList("mappers.minwoongMapper.TimetableMapper.selectCourseList", hm);
		return cList;
	}

}
