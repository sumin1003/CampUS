package com.example.test.service;

import java.util.HashMap;
import java.util.List;

public interface MinwoongTimetableService {
	List<HashMap> selectCourseList();
	List<HashMap> selectCourseList(HashMap hm);
}
