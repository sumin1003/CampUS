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

}
