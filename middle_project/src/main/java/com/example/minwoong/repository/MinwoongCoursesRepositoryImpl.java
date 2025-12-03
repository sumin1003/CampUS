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
	public List<HashMap> getCoursesList() {
		List<HashMap> cList = sess.selectList("mappers.minwoongMapper.CoursesMapper.getCoursesList");
		//log.info("[[[[[[[[[[[[[[[[[강의 목록 조회 List : "+cList.toString());
		return cList;
	}

	@Override
	public List<HashMap> getCoursesList(HashMap hm) {
		List<HashMap> cList = sess.selectList("mappers.minwoongMapper.CoursesMapper.getCoursesList", hm);
		//log.info("[[[[[[[[[[[[[[[searchKEy : "+cList);
		return cList;
	}

	@Override
	public List<HashMap> getCoursesList(Integer startRowNum, Integer endRowNum) {
		HashMap hm = new HashMap();
		hm.put("startRowNum", startRowNum);
		hm.put("endRowNum", endRowNum);
		//log.info(hm.toString());
		List<HashMap> cList = sess.selectList("mappers.minwoongMapper.CoursesMapper.getCoursesList", hm);
		//log.info(cList.toString());
		//log.info(""+cList.size());
		return cList;
	}

	@Override
	public List<HashMap> getCoursesList(Integer startRowNum, Integer endRowNum, HashMap hm) {
		hm.put("startRowNum", startRowNum);
		hm.put("endRowNum", endRowNum);
		List<HashMap> cList = sess.selectList("mappers.minwoongMapper.CoursesMapper.getCoursesList", hm);
		return cList;
	}
}
