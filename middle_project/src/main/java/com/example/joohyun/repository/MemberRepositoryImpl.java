package com.example.joohyun.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.joohyun.domain.CommentsVO;
import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.PostVO;

@Repository
public class MemberRepositoryImpl implements MemberRepository {

	private static final String NAMESPACE = "mappers.joohyunMapper.MemberMapper.";

	@Autowired
	private SqlSessionTemplate sqlSession;

	@Override
	public MemberVO findByMemberId(String memberId) {
		return sqlSession.selectOne(NAMESPACE + "findByMemberId", memberId);
	}

	@Override
	public MemberVO findByMemberNumber(Integer memberNumber) {
		return sqlSession.selectOne(NAMESPACE + "findByMemberNumber", memberNumber);
	}

	@Override
	public MemberVO findByMemberEmail(String memberEmail) {
		return sqlSession.selectOne(NAMESPACE + "findByMemberEmail", memberEmail);
	}

	@Override
	public MemberVO findBySnsId(Integer snsId) {
		return sqlSession.selectOne(NAMESPACE + "findBySnsId", snsId);
	}

	@Override
	public void save(MemberVO member) {
		sqlSession.insert(NAMESPACE + "save", member);
	}

	@Override
	public void updateNewMemberInfo(MemberVO member) {
		sqlSession.update(NAMESPACE + "updateNewMemberInfo", member);
	}

	@Override
	public void updateLoginInfo(MemberVO member) {
		sqlSession.update(NAMESPACE + "updateLoginInfo", member);
	}

	@Override
	public void updatePassword(MemberVO member) {
		sqlSession.update(NAMESPACE + "updatePassword", member);
	}

	@Override
	public void updateSnsInfo(MemberVO member) {
		sqlSession.update(NAMESPACE + "updateSnsInfo", member);
	}

	@Override
	public void updateSnsId(Integer memberNumber, Integer snsId) {
		Map<String, Object> param = new HashMap<>();
		param.put("memberNumber", memberNumber);
		param.put("snsId", snsId);
		sqlSession.update(NAMESPACE + "updateSnsId", param);
	}

	@Override
	public void update(MemberVO member) {
		sqlSession.update(NAMESPACE + "update", member);
	}

	@Override
	public void delete(Integer memberNumber) {
		sqlSession.delete(NAMESPACE + "delete", memberNumber);
	}

	// ⭐ 회원 탈퇴 (소프트 삭제)
	@Override
	public void withdrawMember(Integer memberNumber) {
		sqlSession.update(NAMESPACE + "withdrawMember", memberNumber);
	}

	// ⭐ 멘토-멘티 관계 해제
	@Override
	public void clearMentorRelations(Integer memberNumber) {
		sqlSession.update(NAMESPACE + "clearMentorRelations", memberNumber);
	}

	// 회원 탈퇴시 작성한 모든 게시글 삭제
	public void deletePostsByMemberNumber(Integer memberNumber) {
		sqlSession.delete(NAMESPACE + "deletePostsByMemberNumber", memberNumber);
	}

	// 회원 탈퇴시 작성한 모든 댓글 삭제
	public void deleteCommentsByMemberNumber(Integer memberNumber) {
		sqlSession.delete(NAMESPACE + "deleteCommentsByMemberNumber", memberNumber);
	}

	// ⭐ 내 활동 조회 관련 메서드 구현
	/**
	 * 내가 쓴 게시글 목록 조회 MyBatis Mapper에서 POST 테이블 조회 결과를 Map 형태로 반환
	 */
	@Override
	public List<Map<String, Object>> getMyPosts(Integer memberNumber) {
		return sqlSession.selectList(NAMESPACE + "getMyPosts", memberNumber);
	}

	// 내가 쓴 게시글 단일 조회
	@Override
	public PostVO findPostById(Integer postId) {
		return sqlSession.selectOne(NAMESPACE + "findPostById", postId);
	}

	// 내가 쓴 게시글 단일 삭제
	@Override
	public void deletePostById(Integer postId) {
		sqlSession.delete(NAMESPACE + "deletePostById", postId);
	}

	// 내가 쓴 게시글 다중 삭제
	@Override
	public void deleteSelectedPosts(List<Integer> postId) {
		sqlSession.delete(NAMESPACE + "deleteSelectedPosts", postId);
	}

	/**
	 * 내가 쓴 댓글 목록 조회 MyBatis Mapper에서 COMMENTS 테이블 조회 결과를 Map 형태로 반환
	 */
	@Override
	public List<Map<String, Object>> getMyComments(Integer memberNumber) {
		return sqlSession.selectList(NAMESPACE + "getMyComments", memberNumber);
	}

	@Override
	// 내가 쓴 댓글 단일 조회
	public CommentsVO findCommentById(Integer commentsId) {
		return sqlSession.selectOne(NAMESPACE + "findCommentById", commentsId);
	}

	// 내가 쓴 댓글 단일 삭제
	@Override
	public void deleteCommentById(Integer commentsId) {
		sqlSession.delete(NAMESPACE + "deleteCommentById", commentsId);
	}

	// 내가 쓴 댓글 다중 삭제
	@Override
	public void deleteSelectedComments(List<Integer> commentsId) {
		sqlSession.delete(NAMESPACE + "deleteSelectedComments", commentsId);
	}

	// 비밀번호 찾기 12/16

	// 아이디 + 이메일 동시에 일치하는 회원만 조회
	@Override
	public MemberVO findByIdAndEmail(String memberId, String email) {
		Map<String, Object> param = new HashMap<>();
		param.put("memberId", memberId);
		param.put("email", email);
		return sqlSession.selectOne(NAMESPACE + "findByIdAndEmail", param);
	}

	// 인증번호 생성
	@Override
	public void insertCode(String memberId, String code) {
		HashMap<String, Object> param = new HashMap<>();
		param.put("memberId", memberId);
		param.put("code", code);
		sqlSession.insert(NAMESPACE + "insertCode", param);
	}

	// 기존 인증번호 제거
	@Override
	public void deleteOld(String memberId) {
		sqlSession.delete(NAMESPACE + "deleteOld", memberId);
	}

	// 인증번호 검증
	@Override
	public Integer checkCode(String memberId, String code) {
		HashMap<String, Object> param = new HashMap<>();
		param.put("memberId", memberId);
		param.put("code", code);
		return sqlSession.selectOne(NAMESPACE + "checkCode", param);
	}

	// 비밀번호 변경
	@Override
	public void updatePasswordByMemberId(String memberId, String encodedPassword) {
		HashMap<String, Object> param = new HashMap<>();
		param.put("memberId", memberId);
		param.put("password", encodedPassword);
		sqlSession.update(NAMESPACE + "updatePasswordByMemberId", param);
	}

	// 교수 로그인시 헤더에 학과명 보이기
	public String selectMajorNameByMemberNumber(Integer memberNumber) {
		return sqlSession.selectOne(NAMESPACE + "selectMajorNameByMemberNumber", memberNumber);
	}
}