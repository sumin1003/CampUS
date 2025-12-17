package com.example.minjung.repository;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.example.minjung.domain.Post_ReportVO;

public interface Post_ReportDAO {
	
	// 신고 등록
		void insertReport(Post_ReportVO vo);

		// 신고된 게시글 목록 조회 (관리자용)
		List<Post_ReportVO> getReportedPostList();

		// 특정 게시글의 신고 수 조회
		int getRepostCount(@Param("post_id") int post_id);

		// 게시글 삭제 시 관련 신고 내역도 삭제
		void deleteReportsByPostId(@Param("post_id") int post_id);
}
