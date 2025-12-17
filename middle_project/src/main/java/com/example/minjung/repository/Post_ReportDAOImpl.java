package com.example.minjung.repository;

import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.minjung.domain.Post_ReportVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class Post_ReportDAOImpl implements Post_ReportDAO {
	
	@Autowired
	private SqlSessionTemplate sess;
	
	@Override
	public void insertReport(Post_ReportVO vo) {
		log.info("Post_ReportDAOImpl.insertReport 호출");
		log.info("신고 정보:{}", vo);
		
		// 실제 DB에 insert 실행!
		int result = sess.insert("com.example.minjung.repository.Post_ReportDAO.insertReport", vo);
		log.info("신고 저장 결과: {}", result);
	}

	@Override
	public List<Post_ReportVO> getReportedPostList() {
		return sess.selectList("com.example.minjung.repository.Post_ReportDAO.getReportedPostList");
	}

	@Override
	public int getRepostCount(int post_id) {
		return sess.selectOne("com.example.minjung.repository.Post_ReportDAO.getReporCount", post_id);
	}

	@Override
	public void deleteReportsByPostId(int post_id) {
		sess.delete("com.example.minjung.repository.Post_ReportDAO.deleteReportsByPostId", post_id);
		
	}
}
