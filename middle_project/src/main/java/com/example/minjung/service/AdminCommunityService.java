package com.example.minjung.service;

import java.util.List;

import com.example.minjung.domain.Post_ReportVO;

public interface AdminCommunityService {

	// 신고된 게시글 목록 조회
	List<Post_ReportVO> getReportedPostList();
	
	// 특정 게시글의 신고 내역 삭제
	void deleteReportsByPostId(int post_id);
	
	// 게시글 삭제 (관리자)
	void deletePost(int post_id);
}
