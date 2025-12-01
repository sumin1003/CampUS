package com.example.minwoong.service;

import java.util.ArrayList;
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
		return graduationRepo.getStudentCredit(studentID);
	}

	@Override
	public double getStudentGPA(Integer studentID) {
		List<MinwoongEnrollVO> eList = graduationRepo.getStudentGPA(studentID);
		int studentEnrollCnt = eList.size();
		double studentTotalGPA = 0;
		
		// 각 수강별 학점 숫자로 바꾸기  
		for (MinwoongEnrollVO vo : eList) {
			switch(vo.getEnroll_grade()) {
				case "A+" : studentTotalGPA += 4.5; break;
				case "A0" : studentTotalGPA += 4.0; break;
				case "B+" : studentTotalGPA += 3.5; break;
				case "B0" : studentTotalGPA += 3.0; break;
				case "C+" : studentTotalGPA += 2.5; break;
				case "C0" : studentTotalGPA += 2.0; break;
				case "D+" : studentTotalGPA += 1.5; break;
				case "D0" : studentTotalGPA += 1.0; break;
				case "F"  : studentTotalGPA += 0.0; break;
			};			
		}
		
		double studentAvgGPA = studentTotalGPA / studentEnrollCnt;
		
		return studentAvgGPA;
	}

	@Override
	public Map<String, List<HashMap>> getStudentEnrollment(Integer studentID) {
		//학생의 수강 리스트 가져오기 (회원, 수강, 개설내역, 강의 4개 테이블 Join)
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
		
		//log.info(semesterMap.toString());
		return semesterMap;
	}

	@Override
	public void getSemesterGPA(Map<String, List<HashMap>> semesterMap) {
		
	}
}
