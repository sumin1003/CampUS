package com.example.minwoong.service;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.minwoong.repository.MinwoongCoursesRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MinwoongCoursesServiceImpl implements MinwoongCoursesService {
	 
	@Autowired
	private MinwoongCoursesRepository repo;

	@Override
	public List<HashMap> getCoursesList() {
		List<HashMap> cList = repo.getCoursesList();
		//log.info("[[[[[[[[[[[[[[[[[강의 목록 조회 List : "+cList.toString());
		return cList;
	}
	
	public List<HashMap> getCoursesList(HashMap hm) {
		return repo.getCoursesList(hm);
	}

	@Override
	public List<HashMap> getCoursesList(Integer startRowNum, Integer endRowNum) {
		return repo.getCoursesList(startRowNum, endRowNum);
	}

	@Override
	public List<HashMap> getCoursesList(Integer startRowNum, Integer endRowNum, HashMap hm) {
		return repo.getCoursesList(startRowNum, endRowNum, hm);
	}
}
