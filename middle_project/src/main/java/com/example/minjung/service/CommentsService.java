package com.example.minjung.service;

import java.util.List;

import com.example.minjung.domain.CommentsVO;

public interface CommentsService {

	// 댓글 등록
	void insertComments(CommentsVO vo);
	
	// 특정 게시글의 댓글 목록 조회
	List<CommentsVO> getCommentsByPostId(int post_id);
	
	// 댓글 수정
	void updateComments(CommentsVO vo);
	
	// 댓글 삭제
	void deleteComments(int comments_id);
	
	// 댓글 상세 조회
	CommentsVO getCommentsById(int comments_id);
	
	// 댓글 개수 조회
	int getCommentsCount(int post_id);

}
