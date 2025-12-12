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
	public List<HashMap> selectCourses(HashMap hm) {
		return repo.selectCourses(hm);
	}

	@Override
	public Integer paging(HashMap hm) {
		Integer listSize = repo.paging(hm);
		Integer pageNum = (listSize + 11) / 12;

		log.info("페이지 수 : " +pageNum);
		return pageNum;
	}

	@Override
	public HashMap selectSemesters() {
		List<String> sList = repo.selectSemesters();
		HashMap hm = new HashMap();
		for (int i=0 ; i<sList.size() ; i++) {
			String[] semesterParts = sList.get(i).split("-");
			String semesterFull = semesterParts[0] +"년 " + semesterParts[1] + "학기";
			hm.put(sList.get(i), semesterFull);
		}
		
		
		return hm;
	}

}
