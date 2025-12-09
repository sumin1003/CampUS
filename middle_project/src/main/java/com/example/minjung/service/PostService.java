package com.example.minjung.service;

import java.util.List;
import java.util.Map;

import com.example.minjung.domain.PostVO;
import com.example.minjung.domain.Post_FileVO;

public interface PostService {
    List<PostVO> getPostList(PostVO vo);

    // 새로 추가: Map으로 category/keyword 받는 메서드
    List<PostVO> getPostListByParams(Map<String, Object> params);
    
    void savePost(PostVO vo);
    
    Integer savePost(PostVO vo, Post_FileVO postFilevo);
    
    void savePostFile(Post_FileVO fileVO);
    
    Integer selectId();
    
    PostVO getPostDetail(int post_id);
    
    List<Post_FileVO> getFilesByPostId(int post_id);
    
    void updatePost(PostVO vo);
    void deletePost(int post_id);
    void deletePostFile(int file_id);
    
}
