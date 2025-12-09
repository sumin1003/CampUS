package com.example.minjung.repository;

import java.util.List;
import java.util.Map;

import com.example.minjung.domain.PostVO;
import com.example.minjung.domain.Post_FileVO;

public interface PostDAO {
    List<PostVO> getPostList(PostVO vo);

    // Map 파라미터를 받는 새 메서드
    List<PostVO> getPostListByParams(Map<String, Object> params);
    
    public Integer savePost(PostVO vo);
    
    public Integer selectId();
    
    PostVO getPostDetail(int post_id);
    
    void updatePost(PostVO vo);
    
    void deletePost(int post_id);
    
    
    
}
