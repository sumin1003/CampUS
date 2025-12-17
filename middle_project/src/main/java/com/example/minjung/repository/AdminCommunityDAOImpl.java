package com.example.minjung.repository;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.minjung.domain.Post_ReportVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class AdminCommunityDAOImpl implements AdminCommunityDAO {

	@Autowired
	private SqlSession sess;
	
	private static final String NAMESPACE = "com.example.minjung.mapper.AdminCommunityMapper";
	
	@Override
	public List<Post_ReportVO> getReportedPostList() {
		log.info("===> DAO: 신고된 게시글 목록 조회");
		return sess.selectList(NAMESPACE + ".getReportedPostList");
	}

	@Override
	public void deleteReportsByPostId(int post_id) {
		log.info("===> DAO: 신고 내역 삭제 - post_id={}", post_id);
		sess.delete(NAMESPACE + ".deleteReportsByPostId", post_id);
	}

	@Override
	public void deletePost(int post_id) {
		log.info("===> DAO: 게시글 삭제 - post_id={}", post_id);
		sess.delete(NAMESPACE + ".deletePost", post_id);
	}

	@Override
	public void deleteCommentsByPostId(int post_id) {
		log.info("===> DAO: 댓글 삭제 - post_id={}", post_id);
		sess.delete(NAMESPACE + ".deleteCommentsByPostId", post_id);
	}

	@Override
	public void deletePostFilesByPostId(int post_id) {
		log.info("===> DAO: 게시글 파일 삭제 - post_id={}", post_id);
		sess.delete(NAMESPACE + ".deletePostFilesByPostId", post_id);
	}
	
	

}
