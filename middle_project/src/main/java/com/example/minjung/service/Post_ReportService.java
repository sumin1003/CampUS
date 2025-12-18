package com.example.minjung.service;

import java.util.List;

import com.example.minjung.domain.Post_ReportVO;

public interface Post_ReportService {

	void insertReport(Post_ReportVO vo);

	List<Post_ReportVO> getReportedPostList();

	Integer getReportCount(int post_id);

	void deleteReportsByPostId(int post_id);

}
