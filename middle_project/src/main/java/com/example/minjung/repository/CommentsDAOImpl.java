package com.example.minjung.repository;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.minjung.domain.CommentsVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class CommentsDAOImpl implements CommentsDAO{
	
	@Autowired
	private SqlSessionTemplate sess;
	
	@Override
	public void insertComments(CommentsVO vo) {
		sess.insert("com.example.minjung.repository.CommentsDAO.insertComments", vo);
		log.info("===>Mybatis insertComments() 호출");
	}

	@Override
	public List<CommentsVO> getCommentsByPostId(int post_id){
		return sess.selectList("com.example.minjung.repository.CommentsDAO.getCommentsByPostId", post_id);
	}
	
	@Override
	public void updateComments(CommentsVO vo) {
		sess.update("com.example.minjung.repository.CommentsDAO.updateComments", vo);
		log.info("===> Mybatis updateComments() 호출");
	}
	
	@Override
	public void deleteComments(int comments_id) {
		sess.delete("com.example.minjung.repository.CommentsDAO.deleteComments", comments_id);
		log.info("===> Mybatis deleteComments()호출");
	}
	
	@Override
	public CommentsVO getCommentsById(int comments_id) {
		return sess.selectOne("com.example.minjung.repository.CommentsDAO.getCommentsById", comments_id);
	}
	
	@Override
	public int getCommentsCount(int post_id) {
		return sess.selectOne("com.example.minjung.repository.CommentsDAO.getCommentsCount", post_id);
	}
}
