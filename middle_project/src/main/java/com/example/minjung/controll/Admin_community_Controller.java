package com.example.minjung.controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.minjung.domain.Post_ReportVO;
import com.example.minjung.service.AdminCommunityService;
import com.example.minjung.service.AdminServiceImpl;
import com.example.minjung.service.LoginService;
import com.example.minjung.service.PostService;
import com.example.minjung.service.PostServiceImpl;
import com.example.minjung.service.Post_ReportService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class Admin_community_Controller {

	@Autowired
	private AdminCommunityService adminCommunityService;

	// 신고된 게시글 목록 조회
	@GetMapping("/admin/reported_posts")
	@ResponseBody
	public List<Post_ReportVO> getReportedPosts() {
		log.info("===> 신고된 게시글 조회 API 호출");

		List<Post_ReportVO> reportList = adminCommunityService.getReportedPostList();
		log.info("===> 신고된 게시글 수:{}", reportList.size());

		return reportList;
	}

	// 신고된 게시글 삭제 (관리자)
	@PostMapping("/admin/delete_reported_post")
	@ResponseBody
	public HashMap<String, Object> deleteReportedPost(@RequestParam("post_id") int post_id) {
		HashMap<String, Object> result = new HashMap<>();

		try {
			log.info("===> 관리자 게시글 삭제: post_id={}", post_id);

			// Service에서 순서대로 삭제 처리 1. 신고 내역 삭제
			adminCommunityService.deletePost(post_id);

			result.put("success", true);
			result.put("message", "게시글이 삭제되었습니다.");
		} catch (Exception e) {
			log.error("게시글 삭제 중 오류", e);
			result.put("success", false);
			result.put("message", "삭제 중 오류가 발생했습니다.");
		}
		return result;
	}

	// 게시글 경고 처리
	@PostMapping("/admin/warn_post")
	@ResponseBody
	public HashMap<String, Object> warnPost(@RequestParam("post_id") int post_id) {
		HashMap<String, Object> result = new HashMap<>();

		try {
			log.info("===> 게시글 경고 처리: post_id{}", post_id);

			// 경고 처리 로직 (예: 게시글에 경고 카운트 추가)
			// 여기서는 간단히 신고 내역만 삭제
			adminCommunityService.deleteReportsByPostId(post_id);

			result.put("success", true);
			result.put("message", "경고 처리되었습니다.");

		} catch (Exception e) {
			log.error("경고 처리 중 오류", e);
			result.put("success", false);
			result.put("message", "경고 처리 중 오류가 발생했습니다.");
		}

		return result;
	}
	
	
	
	  // 게시글 관리 대시보드 - 카테고리 전체 조회
	  
//	  @GetMapping("/admin/categories")
//	  @ResponseBody 
//	  public List<HashMap> selectCategoryList() {
//		  log.info("===> 카테고리 목록 조회");
//		  
//		  List<HashMap> categoryList = adminCommunityService.getCategoryList();
//		  log.info("===> 카테고리 전체 조회:{}", categoryList.size());
//		  
//		  return categoryList;
//		  	
//		  		
//	  }
	 
}
