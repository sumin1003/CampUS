package com.example.test.controll;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.test.domain.TestMemberVO;
import com.example.test.domain.SessionMemberVO;
import com.example.test.service.LoginService;
import com.example.test.service.MinwoongGraduationService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class MinwoongGraduationController {
	@Autowired
	private MinwoongGraduationService graduationService;
	
	@Autowired
	private LoginService loginService;
	
	@RequestMapping("/graduation")
	public void graduation(Model m, HttpSession session) {
		
		//헤더 이름가져오기
		SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");			
		m.addAttribute("SESSION_MEMBER", sessionMember);
		TestMemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
		m.addAttribute("member_name", member.getMember_name());
		
		Integer studentID = 20210021;
		//Integer studentID = (Integer) session.getAttribute("member_number");
		
		//학생 Table에서 총 이수 학점 가져오기
		int studentCredit = graduationService.getStudentCredit(studentID);
		m.addAttribute("studentCredit", studentCredit);
		
		//학생의 GPA 가져오기
		double studentGPA = graduationService.getStudentGPA(studentID);
		m.addAttribute("studentGPA", studentGPA);
		
		//학기별 수강 과목 리스트 가져오기
		Map<String, List<HashMap>> semesterMap = graduationService.getStudentEnrollment(studentID);
		//log.info(semesterMap.toString());
		m.addAttribute("semesterMap", semesterMap);
		
		//학기별 수강 과목 리스트 기반 학기별 GPA계산
		Map<String, String> semesterGpaMap = graduationService.getSemesterGPA(semesterMap);
		m.addAttribute("semesterGpaMap", semesterGpaMap);
	}
}
