package com.example.minjung.domain;

import java.sql.Date;

import lombok.Data;

@Data
public class CommentVO {
	
	private Integer comment_id;		//시퀀스 댓글
	private Integer post_id;		//시퀀스 게시글
	private String comment_content; //내용
	private Date comment_date;		//날짜
	private Integer member_number;	//시스템용ID(시퀀스
}
