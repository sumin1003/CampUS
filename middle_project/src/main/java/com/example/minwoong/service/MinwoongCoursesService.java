package com.example.minwoong.service;

import java.util.HashMap;
import java.util.List;

public interface MinwoongCoursesService {
	List<HashMap> getCoursesList ();
	List<HashMap> getCoursesList (HashMap hm);
	List<HashMap> getCoursesList (Integer startRowNum, Integer endRowNum);
	List<HashMap> getCoursesList (Integer startRowNum, Integer endRowNum, HashMap hm);
	
}
