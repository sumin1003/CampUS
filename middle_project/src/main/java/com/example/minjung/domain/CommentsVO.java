package com.example.minjung.domain;

import java.sql.Date;

import lombok.Data;

@Data
public class CommentsVO {
	
	//프로젝트파일에 수정중 이거는 임의로 쓰는 글이라 의미없음
	private Integer comments_id;		//시퀀스 댓글
	private Integer post_id;		//시퀀스 게시글
	private String comments_content; //내용
	private Date comments_date;		//날짜
	private Integer member_number;	//시스템용ID(시퀀스
	
	// 추가 필드 (조인용 - DB 컬럼 아님)
	private String member_name;		// 작성자 이름 (MEMBER 테이블 조인)
	private String post_nickname;	// 게시글에 표시할 닉네임
}
