package com.example.minwoong.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.minwoong.domain.MinwoongEnrollVO;
import com.example.minwoong.repository.MinwoongGraduationRepository;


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
		return 4.1;
	}
	
	
}
