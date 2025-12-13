package com.example.minjung.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.minjung.domain.Post_ReportVO;
import com.example.minjung.repository.Post_ReportDAO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class Post_ReportServiceImpl implements Post_ReportService {

	@Autowired
	private Post_ReportDAO post_reportDAO;

	// 신고 등록
	public void insertReport(Post_ReportVO vo) {
		log.info("신고 등록: post_id={},reason={}", vo.getPost_id(), vo.getPost_report_reason());
		post_reportDAO.insertReport(vo);
	}

	// 신고된 게시글 목록 조회 (관리자용)
	public List<Post_ReportVO> getReportedPostList() {
		return post_reportDAO.getReportedPostList();
	}

	@Override
	public Integer getReportCount(int post_id) {
		return post_reportDAO.getRepostCount(post_id);
	}

	// 게시글 삭제 시 관련 신고 내역도 삭제
	public void deleteReportsByPostId(int post_id) {
		post_reportDAO.deleteReportsByPostId(post_id);
	}
}
