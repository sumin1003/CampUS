package com.example.minjung.repository;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.minjung.domain.Post_FileVO;

@Repository
public class Post_FileDAOImpl implements Post_FileDAO{

	@Autowired
	private SqlSessionTemplate sess;
	
	@Override
	public void insertPost_File(Post_FileVO vo) {
		if(vo.getId() == null) {
			sess.insert("com.example.minjung.repository.Post_FileDAO.insertPost_File",vo);
		} else {
			sess.insert("com.example.minjung.repository.Post_FileDAO.insertPost_File_post",vo);
		}
	}
	
	@Override
	public Post_FileVO selectPost_File(Post_FileVO vo) {
		return sess.selectOne("com.example.minjung.repository.Post_FileDAO.selectPost_File", vo);
	}
	
}
