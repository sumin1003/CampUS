package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;
import com.example.joohyun.service.MemberService;

import jakarta.servlet.http.HttpSession;

/**
 * 마이페이지 컨트롤러 ✅ 수정: Long → Integer 타입 변경
 */
@Controller
public class MypageController {

	@Autowired
    PasswordEncoder passwordEncoder;

	@Autowired
	LoginService loginService;

	@Autowired
	MemberService memberService;


	/**
	 * 마이페이지 조회 GET /mypage
	 */
	@GetMapping("/mypage")
	public String mypage(Model m, HttpSession session) {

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

		return "mypage"; // /WEB-INF/views/mypage.jsp
	}

	/**
	 * 마이페이지 정보 수정 POST /mypage/update
	 */
	@PostMapping("/mypage/updateLoginInfo")
	@ResponseBody
	public String updateLoginInfo(
			@RequestParam("email") String email, 
			@RequestParam("phone") String phone,
			HttpSession session) {

		// ✅ 1. 세션에서 MEMBER_NUMBER (Integer 타입)를 가져옵니다.
		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			return "NOT_LOGIN";
		}

		// 2. DB에서 회원 정보 조회
		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

		if (member == null) {
			return "NO_MEMBER";
		}

		// 변경 전 값 저장
		String oldEmail = member.getMember_email();
		String oldPhone = member.getMember_phone();

		// 변경 사항이 없으면 메시지 출력
		if (email.equals(oldEmail) && phone.equals(oldPhone)) {
			return "NO_CHANGE";
		}

		// 3. 이메일과 전화번호만 수정
		member.setMember_email(email);
		member.setMember_phone(phone);

		try {
		// 4. DB에 업데이트
		memberService.updateLoginInfo(member);

		// 5. 성공 메시지 전달 후 마이페이지로 리다이렉트
		return "SUCCESS";
		
		}catch (DuplicateKeyException e) {
			return "DUPLICATE";
			
		} catch (Exception e) {
	        return "ERROR";
	    }
	}

	@PostMapping("/mypage/updatePassword")
	@ResponseBody
	public String updatePassword(
			@RequestParam("currentPassword") String currentPassword,
			@RequestParam("newPassword") String newPassword,
			@RequestParam("confirmPassword") String confirmPassword,
			HttpSession session) {

		// ✅ 1. 세션에서 MEMBER_NUMBER (Integer 타입)를 가져옵니다.
		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			return "NOT_LOGIN";
		}

		// 2. DB에서 회원 정보 조회
		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

		if (member == null) {
			return "NO_MEMBER";
		}
		
		// 현재 비밀번호 체크
	    if (!passwordEncoder.matches(currentPassword, member.getMember_password())) {
	        return "NOT_MATCH";
	    }

	    // 새 비밀번호 일치 여부 확인
	    if (!newPassword.equals(confirmPassword)) {
	        return "NOT_SAME";
	    }

	    // ⚠ 현재 비밀번호와 새 비밀번호가 동일한 경우
	    if (passwordEncoder.matches(newPassword, member.getMember_password())) {
	        return "NO_CHANGE";
	    }
		
		memberService.updatePassword(member, newPassword);
		
		return "SUCCESS";
	}
}