package com.example.minjung.repository;

import java.util.List;

import com.example.minjung.domain.Post_FileVO;

public interface Post_FileDAO {

	public void insertPost_File(Post_FileVO vo);
	
	public Post_FileVO selectPost_File(Post_FileVO vo);
	
	List<Post_FileVO> getFilesByPostId(int post_id);
	
	void deletePost_File(int file_id);
	
}
