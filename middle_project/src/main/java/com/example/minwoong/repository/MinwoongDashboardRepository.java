package com.example.minwoong.repository;

import java.util.HashMap;
import java.util.List;

public interface MinwoongDashboardRepository {
	List<HashMap> selectEnrollment(HashMap hm);
	List<HashMap> selectMostViewedPost();
}
