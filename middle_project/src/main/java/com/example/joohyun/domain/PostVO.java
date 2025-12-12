package com.example.joohyun.domain;

import java.util.Date;
import java.util.List;

import lombok.Data;

@Data
public class PostVO {
	
	private Integer post_id;		//시퀀스 게시글
	private String post_nickname;	// 닉네임
	private String post_category;	//카테고리
	private String post_title;		//제목
	private String post_content;	//내용
	private Date post_date;			//날짜
	private Integer post_like = 0;		//추천
	private Integer post_view = 0;		//조회
	private Integer post_report = 0;	//신고
	private Integer member_number;	//시스템용 ID
	
}
