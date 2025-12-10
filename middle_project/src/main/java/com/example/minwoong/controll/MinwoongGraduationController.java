package com.example.minwoong.controll;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;
import com.example.minwoong.service.MinwoongGraduationService;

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
	public String graduation(Model m, HttpSession session) {
		// session.setAttribute("MEMBER_NUMBER", 20220021);
		Integer studentID = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (studentID == null) {
			return "redirect:/login";
		}

		// 2. 세션에서 가져온 회원 번호로 DB에서 MemberVO 객체를 조회합니다.
		MemberVO member = loginService.getMemberByMemberNumber(studentID);

		if (member == null) {
			return "redirect:/login";
		}

		// 3. 공통 정보 모델에 추가
		m.addAttribute("MEMBER_NUMBER", member.getMember_number());
		m.addAttribute("member_name", member.getMember_name());
		m.addAttribute("member_phone", member.getMember_phone());
		m.addAttribute("member_email", member.getMember_email());
		m.addAttribute("member_password", member.getMember_password());
		m.addAttribute("major_id", member.getMajor_id());
		m.addAttribute("member_ay", member.getMember_ay());

		// 학생 Table에서 총 이수 학점 가져오기
		int studentCredit = graduationService.getStudentCredit(studentID);
		m.addAttribute("studentCredit", studentCredit);

		// 학생의 GPA 가져오기
		double studentGPA = graduationService.getStudentGPA(studentID);
		m.addAttribute("studentGPA", studentGPA);

		// 학기별 수강 과목 리스트 가져오기
		Map<String, List<HashMap>> semesterMap = graduationService.getStudentEnrollment(studentID);
		// log.info(semesterMap.toString());
		m.addAttribute("semesterMap", semesterMap);

		// 학기별 수강 과목 리스트 기반 학기별 GPA계산
		Map<String, String> semesterGpaMap = graduationService.getSemesterGPA(semesterMap);
		m.addAttribute("semesterGpaMap", semesterGpaMap);

		return "graduation";
	}
}
