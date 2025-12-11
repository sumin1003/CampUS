package com.example.minjung.domain;

import lombok.Data;

@Data
public class Post_FileVO {

	private Integer post_file_id;		//시퀀스 게시글파일
	private String post_file_origin;	//원본파일명
	private String post_file_md5;		//암호화파일명 , 저장된 파일명 uniq
	private String post_file_savepath;	//파일저장path , 저장된 경로
	private Integer post_id;		//시퀀스 게시글
	
}
