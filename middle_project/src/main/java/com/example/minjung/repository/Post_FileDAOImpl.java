package com.example.minjung.repository;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.minjung.domain.Post_FileVO;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@Repository
public class Post_FileDAOImpl implements Post_FileDAO{

	@Autowired
	private SqlSessionTemplate sess;
	
    @Override
    public void insertPost_File(Post_FileVO vo) {
    	log.info("===> Post_FileDAOImpl.insertPost_File 호출");
        log.info("파일 정보: {}", vo);
        
        if (vo.getPost_id() == null) {
        	log.error("===> POST_ID가 NULL입니다!");
        	throw new RuntimeException("POST_ID가 설정되지 않았습니다.");
    }
        
        int result = sess.insert("com.example.minjung.repository.Post_FileDAO.insertPost_File", vo);
        log.info("===> insertPost_File 결과: {}", result);
    }   
	
	@Override
	public Post_FileVO selectPost_File(Post_FileVO vo) {
		return sess.selectOne("com.example.minjung.repository.Post_FileDAO.selectPost_File", vo);
	}
	
	
	//게시글의 모든 첨부파일 조회
	@Override
	public List<Post_FileVO> getFilesByPostId(int post_id){
		
		return sess.selectList(
				"com.example.minjung.repository.Post_FileDAO.getFilesByPostId",
				post_id
		);
	}
	
	@Override
	public void deletePost_File(int file_id) {
		sess.delete("com.example.minjung.repository.Post_FileDAO.deletePost_File", file_id);
		log.info("===> Mybatis deletePost_File() 호출");
	}

}
