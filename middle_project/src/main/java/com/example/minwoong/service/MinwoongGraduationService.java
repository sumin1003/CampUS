package com.example.minwoong.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface MinwoongGraduationService {
	int getStudentCredit(Integer studentID);
	double getStudentGPA(Integer studentID);
	Map<String, List<HashMap>> getStudentEnrollment(Integer studentID);
	Map<String, String> getSemesterGPA(Map<String, List<HashMap>> semesterMap);
}
