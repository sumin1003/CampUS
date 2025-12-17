package com.example.minjung.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.joohyun.service.LoginService;
import com.example.minjung.domain.CommentsVO;
import com.example.minjung.domain.MemberVO;
import com.example.minjung.service.CommentsService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class CommentsController {

	@Autowired
	private CommentsService commentsService;
	
	// 📌 사용자 요청대로 LoginService를 주입하고, DB 유효성 검증에 사용합니다.
	@Autowired
	private LoginService loginService;
	
	// =========================================================================
	// 댓글 등록
	// =========================================================================
	@PostMapping(value = "/comments_insert", produces = "application/json")
	@ResponseBody
	public boolean insertComments(
			@RequestParam("post_id") int post_id,
			@RequestParam("comments_content") String content,
			HttpSession session) {
		
		// 1. 세션에서 로그인 회원 번호(MEMBER_NUMBER) 조회
		Integer member_number = (Integer) session.getAttribute("MEMBER_NUMBER");
		
        // 1-1. 로그인 여부 체크
        if (member_number == null) {
            log.warn("미인증 사용자 댓글 등록 시도");
            return false;
        }

		try {
            // 1-2. 📌 DB 유효성 검증: 세션 값이 실제 존재하는 유효한 회원인지 확인 (보안 강화)
            com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(member_number);
            if (member == null) {
                log.error("유효하지 않은 회원 번호({})로 댓글 등록 시도", member_number);
                session.invalidate(); // 유효하지 않은 세션 강제 초기화
                return false;
            }
			
			// 2. 댓글 객체 생성 및 등록
			CommentsVO vo = new CommentsVO();
			vo.setPost_id(post_id);
			vo.setComments_content(content);
			vo.setMember_number(member_number);
			
			commentsService.insertComments(vo);
			log.info("댓글 등록 완료: post_id={}, 작성자 member_number={}", post_id, member_number);
			return true;
		
		} catch (Exception e) {
			log.error("댓글 등록 중 심각한 오류 발생 (DB/MyBatis 문제 예상):", e);
		}
		return false;
		
	}
	
	// =========================================================================
	// 댓글 수정
	// =========================================================================
	@PostMapping("/comments_update")
	public String updateComments(
		@RequestParam("comments_id") int comments_id,
		@RequestParam("post_id") int post_id,
		@RequestParam("comments_content") String content,
		HttpSession session) {
		
		// 1. 세션에서 로그인 사용자 확인
		Integer member_number = (Integer) session.getAttribute("MEMBER_NUMBER");
		if (member_number == null) return "redirect:/login";
		
		try {
            // 1-1. 📌 DB 유효성 검증
			com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(member_number);
            if (member == null) {
                log.warn("DB에 없는 회원({})이 댓글 수정 시도", member_number);
                session.invalidate();
                return "redirect:/login";
            }
			
			// 2. 권한 체크: DB에서 댓글 작성자 확인
			CommentsVO existingComments = commentsService.getCommentsById(comments_id);
			
			// 댓글이 없거나, 작성자가 현재 로그인한 사용자가 아닌 경우
			if (existingComments == null || !member_number.equals(existingComments.getMember_number())) {
				log.warn("권한 없는 댓글 수정 시도. Comments ID: {}, 현재 사용자: {}", comments_id, member_number);
				return "redirect:/post_detail?post_id=" + post_id;
			}
			
			// 3. 댓글 수정 진행
			CommentsVO vo = new CommentsVO();
			vo.setComments_id(comments_id);
			vo.setComments_content(content);
			
			System.out.println("CommentsVO: "+vo.toString());
			
			commentsService.updateComments(vo);
			log.info("댓글 수정 완료: comments_id={}", comments_id);
			
		} catch (Exception e) {
			log.error("댓글 수정 중 오류", e);
		}
		
		return "redirect:/post_detail?post_id=" + post_id;
		}
	
	// =========================================================================
	// 댓글 삭제
	// =========================================================================
	@PostMapping("/comments_delete")
	public String deleteComments(
		@RequestParam("comments_id") int comments_id,
		@RequestParam("post_id") int post_id,
		HttpSession session) {
			
		// 1. 세션에서 로그인 사용자 확인
		Integer member_number = (Integer) session.getAttribute("MEMBER_NUMBER");
		if (member_number == null) return "redirect:/login";
			
		try {
            // 1-1. 📌 DB 유효성 검증
			com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(member_number);
            if (member == null) {
                log.warn("DB에 없는 회원({})이 댓글 삭제 시도", member_number);
                session.invalidate();
                return "redirect:/login";
            }
			
			// 2. 권한 체크: DB에서 댓글 작성자 확인
			CommentsVO existingComments = commentsService.getCommentsById(comments_id);
			
			// 댓글이 없거나, 작성자가 현재 로그인한 사용자가 아닌 경우
			if (existingComments == null || !member_number.equals(existingComments.getMember_number())) {
				log.warn("권한 없는 댓글 삭제 시도. Comments ID: {}, 현재 사용자: {}", comments_id, member_number);
				return "redirect:/post_detail?post_id=" + post_id;
			}
				
			// 3. 댓글 삭제 진행
			commentsService.deleteComments(comments_id);
			log.info("댓글 삭제 완료: comments_id={}", comments_id);
			
		} catch (Exception e) {
			log.error("댓글 삭제 중 오류" ,e);
		}
			
		return "redirect:/post_detail?post_id=" + post_id;
	}
	
	
}