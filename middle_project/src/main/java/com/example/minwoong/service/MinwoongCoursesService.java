package com.example.minwoong.service;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

public interface MinwoongCoursesService {
	List<HashMap> selectCourses(HashMap hm);
	Integer paging(HashMap hm);
	TreeMap<String,String> selectSemesters();
}
