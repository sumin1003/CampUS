package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;
import com.example.joohyun.service.MemberService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MypageController {

	@Autowired
	LoginService loginService;
	
	@Autowired
	MemberService memberService;

	@GetMapping("/mypage")
	public String mypage(Model m, HttpSession session) {

		// 1. 세션에서 MEMBER_NUMBER (Long 타입)를 가져옵니다.
	    Long memberNumber = (Long) session.getAttribute("MEMBER_NUMBER");
        
        if (memberNumber == null) {
            return "redirect:/login"; 
        }

        // 3. 세션에서 가져온 회원 번호로 DB에서 MemberVO 객체를 조회합니다.
	    MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
        // 공통 정보 모델에 추가
        m.addAttribute("MEMBER_NUMBER", member.getMember_number() );

		m.addAttribute("member_name", member.getMember_name());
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
		// 1. 세션에서 MEMBER_NUMBER (Long 타입)를 가져옵니다.
	    Long memberNumber = (Long) session.getAttribute("MEMBER_NUMBER");
        
        if (memberNumber == null) {
            return "redirect:/login"; 
        }

	    MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
	    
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
