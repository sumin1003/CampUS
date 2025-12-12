package com.example.minwoong.service;

import java.util.HashMap;
import java.util.List;

public interface MinwoongCoursesService {
	List<HashMap> selectCourses(HashMap hm);
	Integer paging(HashMap hm);
	HashMap selectSemesters();
}
