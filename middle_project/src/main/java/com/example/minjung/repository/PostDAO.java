package com.example.minjung.repository;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.example.minjung.domain.PostVO;
import com.example.minjung.domain.Post_FileVO;

public interface PostDAO {

	// Map 파라미터를 받는 새 메서드
		// 게시글 목록 조회
	    List<PostVO> getPostList(PostVO vo);
	    
	    // 검색 조건으로 게시글 목록 조회
	    List<PostVO> getPostListByParams(Map<String, Object> params);
	    
	    // 게시글 저장
	    void savePost(PostVO vo);
	    
	    // 방금 저장한 게시글 ID 가져오기
	    Integer selectId();
	    
	    // 게시글 상세 조회
	    PostVO getPostDetail(@Param("post_id") int post_id);
	    
	    // 게시글 삭제
	    void deletePost(@Param("post_id") int post_id);
	    
	    // 게시글 수정
	    void updatePost(PostVO vo);
	    
	    // 조회수 증가
	    void updateViewCount(@Param("post_id") int post_id);
	    
	    // 좋아요 확인 (2개 파라미터 → Map)
	    int checkLikeExists(Map<String, Object> param);
	    
	    // 좋아요 추가 (2개 파라미터 → Map)
	    void insertLike(Map<String, Object> param);
	   
	    // 좋아요 삭제 (2개 파라미터 → Map)
	    void deleteLike(Map<String, Object> param);
	    
	    //  좋아요 수 증가 (1개 파라미터 → int)
	    void increaseLike(@Param("post_id") int post_id);
	    
	    // 좋아요 수 감소 (1개 파라미터 → int)
	    void decreaseLike(@Param("post_id") int Post_id);
	
}
