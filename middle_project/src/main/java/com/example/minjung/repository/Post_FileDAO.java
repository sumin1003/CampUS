package com.example.minjung.repository;

import com.example.minjung.domain.Post_FileVO;

public interface Post_FileDAO {

	public void insertPost_File(Post_FileVO vo);
	public Post_FileVO selectPost_File(Post_FileVO vo);
	
}
