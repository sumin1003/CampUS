package com.example.test.repository;

import java.util.HashMap;
import java.util.List;

public interface MinwoongTimetableRepository {
	List<HashMap> selectCourseList();
	List<HashMap> selectCourseList(HashMap hm);
}
