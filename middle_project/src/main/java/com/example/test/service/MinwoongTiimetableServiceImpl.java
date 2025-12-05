package com.example.test.service;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.test.repository.MinwoongTimetableRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MinwoongTiimetableServiceImpl implements MinwoongTimetableService {
	@Autowired
	private MinwoongTimetableRepository timetableRepo;
	
	@Override
	public List<HashMap> selectCourseList() {
		return timetableRepo.selectCourseList();
	}
	@Override
	public List<HashMap> selectCourseList(HashMap hm) {
		return timetableRepo.selectCourseList(hm);
	}
	

}
