package com.example.minjung.repository;

import java.util.List;

import com.example.minjung.domain.Post_ReportVO;

public interface AdminCommunityDAO {

	// 신고된 게시글 목록 조회 (JOIN 사용)
	List<Post_ReportVO> getReportedPostList();
	
	// 특정 게시글의 신고 내역 삭제
	void deleteReportsByPostId(int post_id);
	
	// 게시글 삭제
	void deletePost(int post_id);
	
	// 댓글 삭제 (FK 제약조건 대응)
	void deleteCommentsByPostId(int post_id);
	
	// 게시글 파일 삭제
	void deletePostFilesByPostId(int post_id);
	
	

}
