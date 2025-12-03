package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SessionMemberVO;
import com.example.joohyun.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MypageController {
	
	@Autowired
	LoginService loginService;
	
	@GetMapping("/student/mypage")
    public String mypage(Model model, HttpSession session) {
		SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
		
		if (sessionMember == null) {
	        return "redirect:/login"; // 세션 없을 때 로그인 페이지로 이동
	    }
		
		model.addAttribute("SESSION_MEMBER",sessionMember);
		
		MemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
		
		model.addAttribute("member_name", member.getMember_name());
		model.addAttribute("member_number", member.getMember_number());
		model.addAttribute("member_phone", member.getMember_phone());
		model.addAttribute("member_email", member.getMember_email());
		model.addAttribute("member_password", member.getMember_password());
		model.addAttribute("major_id", member.getMajor_id());
		model.addAttribute("member_ay", member.getMember_ay());
        return "mypage"; // /WEB-INF/views/mypage.jsp
    }
}
