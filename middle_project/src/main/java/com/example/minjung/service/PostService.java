package com.example.minjung.service;

import java.util.List;
import java.util.Map;

import com.example.minjung.domain.PostVO;

public interface PostService {
    List<PostVO> getPostList(PostVO vo);

    // 새로 추가: Map으로 category/keyword 받는 메서드
    List<PostVO> getPostListByParams(Map<String, Object> params);
}
