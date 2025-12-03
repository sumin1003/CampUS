package com.example.minwoong.service;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.minwoong.domain.MinwoongEnrollVO;
import com.example.minwoong.repository.MinwoongGraduationRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MinwoongGraduationServiceImpl implements MinwoongGraduationService {
	@Autowired
	private MinwoongGraduationRepository graduationRepo;

	@Override
	public int getStudentCredit(Integer studentID) {
		List<HashMap> eList = graduationRepo.getStudentCredit(studentID);
		int studentTotalCredit = 0;
		for (HashMap hm : eList) {
			double gpaPerEnroll = switchGradeToGPA((String) hm.get("ENROLL_GRADE"));
			int creditPerEnroll = Integer.valueOf(hm.get("COURSE_CREDIT").toString());
			studentTotalCredit += creditPerEnroll;
		}
		return studentTotalCredit;
	}

	@Override
	public double getStudentGPA(Integer studentID) {
		List<HashMap> eList = graduationRepo.getStudentGPA(studentID);
		int studentTotalCredit = 0;
		double studentTotalGPA = 0;
		// 각 수강별 학점 숫자로 바꾸기
		for (HashMap hm : eList) {
			double gpaPerEnroll = switchGradeToGPA((String) hm.get("ENROLL_GRADE"));
			int creditPerEnroll = Integer.valueOf(hm.get("COURSE_CREDIT").toString());
			studentTotalGPA += creditPerEnroll*gpaPerEnroll;
			studentTotalCredit += creditPerEnroll;
		}
		return studentTotalGPA/studentTotalCredit;
	}

	@Override
	public Map<String, List<HashMap>> getStudentEnrollment(Integer studentID) {
		// 학생의 수강 리스트 가져오기 (회원, 수강, 개설내역, 강의 4개 테이블 Join)
		List<HashMap> eList = graduationRepo.getStudentEnrollment(studentID);

		Map<String, List<HashMap>> semesterMap = new HashMap<>();

		for (HashMap hm : eList) {
			String semester = (String) hm.get("OPEN_SEMESTER");

			// 아직 학기 key 없으면 새 리스트 생성
			if (!semesterMap.containsKey(semester)) {
				semesterMap.put(semester, new ArrayList<>());
			}

			// 해당 학기 리스트에 현재 row 넣기
			semesterMap.get(semester).add(hm);

		}

		// log.info(semesterMap.toString());
		return semesterMap;
	}

	@Override
	public Map<String, String> getSemesterGPA(Map<String, List<HashMap>> semesterMap) {
		Map<String, String> semesterGpaMap = new HashMap<>();
		//학기별 GPA 계산하기
		for (String semester : semesterMap.keySet()) {
			double studentTotalGPA = 0;
			int studentTotalCredit = 0;
			log.info(semester);
			for (List<HashMap> list : semesterMap.values()) {
				for (HashMap hm : list) {
					if (semester.equals((String) hm.get("OPEN_SEMESTER"))) {
						String enrollGrade = (String) hm.get("ENROLL_GRADE");
						int creditPerEnroll = Integer.valueOf(hm.get("COURSE_CREDIT").toString());
						double gpaPerEnroll = switchGradeToGPA(enrollGrade);
						studentTotalGPA += gpaPerEnroll*creditPerEnroll;
						studentTotalCredit += creditPerEnroll;
						//log.info(""+studentTotalGPA);
						//log.info(""+studentTotalCredit);
					}
				}
			}
			double studentSemesterAvgGPA = studentTotalGPA/studentTotalCredit;
			DecimalFormat df = new DecimalFormat("#.##");
			String dfGPA = df.format(studentSemesterAvgGPA);
			log.info(""+studentSemesterAvgGPA);
			semesterGpaMap.put(semester, dfGPA);
			
		}
		log.info(semesterGpaMap.toString());
		return semesterGpaMap;
	}

	private double switchGradeToGPA(String grade) {
		double gpa;
		
	    switch (grade) {
	        case "A+": gpa = 4.5; break;
	        case "A0": gpa = 4.0; break;
	        case "B+": gpa = 3.5; break;
	        case "B0": gpa = 3.0; break;
	        case "C+": gpa = 2.5; break;
	        case "C0": gpa = 2.0; break;
	        case "D+": gpa = 1.5; break;
	        case "D0": gpa = 1.0; break;
	        case "F":  gpa = 0.0; break;
	        default:   gpa = 0.0;  // 예상 못 한 값 처리
	    }
	    return gpa;
	}
}
