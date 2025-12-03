package com.example.minjung.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.minjung.domain.*;
import com.example.minjung.repository.PostDAO;

@Service("postService")
public class PostServiceImpl implements PostService {

    @Autowired
    private PostDAO postDAO;

    @Override
    public List<PostVO> getPostList(PostVO vo) {
        return postDAO.getPostList(vo);
    }

    @Override
    public List<PostVO> getPostListByParams(Map<String, Object> params) {
        return postDAO.getPostListByParams(params);
    }
}
