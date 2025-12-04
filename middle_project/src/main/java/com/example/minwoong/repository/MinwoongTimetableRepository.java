package com.example.minwoong.repository;

import java.util.HashMap;
import java.util.List;

import com.example.minwoong.domain.MinwoongEnrollVO;

public interface MinwoongTimetableRepository {
	List<HashMap> selectMajor();
	List<HashMap> selectCourseList();
	List<HashMap> selectCourseList(HashMap hm);
}
