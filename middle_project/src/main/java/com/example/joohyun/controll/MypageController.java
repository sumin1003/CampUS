package com.example.joohyun.controll;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.hyeyoon.service.ChatMessageService;
import com.example.hyeyoon.service.FriendsService;
import com.example.joohyun.domain.MemberVO;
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
				// BigDecimal friendNumBd = (BigDecimal) a.get("MEMBER_NUMBER");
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

	/*
	 * 내 활동 조회 (게시글 목록) - GET /mypage/myPost
	 */
	@GetMapping("/mypage/myPost")
	@ResponseBody
	// List<Map<String, Object>> 객체를 반환하면 @ResponseBody에 의해 JSON 문자열로 자동 변환됩니다.
	public List<Map<String, Object>> getMyPosts(HttpSession session) {

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		// 1. 로그인 체크
		if (memberNumber == null) {
			log.info("로그인하지 않은 사용자");
			// 클라이언트 AJAX에서 40x 에러로 처리하거나, null을 빈 배열로 처리하도록 유도
			return null;
		}

		try {
			// 2. 게시글 목록 조회 (서비스 메서드 활용)
			List<Map<String, Object>> postList = memberService.getMyposts(memberNumber);

			// 3. List 객체를 반환 (JSON 자동 변환)
			return postList;

		} catch (Exception e) {
			log.error("Error fetching my posts for member: {}", memberNumber, e);
			// 오류 발생 시 빈 배열 반환
			return new ArrayList<>();
		}
	}

	// =========================================================================
	// ⭐️ 추가: 내 댓글 목록 조회 (JSON 데이터 반환)
	// =========================================================================

	@GetMapping("/mypage/myComments")
	@ResponseBody
	public List<Map<String, Object>> getMyComments(HttpSession session) {

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		// ⭐ 로그 추가
		log.info("=== 내 댓글 조회 요청 ===");
		log.info("회원 번호: {}", memberNumber);

		if (memberNumber == null) {
			log.warn("로그인하지 않은 사용자의 댓글 조회 시도");
			return null;
		}

		try {
			// 서비스 메서드 활용
			List<Map<String, Object>> commentList = memberService.getMyComments(memberNumber);

			// ⭐ 조회 결과 로그
			log.info("조회된 댓글 개수: {}", commentList != null ? commentList.size() : 0);

			return commentList;

		} catch (Exception e) {
			log.error("Error fetching my comments for member: {}", memberNumber, e);
			return new ArrayList<>();
		}
	}

	// =========================================================================
	// ⭐️ 추가: 게시글 선택/다중 삭제 (POST - String 응답)
	// =========================================================================

	@PostMapping("/mypage/deletePosts")
	@ResponseBody
	// 클라이언트에서 JSON 배열 [1, 5, 8] 형태로 게시글 ID를 보내면 List<Integer>로 자동 매핑됩니다.
	public String deleteSelectedPosts(@RequestBody List<Integer> postIdList, // 서비스 메서드와 동일하게 Integer 사용
			HttpSession session) {

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		log.info("=== 게시글 삭제 요청 ===");
		log.info("회원 번호: {}, 삭제할 게시글 ID: {}", memberNumber, postIdList);
		
		if (memberNumber == null) {
			log.warn("삭제할 게시글이 선택되지 않음");
			return "NOT_LOGIN";
		}

		if (postIdList == null || postIdList.isEmpty()) {
			return "NO_POSTS_SELECTED";
		}

		try {
			memberService.deleteSelectedPosts(postIdList);

			log.info("게시글 {}개 삭제 완료", postIdList.size());
			
			return "SUCCESS";

		} catch (Exception e) {
			log.error("Error deleting posts for member {}: {}", memberNumber, postIdList, e);
			return "ERROR";
		}
	}

	// =========================================================================
	// ⭐️ 추가: 댓글 선택/다중 삭제 (POST - String 응답)
	// =========================================================================

	@PostMapping("/mypage/deleteComments")
	@ResponseBody
	public String deleteSelectedComments(@RequestBody List<Integer> commentsIdList, // 서비스 메서드와 동일하게 Integer 사용
			HttpSession session) {

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		log.info("=== 댓글 삭제 요청 ===");
		log.info("회원 번호: {}, 삭제할 댓글 ID: {}", memberNumber, commentsIdList);
		
		if (memberNumber == null) {
			log.warn("로그인하지 않은 사용자의 댓글 삭제 시도");
			return "NOT_LOGIN";
		}

		if (commentsIdList == null || commentsIdList.isEmpty()) {
			log.warn("삭제할 댓글이 선택되지 않음");
			return "NO_COMMENTS_SELECTED";
		}

		try {
			memberService.deleteSelectedComments(commentsIdList);

			log.info("댓글 {}개 삭제 완료", commentsIdList.size());
			
			return "SUCCESS";

		} catch (Exception e) {
			log.error("Error deleting comments for member {}: {}", memberNumber, commentsIdList, e);
			return "ERROR";
		}
	}
}