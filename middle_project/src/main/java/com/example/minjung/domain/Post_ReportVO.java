package com.example.minjung.domain;

import java.sql.Date;

import lombok.Data;

@Data
public class Post_ReportVO {
	
	private Integer post_report_id; 	// 신고 ID (PK)
	private Integer post_id;			// 게시글 ID (FK)
	private String  post_report_reason; // 신고 이유
	private Date    post_report_date;	// 신고 날짜

	// 조인용 추가 필드 (관리자 대시보드에서 사용)
	private String post_title;			// 게시글 제목
	private String post_nickname;		// 작성자 닉네임
	private Date post_date;				// 게시글 작성일
	private String post_category;		// 게시글 카테고리

}
