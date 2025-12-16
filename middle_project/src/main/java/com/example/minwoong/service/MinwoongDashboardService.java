package com.example.minwoong.service;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

public interface MinwoongDashboardService {
	List<HashMap> selectEnrollment (HashMap hm);
	List<HashMap> selectMostViewedPost();
	HashMap getStudentMajorCredit(Integer memberNumber);
}
