package com.example.minwoong.repository;

import java.util.HashMap;
import java.util.List;

import com.example.minwoong.domain.MinwoongEnrollVO;

public interface MinwoongGraduationRepository {
	int getStudentCredit(Integer studentID);
	List<MinwoongEnrollVO> getStudentGPA(Integer studentID);
	List<HashMap> getStudentEnrollment(Integer studentID);
}
