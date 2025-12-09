package com.example.minjung.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.minjung.domain.CommentsVO;
import com.example.minjung.repository.CommentsDAO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CommentsServiceImpl implements CommentsService{

	@Autowired
	private CommentsDAO commentsDAO;
	
	@Override
	@Transactional
	public void insertComments(CommentsVO vo) {
		log.info("===> 댓글 등록: post_id={}", vo.getPost_id());
		commentsDAO.insertComments(vo);
	}
	
	@Override
	public List<CommentsVO>getCommentsByPostId(int post_id){
		return commentsDAO.getCommentsByPostId(post_id);
	}
	
	@Override
	@Transactional
	public void updateComments(CommentsVO vo) {
		log.info("===> 댓글 수정: comments_id={}", vo.getComments_id());
		commentsDAO.updateComments(vo);
	}
	
	@Override
	@Transactional
	public void deleteComments(int comments_id) {
		log.info("===> 댓글 삭제: comments_id={}",comments_id);
		commentsDAO.deleteComments(comments_id);
	}
	
	@Override
	public CommentsVO getCommentsById(int comments_id) {
		return commentsDAO.getCommentsById(comments_id);
	}
	
	@Override
	public int getCommentsCount(int post_id) {
		return commentsDAO.getCommentsCount(post_id);
	}
	
}
