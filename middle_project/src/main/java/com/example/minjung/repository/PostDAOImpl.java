package com.example.minjung.repository;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.minjung.domain.*;

@Repository
public class PostDAOImpl implements PostDAO {

    @Autowired
    private SqlSessionTemplate sess; // sqlSession

    @Override
    public List<PostVO> getPostList(PostVO vo) {
        List<PostVO> result = sess.selectList("com.example.minjung.repository.PostDAO.getPostList", vo);
        System.out.println("===> Mybatis getPostList() 호출");
        return result;
    }

    @Override
    public List<PostVO> getPostListByParams(Map<String, Object> params) {
        List<PostVO> result = sess.selectList("com.example.minjung.repository.PostDAO.getPostListByParams", params);
        System.out.println("===> Mybatis getPostListByParams() 호출");
        return result;
    }
}
