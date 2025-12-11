package com.example.joohyun.controll;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.ChatMessageService;
import com.example.joohyun.service.FriendsService;
import com.example.joohyun.service.LoginService;
import com.example.joohyun.service.MemberService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

/**
 * 마이페이지 컨트롤러
 */
@Slf4j
@Controller
public class MypageController {

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	LoginService loginService;

	@Autowired
	MemberService memberService;

	@Autowired
	ChatMessageService chatService;

	@Autowired
	FriendsService friendsService;

	/**
	 * 마이페이지 조회 GET /mypage
	 */
	@GetMapping("/mypage")
	public String mypage(Model m, HttpSession session) {

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			return "redirect:/login";
		}

		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

		if (member == null) {
			return "redirect:/login";
		}

		m.addAttribute("MEMBER_NUMBER", member.getMember_number());
		m.addAttribute("member_name", member.getMember_name());
		m.addAttribute("member_phone", member.getMember_phone());
		m.addAttribute("member_email", member.getMember_email());
		m.addAttribute("member_password", member.getMember_password());
		m.addAttribute("major_id", member.getMajor_id());
		m.addAttribute("member_ay", member.getMember_ay());

		return "mypage";
	}

	/**
	 * 마이페이지 정보 수정 POST /mypage/update
	 */
	@PostMapping("/mypage/updateLoginInfo")
	@ResponseBody
	public String updateLoginInfo(@RequestParam("email") String email, @RequestParam("phone") String phone,
			HttpSession session) {

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			return "NOT_LOGIN";
		}

		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

		if (member == null) {
			return "NO_MEMBER";
		}

		String oldEmail = member.getMember_email();
		String oldPhone = member.getMember_phone();

		if (email.equals(oldEmail) && phone.equals(oldPhone)) {
			return "NO_CHANGE";
		}

		member.setMember_email(email);
		member.setMember_phone(phone);

		try {
			memberService.updateLoginInfo(member);
			return "SUCCESS";
		} catch (DuplicateKeyException e) {
			return "DUPLICATE";
		} catch (Exception e) {
			return "ERROR";
		}
	}

	/**
	 * 비밀번호 변경 POST /mypage/updatePassword
	 */
	@PostMapping("/mypage/updatePassword")
	@ResponseBody
	public String updatePassword(@RequestParam("currentPassword") String currentPassword,
			@RequestParam("newPassword") String newPassword, @RequestParam("confirmPassword") String confirmPassword,
			HttpSession session) {

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			return "NOT_LOGIN";
		}

		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

		if (member == null) {
			return "NO_MEMBER";
		}

		if (!passwordEncoder.matches(currentPassword, member.getMember_password())) {
			return "NOT_MATCH";
		}

		if (!newPassword.equals(confirmPassword)) {
			return "NOT_SAME";
		}

		if (passwordEncoder.matches(newPassword, member.getMember_password())) {
			return "NO_CHANGE";
		}

		memberService.updatePassword(member, newPassword);

		return "SUCCESS";
	}

	/**
	 * ⭐ 회원 탈퇴 POST /mypage/delete
	 */
	@PostMapping("/mypage/delete")
	@ResponseBody
	public String deleteAccount(HttpSession session) {

		log.info("=== 회원 탈퇴 요청 ===");

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			log.warn("로그인되지 않은 사용자의 탈퇴 시도");
			return "NOT_LOGIN";
		}

		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

		if (member == null) {
			log.warn("존재하지 않는 회원의 탈퇴 시도: {}", memberNumber);
			return "NO_MEMBER";
		}

		// 이미 탈퇴한 회원인지 확인 (NULL 체크 추가)
		if (member.getMember_condition() != null && "DELETED".equals(member.getMember_condition())) {
			log.warn("이미 탈퇴한 회원의 재탈퇴 시도: {}", memberNumber);
			return "ALREADY_DELETED";
		}

		try {
			log.info("회원 탈퇴 처리 시작: {}", memberNumber);

			// 몽고DB 채팅내역 삭제
			// 1. FRIENDS 테이블에서 탈퇴할 회원이 속한 채팅방 roomId 모두 조회 (List)
			List<String> roomIdList = new ArrayList<>();
			List<HashMap> friendNumList = friendsService.getFriendsList(memberNumber);
			for (HashMap a : friendNumList) {
				String friendNumString = a.get("MEMBER_NUMBER").toString();
				//BigDecimal friendNumBd = (BigDecimal) a.get("MEMBER_NUMBER");
				int friendNum = Integer.parseInt(friendNumString);

				String roomId = (memberNumber < friendNum) ? "" + memberNumber + friendNum
						: "" + friendNum + memberNumber;
				roomIdList.add(roomId);
			}

			// 2. for 문으로 해당 roomId 들 모두 몽고DB 채팅 내역에서 조회해서 삭제
			for (String s : roomIdList) {

				chatService.deleteMessagesByRoomId(s);

			}

			// 회원 탈퇴 실행
			memberService.withdrawMember(memberNumber);

			// 세션 무효화
			session.invalidate();

			log.info("회원 탈퇴 처리 완료: {}", memberNumber);

			return "SUCCESS";

		} catch (Exception e) {
			log.error("회원 탈퇴 중 오류 발생: {}", e.getMessage(), e);
			return "ERROR";
		}
	}
}