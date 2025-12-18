package com.example.minjung.repository;

import java.util.HashMap;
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
    
    public void savePost(PostVO vo) {
    	Integer result = sess.insert("com.example.minjung.repository.PostDAO.savePost", vo);
    	log.info("===Mybatis savePost() 호출");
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
    	sess.delete("com.example.minjung.repository.PostDAO.deletePost", post_id);
    	log.info("===Mybatis deletePost() 호출");
    }
    

    
    @Override
    public void updateViewCount(int post_id) {
    	sess.update("com.example.minjung.repository.PostDAO.updateViewCount", post_id);
    	log.info("===Mybatis updateViewCount() 호출");
    }
    
    @Override
    public int checkLikeExists(Map<String, Object> param) {
        return sess.selectOne(
            "com.example.minjung.repository.PostDAO.checkLikeExists",
            param
        );
    }

    @Override
    public void insertLike(Map<String, Object> param) {
        sess.insert(
            "com.example.minjung.repository.PostDAO.insertLike",
            param
        );
    }

    @Override
    public void deleteLike(Map<String, Object> param) {
        sess.delete(
            "com.example.minjung.repository.PostDAO.deleteLike",
            param
        );
    }

    @Override
    public void increaseLike(int post_id) {
        sess.update(
            "com.example.minjung.repository.PostDAO.increaseLike",
            post_id
        );
        log.info("===Mybatis increaseLike() 호출: post_id={}", post_id);
    }

    @Override
    public void decreaseLike(int post_id) {
        sess.update(
            "com.example.minjung.repository.PostDAO.decreaseLike",
            post_id
        );
        log.info("===Mybatis decreaseLike() 호출: post_id={}", post_id);
    }

    

}
