package com.example.minwoong.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface MinwoongTimetableService {
	List<HashMap> selectMajor();
	List<HashMap> selectCourseList();
	List<HashMap> selectCourseList(HashMap hm);
}
