package com.example.minjung.repository;

import java.util.List;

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
        if (vo.getPost_id() == null) {
            sess.insert("com.example.minjung.repository.Post_FileDAO.insertPost_File", vo);
        } 
    }
	
	@Override
	public Post_FileVO selectPost_File(Post_FileVO vo) {
		return sess.selectOne("com.example.minjung.repository.Post_FileDAO.selectPost_File", vo);
	}
	
	
	//게시글의 모든 첨부파일 조회
	@Override
	public List<Post_FileVO> getFilesByPostId(int post_id){
		
		return sess.selectList(
				"com.example.minjung.repository.Post_FileDAO.getFilesByPostId",
				post_id
		);
	}
}
