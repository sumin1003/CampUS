package com.example.minwoong.repository;

import java.util.HashMap;
import java.util.List;

public interface MinwoongCoursesRepository {
	List<HashMap> getCoursesList ();
	List<HashMap> getCoursesList (HashMap hm);
	List<HashMap> getCoursesList (Integer startRowNum, Integer endRowNum);
	List<HashMap> getCoursesList (Integer startRowNum, Integer endRowNum, HashMap hm);
}
