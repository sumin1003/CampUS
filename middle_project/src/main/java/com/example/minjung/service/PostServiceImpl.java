package com.example.minjung.service;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.minjung.domain.PostVO;
import com.example.minjung.domain.Post_FileVO;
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

	// 게시글만 저장 (파일 없을 때)
	public Integer savePost(PostVO vo) {
		log.info("게시글 저장: {}", vo);
		postDAO.savePost(vo);
		return postDAO.selectId(); // 저장된 게시글 ID 반환
	}

	// 파일 정보만 저장하는 메서드
	public void savePostFile(Post_FileVO fileVO) {
		postFileDAO.insertPost_File(fileVO);
	}

	// 마지막 생성된 POST_ID 조회
	public Integer selectId() {
		return postDAO.selectId();
	}

	// 게시글 + 파일 함께 저장 (트랜잭션)
	@Override
	@Transactional
	public Integer savePost(PostVO vo, Post_FileVO postFilevo) {
		log.info("===> PostServiceImpl.savePost 시작");

		// 1) 게시글 저장
		log.info("게시글 저장 전: {}", vo);
		postDAO.savePost(vo);

		// 2) 방금 저장한 게시글의 ID 가져오기
		Integer postId = postDAO.selectId();
		log.info("생성된 POST_ID: {}", postId);

		if (postId == null) {
			log.error("===> POST_ID 조회 실패!");
			throw new RuntimeException("POST_ID를 가져올 수 없습니다.");
		}

		// 3) 파일 첨부된 상황
		if (postFilevo != null) {
			log.info("===> 파일 정보 DB 저장 시작");
			postFilevo.setPost_id(postId); // 포렌키 맺기
			log.info("파일 정보 저장: {}", postFilevo);
			postFileDAO.insertPost_File(postFilevo);
			log.info("===> 파일 정보 DB 저장 완료");
		} else {
			log.info("===> 첨부파일 없음");
		}

		log.info("===> PostServiceImpl.savePost 완료");
		return postId;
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

		log.info("===> post_id={}, 첨부파일 개수={}", post_id, fileList.size());

		// 3) PostVO 안에 파일 리스트 넣기
		post.setFileList(fileList);

		return post;

	}

	@Override
	public List<Post_FileVO> getFilesByPostId(int post_id) {
		return postFileDAO.getFilesByPostId(post_id);
	}

	// 게시글 수정
	@Override
	@Transactional
	public void updatePost(PostVO vo) {
		log.info("===> 게시글 수정: post_id={}", vo.getPost_id());
		postDAO.updatePost(vo);
	}

	// 게시글 삭제
	@Override
	@Transactional
	public void deletePost(int post_id) {
		log.info("===> 게시글 삭제: post_id={}", post_id);

		// 1) 첨부파일 먼저 삭제
		List<Post_FileVO> files = postFileDAO.getFilesByPostId(post_id);
		for (Post_FileVO file : files) {
			// 실제 파일 삭제
			File physicalFile = new File(file.getPost_file_savepath());
			if (physicalFile.exists()) {
				physicalFile.delete();
				log.info("파일 삭제: {}", file.getPost_file_savepath());
			}
			// DB에서 삭제
			postFileDAO.deletePost_File(file.getPost_file_id());
		}

		// 2) 게시글 삭제
		postDAO.deletePost(post_id);
	}

	// 파일 삭제
	@Override
	public void deletePostFile(int file_id) {
		log.info("===> 파일 삭제: file_id={}", file_id);

		Post_FileVO fileVO = new Post_FileVO();
		fileVO.setPost_file_id(file_id);
		Post_FileVO file = postFileDAO.selectPost_File(fileVO);

		if (file != null) {
			// 실제 파일 삭제
			File physicalFile = new File(file.getPost_file_savepath());
			if (physicalFile.exists()) {
				physicalFile.delete();
			}
			// DB에서 삭제
			postFileDAO.deletePost_File(file_id);
		}
	}

	@Override
	public boolean toggleLike(int post_id, int member_number) {

log.info("===> Service: 좋아요 토글 - post_id={}, member_number={}", post_id, member_number);
		
		// 1. 좋아요 확인용 Map 생성
		Map<String, Object> param = new HashMap<>();
		param.put("post_id", post_id);
		param.put("member_number", member_number);

		int exists = postDAO.checkLikeExists(param);

		if (exists > 0) {
			// 이미 좋아요 → 취소
			log.info("===> 좋아요 취소");
			postDAO.deleteLike(param);
			postDAO.decreaseLike(post_id);  // ⭐ int로 전달
			return false;
		} else {
			// 좋아요 추가
			log.info("===> 좋아요 추가");
			postDAO.insertLike(param);
			postDAO.increaseLike(post_id);  // ⭐ int로 전달
			return true;
		}
	}

	@Override
	public boolean checkLikeExists(int post_id, int member_number) {
	    log.info("===> Service: 좋아요 확인 - post_id={}, member_number={}", post_id, member_number);
		
		Map<String, Object> param = new HashMap<>();
	    param.put("post_id", post_id);
	    param.put("member_number", member_number);

	    int count = postDAO.checkLikeExists(param);
	    return count > 0;
	}

	@Override
	public void updateViewCount(int post_id) {
	    log.info("===> 조회수 증가: post_id={}", post_id);
	    postDAO.updateViewCount(post_id);
	}

}
