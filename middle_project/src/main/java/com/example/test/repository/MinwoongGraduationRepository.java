package com.example.test.repository;

import java.util.HashMap;
import java.util.List;

public interface MinwoongGraduationRepository {
	List<HashMap> getStudentCredit(Integer studentID);
	List<HashMap> getStudentGPA(Integer studentID);
	List<HashMap> getStudentEnrollment(Integer studentID);
}
