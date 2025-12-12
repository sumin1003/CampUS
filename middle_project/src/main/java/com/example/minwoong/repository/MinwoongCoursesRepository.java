package com.example.minwoong.repository;

import java.util.HashMap;
import java.util.List;

public interface MinwoongCoursesRepository {
	List<HashMap> selectCourses(HashMap hm);
	Integer paging(HashMap hm);
	List<String> selectSemesters();
}
