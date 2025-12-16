package com.example.minwoong.repository;

import java.util.HashMap;
import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class MinwoongCoursesRepositoryImpl implements MinwoongCoursesRepository {
	@Autowired
	private SqlSessionTemplate sess;

	@Override
	public List<HashMap> selectCourses(HashMap hm) {
		List<HashMap> cList = sess.selectList("mappers.minwoongMapper.CoursesMapper.selectCourses", hm);
		//log.info(cList.toString());
		//log.info(""+cList.size());
		return cList;
	}

	@Override
	public Integer paging(HashMap hm) {
		List<HashMap> cList =  sess.selectList("mappers.minwoongMapper.CoursesMapper.selectCourses", hm);
		Integer listSize = cList.size();
		log.info("조회된 강의 목록 수 : "+listSize);
		return listSize;
	}

	@Override
	public List<String> selectSemesters() {
		List<String> sList = sess.selectList("mappers.minwoongMapper.CoursesMapper.selectSemesters");
		return sList;
	}

}
