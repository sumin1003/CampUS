package com.example.minwoong.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.minwoong.service.MinwoongGraduationService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class MinwoongGraduationController {
	@Autowired
	private MinwoongGraduationService graduationService;
	
	@RequestMapping("/graduation")
	public void graduation(Model m, HttpSession session) {
		Integer studentID = (Integer) session.getAttribute("studentID");
		//학생 Table에서 총 이수 학점 가져오기
		int studentCredit = graduationService.getStudentCredit(studentID);
		m.addAttribute("studentCredit", studentCredit);
		
		//학생의 GPA 가져오기
		double studentGPA = graduationService.getStudentGPA(studentID);
		m.addAttribute("studentGPA", studentGPA);
	}
}
