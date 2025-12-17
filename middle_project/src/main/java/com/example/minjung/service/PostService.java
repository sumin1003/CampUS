package com.example.minjung.service;

import java.util.List;
import java.util.Map;

import com.example.minjung.domain.PostVO;
import com.example.minjung.domain.Post_FileVO;

public interface PostService {

	List<PostVO> getPostList(PostVO vo);

	// 새로 추가: Map으로 category/keyword 받는 메서드
	List<PostVO> getPostListByParams(Map<String, Object> params);

	// 게시글만 저장 (파일 없을 때)
	Integer savePost(PostVO vo);

	// 게시글 + 파일 함께 저장
	Integer savePost(PostVO vo, Post_FileVO postFilevo);

	// 파일 정보만 저장
	void savePostFile(Post_FileVO fileVO);

	// 마지막 생성된 POST_ID 조회
	Integer selectId();

	// 게시글 상세 조회
	PostVO getPostDetail(int post_id);

	// 특정 게시글의 파일 목록 조회
	List<Post_FileVO> getFilesByPostId(int post_id);

	// 게시글 수정
	void updatePost(PostVO vo);

	// 게시글 삭제
	void deletePost(int post_id);

	// 파일 삭제
	void deletePostFile(int file_id);

	/**
	 * 좋아요 토글 (DB 기반)
	 * @param post_id 게시글 ID
	 * @param member_number 회원 번호
	 * @return 좋아요 여부 (true = 추가됨, false = 취소됨)
	 */
	boolean toggleLike(int post_id, int member_number);
	
	/**
	 * 좋아요 확인
	 * @param post_id 게시글 ID
	 * @param member_number 회원 번호
	 * @return 이미 좋아요를 눌렀으면 true
	 */
	boolean checkLikeExists(int post_id, int member_number);

	// 조회수 증가
	void updateViewCount(int post_id);
}
