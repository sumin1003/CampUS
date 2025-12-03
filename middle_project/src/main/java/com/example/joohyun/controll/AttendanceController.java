package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SessionMemberVO;
import com.example.joohyun.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AttendanceController {

	@Autowired
	private LoginService loginService;
	
	@GetMapping("/student/attendance")
	public String attendance(Model model, HttpSession session) {
		SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
		model.addAttribute("SESSION_MEMBER",sessionMember);
		MemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
		model.addAttribute("member_name", member.getMember_name());
		return "attendance";
	}
}
