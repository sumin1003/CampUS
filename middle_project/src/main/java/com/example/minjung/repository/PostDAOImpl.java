package com.example.minjung.repository;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.minjung.domain.*;


import lombok.extern.slf4j.Slf4j;
@Slf4j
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
    
    public Integer savePost(PostVO vo) {
    	Integer result = sess.insert("com.example.minjung.repository.PostDAO.savePost", vo);
    	return result;
    }
    
    public Integer selectId() {
    	Integer result = sess.selectOne("com.example.minjung.repository.PostDAO.selectId");
    	log.info("[ PostDAOImpl - selectId() ] " + result);
    	return result;
    }
    
    @Override
    public PostVO getPostDetail(int post_id) {
    	return sess.selectOne("com.example.minjung.repository.PostDAO.getPostDetail", post_id);
    }
    
    @Override
    public void updatePost(PostVO vo) {
    	sess.update("com.example.minjung.repository.PostDAO.updatePost", vo);
    	log.info("===Mybatis updatePost() 호출");
    }
    
    @Override
    public void deletePost(int post_id) {
    	sess.delete("com.example.minjung.repository.PostDAO.delete", post_id);
    	log.info("===Mybatis deletePost() 호출");
    }
    
}
