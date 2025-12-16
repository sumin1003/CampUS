package com.example.soomin.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.joohyun.service.LoginService;
import com.example.soomin.domain.MemberVO;
import com.example.soomin.service.AttendanceService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class StudentDashboardController {

	@Autowired
	private AttendanceService attendanceService;

	// (메뉴)
	@Autowired
	private LoginService loginService;

	@GetMapping("/student_dashboard")
	public String studentdashboard (HttpSession session, Model m) {
		log.info("[AttendanceController-studentdashboard] 요청" + session);

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
	
		if (memberNumber == null) {
			return "redirect:/login";
		}
	
		com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
		
		if (member == null) {
			return "redirect:/login";
		}
		//로그인정보
		m.addAttribute("MEMBER_NUMBER", member.getMember_number());
	    m.addAttribute("MEMBER_ROLE", member.getMember_role());
		m.addAttribute("member_name", member.getMember_name());
		
		//학생 출석관리 전체 조회
		m.addAttribute("AttendanceSummaryList", attendanceService.AttendanceList(member.getMember_number()));
		//개설강의 별 총 수업 일수 
		m.addAttribute("TotalDays", attendanceService.AttendanceTotalDays(member.getMember_number()));
		
		return "student_dashboard";
		}
}
