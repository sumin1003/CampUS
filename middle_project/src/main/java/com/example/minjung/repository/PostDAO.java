package com.example.minjung.repository;

import java.util.List;
import java.util.Map;

import com.example.minjung.domain.PostVO;

public interface PostDAO {
    List<PostVO> getPostList(PostVO vo);

    // Map 파라미터를 받는 새 메서드
    List<PostVO> getPostListByParams(Map<String, Object> params);
}
