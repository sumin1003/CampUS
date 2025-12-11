package com.example.minjung.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.minjung.domain.CommentsVO;
import com.example.minjung.service.CommentsService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class CommentsController {

	@Autowired
	private CommentsService commentsService;
	
	// 댓글 등록
	@PostMapping("/comments_insert")
	public String insertComments(
			@RequestParam("post_id") int post_id,
			@RequestParam("comments_content") String content,
			HttpSession session) {
		
		try {
			//테스트용
			Integer member_number = 1;
			
			/* 실제배포용:
			 MemberVO loginMember = (MemberVO) session.getAttribute("loginMember");
			 if (loginMember == null) {
			 	return "redirect:/login";
		 	}
			Integer member_number = loginMember.getMember_number(); 
			 */
			
			CommentsVO vo = new CommentsVO();
			vo.setPost_id(post_id);
			vo.setComments_content(content);
			vo.setMember_number(member_number);
			
			commentsService.insertComments(vo);
			log.info("댓글 등록 완료: post_id={}", post_id);
		
			}catch (Exception e) {
				log.error("댓글 등록 중 오류", e);
			}
		
			return "redirect:/post_detail?post_id="+ post_id;
		}
		
		// 댓글 수정
	@PostMapping("/comments_update")
	public String updateComments(
		@RequestParam("comments_id") int comments_id,
		@RequestParam("post_id") int post_id,
		@RequestParam("comments_content") String content,
		HttpSession session) {
		
		try {
			// 권한 체크
			CommentsVO existingComments = commentsService.getCommentsById(comments_id);
			Integer member_number = 1; // 테스트용
			
			if (existingComments == null || !member_number.equals(existingComments.getMember_number())) {
				log.warn("권한 없는 댓글 수정 시도");
				return "redirect:/post_detail?post_id=" + post_id;
			}
			
			CommentsVO vo = new CommentsVO();
			vo.setComments_id(comments_id);
			vo.setComments_content(content);
			
			commentsService.updateComments(vo);
			log.info("댓글 수정 완료: comments_id={}", comments_id);
			
		} catch (Exception e) {
			log.error("댓글 수정 중 오류", e);
		}
		
		return "redirect:/post_detail?post_id=" + post_id;
		}
	
		// 댓글 삭제
		@PostMapping("/comments_delete")
		public String deleteComments(
			@RequestParam("comments_id") int comments_id,
			@RequestParam("post_id") int post_id,
			HttpSession session) {
			
			try {
				// 권한 체크
				CommentsVO existingComments = commentsService.getCommentsById(comments_id);
				Integer member_number = 1; // 테스트용
				
				if (existingComments == null || !member_number.equals(existingComments.getMember_number())) {
					log.warn("권한 없는 댓글 삭제 시도");
					return "redirect:/post_detail?post_id=" + post_id;
				}
				
				commentsService.deleteComments(comments_id);
				log.info("댓글 삭제 완료: comments_id={}", comments_id);
			
			} catch (Exception e) {
				log.error("댓글 삭제 중 오류" ,e);
			}
			
			return "redirect:/post_detail?post_id=" + post_id;
		}
}
