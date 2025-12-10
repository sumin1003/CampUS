package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AttendanceController {

	@Autowired
	private LoginService loginService;

	@GetMapping("/attendance")
	public String attendance(Model m, HttpSession session) {
		// ✅ 1. 세션에서 MEMBER_NUMBER (Integer 타입)를 가져옵니다.
		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			return "redirect:/login";
		}

		// 2. 세션에서 가져온 회원 번호로 DB에서 MemberVO 객체를 조회합니다.
		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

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

		return "attendance"; // /WEB-INF/views/mypage.jsp
	}
}
