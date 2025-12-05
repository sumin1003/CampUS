package com.example.minjung.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.minjung.domain.*;
import com.example.minjung.repository.PostDAO;
import com.example.minjung.repository.Post_FileDAO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("postService")
public class PostServiceImpl implements PostService {

    @Autowired
    private PostDAO postDAO;
    
    @Autowired
    private Post_FileDAO postFileDAO;

    @Override
    public List<PostVO> getPostList(PostVO vo) {
        return postDAO.getPostList(vo);
    }

    @Override
    public List<PostVO> getPostListByParams(Map<String, Object> params) {
        return postDAO.getPostListByParams(params);
    }
    
    public void savePost(PostVO vo) {
    	postDAO.savePost(vo);
    }
    
    @Override
    @Transactional
    public Integer savePost(PostVO vo, Post_FileVO postFilevo) {
    	// 1) 게시글 저장
    	Integer result = postDAO.savePost(vo);
    	
    	// 2) 파일 첨부된 상황
    	if(postFilevo != null) {
    		
    		Integer postId = postDAO.selectId();
    		postFilevo.setPost_id(postId); //포렌키 맺기
    		postFileDAO.insertPost_File(postFilevo);
    	}
    	return result;
    }
    
    @Override
    public PostVO getPostDetail(int post_id) {
    	
    	// 1)게시글 기본 정보 가져오기
    	PostVO post = postDAO.getPostDetail(post_id);
    	
    	 if (post == null) {
    	        return null; // 게시글이 없으면 null 반환
    	    }
    	 
    	// 2)첨부파일 목록 가져오기
    	List<Post_FileVO> fileList = postFileDAO.getFilesByPostId(post_id);
    	
    	if (fileList == null) {
    		fileList = new ArrayList<>();
    	}
    	
    	// 3) PostVO 안에 파일 리스트 넣기
    	post.setFileList(fileList);
    	
    	return post;
   
    }
    
    @Override
    public List<Post_FileVO> getFilesByPostId(int post_id) {
        return postFileDAO.getFilesByPostId(post_id);
    }

    
}
