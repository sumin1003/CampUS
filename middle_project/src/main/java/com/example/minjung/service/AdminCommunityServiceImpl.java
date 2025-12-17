package com.example.minjung.service;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.minjung.domain.Post_ReportVO;
import com.example.minjung.repository.AdminCommunityDAO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AdminCommunityServiceImpl implements AdminCommunityService {

	@Autowired
	private AdminCommunityDAO adminCommunityDAO;
	
	@Override
	public List<Post_ReportVO> getReportedPostList() {
		log.info("===> Service: 신고된 게시글 목록 조회");
		return adminCommunityDAO.getReportedPostList();
	}

	@Override
	@Transactional
	public void deleteReportsByPostId(int post_id) {
		log.info("===> Service: 신고 내역 삭제 - post_id={}", post_id);
		adminCommunityDAO.deleteReportsByPostId(post_id);
	}

	@Override
	@Transactional
	public void deletePost(int post_id) {
		log.info("===> Service: 게시글 삭제 - post_id={}", post_id);
		
		// 1. 먼저 신고 내역 삭제
		adminCommunityDAO.deleteReportsByPostId(post_id);
		
		// 2. 댓글 삭제 (FK 제약조건 때문에)
		adminCommunityDAO.deleteCommentsByPostId(post_id);
		
		// 3. 게시글 파일 삭제
		adminCommunityDAO.deletePostFilesByPostId(post_id);
		
		// 4. 마지막으로 게시글 삭제
		adminCommunityDAO.deletePost(post_id);
	}
	
	
//	public List<HashMap> getCategoryList() {
//		return 
//	}

}
