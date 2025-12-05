package com.example.test.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.test.domain.TestMemberVO;
import com.example.test.domain.SessionMemberVO;
import com.example.test.service.LoginService;
import com.example.test.service.MemberService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MypageController {

	@Autowired
	LoginService loginService;
	
	@Autowired
	MemberService memberService;

	@GetMapping("/mypage")
	public String mypage(Model m, HttpSession session) {

		SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");

		if (sessionMember == null) {
			return "redirect:/login"; // 세션 없을 때 로그인 페이지로 이동
		}

		m.addAttribute("SESSION_MEMBER", sessionMember);

		TestMemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());

		m.addAttribute("member_name", member.getMember_name());
		m.addAttribute("member_number", member.getMember_number());
		m.addAttribute("member_phone", member.getMember_phone());
		m.addAttribute("member_email", member.getMember_email());
		m.addAttribute("member_password", member.getMember_password());
		m.addAttribute("major_id", member.getMajor_id());
		m.addAttribute("member_ay", member.getMember_ay());
		return "mypage"; // /WEB-INF/views/mypage.jsp
	}

	@PostMapping("/mypage/update")
	public String mypageUpdate(
	        @RequestParam("email") String email,
	        @RequestParam("phone") String phone,
	        HttpSession session,
	        RedirectAttributes redirectAttributes) {

	    // 1. 세션에서 로그인한 회원 정보 가져오기
	    SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
	    if (sessionMember == null) {
	        redirectAttributes.addFlashAttribute("msg", "로그인이 필요합니다.");
	        return "redirect:/login";
	    }

	    // 2. DB에서 기존 회원 정보 조회
	    TestMemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
	    if (member == null) {
	        redirectAttributes.addFlashAttribute("msg", "회원 정보를 찾을 수 없습니다.");
	        return "redirect:/mypage";
	    }

	    // 3. 이메일과 전화번호만 수정
	    member.setMember_email(email);
	    member.setMember_phone(phone);

	    // 4. DB에 업데이트
	    memberService.updateMemberInfo(member);

	    // 5. 성공 메시지 전달 후 마이페이지로 리다이렉트
	    redirectAttributes.addFlashAttribute("msg", "회원 정보가 수정되었습니다.");
	    return "redirect:/mypage";
	}

}
