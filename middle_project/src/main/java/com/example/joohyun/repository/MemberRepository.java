package com.example.joohyun.repository;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.example.joohyun.domain.CommentsVO;
import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.PostVO;

public interface MemberRepository {

	/**
	 * ⭐ MEMBER_ID로 조회 (학생이 설정한 로그인 아이디) 예: "student001"
	 */
	MemberVO findByMemberId(String memberId);

	/**
	 * ⭐ MEMBER_NUMBER로 조회 (학번/교수코드/관리자코드 - PK) 예: 20210001, 10000001, 80000001
	 */
	MemberVO findByMemberNumber(Integer memberNumber);

	/**
	 * MEMBER_EMAIL로 조회
	 */
	MemberVO findByMemberEmail(String memberEmail);

	/**
	 * SNS_ID로 조회 (SNS 연동된 회원)
	 */
	MemberVO findBySnsId(Integer snsId);

	/**
	 * 새로운 회원 등록 (학적 초기 데이터 INSERT) - 학교에서 학생/교수/관리자 정보를 최초 등록할 때 사용
	 */
	void save(MemberVO member);

	/**
	 * ⭐ 회원가입 정보 UPDATE (학생이 회원가입할 때) - member_id (로그인 아이디) - member_password (암호화된
	 * 비밀번호) - member_email - member_phone
	 */
	void updateNewMemberInfo(MemberVO member);

	/**
	 * 일반 로그인 정보 UPDATE (SNS 계정에 아이디/비밀번호 추가)
	 */
	void updateLoginInfo(MemberVO member);

	/**
	 * SNS 정보 UPDATE (SNS 연동)
	 */
	void updateSnsInfo(MemberVO member);

	/**
	 * SNS_ID만 UPDATE (연동/해제)
	 */

	void updateSnsId(Integer memberNumber, Integer snsId);

	/**
	 * 회원 정보 전체 UPDATE
	 */
	void update(MemberVO member);

	/*
	 * 비밀번호 변경
	 */
	void updatePassword(MemberVO member);

	// ⭐ 회원 탈퇴 관련 메서드
	void withdrawMember(Integer memberNumber);

	void clearMentorRelations(Integer memberNumber);

	void delete(Integer memberNumber);

	void deletePostsByMemberNumber(Integer memberNumber);

	void deleteCommentsByMemberNumber(Integer memberNumber);

	// ⭐ 내 활동 조회 관련 메서드 추가

	// 내가 쓴 게시글 단일 조회
	PostVO findPostById(Integer postId);

	// 내가 쓴 게시글 목록 조회
	List<Map<String, Object>> getMyPosts(Integer memberNumber);

	// 내가 쓴 게시글 단일 삭제
	void deletePostById(Integer postId);

	// 내가 쓴 게시글 다중 삭제
	void deleteSelectedPosts(List<Integer> postId);

	// 내가 쓴 댓글 단일 조회
	CommentsVO findCommentById(Integer commentsId);

	// 내가 쓴 댓글 목록 조회
	List<Map<String, Object>> getMyComments(Integer memberNumber);

	// 내가 쓴 댓글 단일 삭제
	void deleteCommentById(Integer commentsId);

	// 내가 쓴 댓글 다중 삭제
	void deleteSelectedComments(List<Integer> commentsId);

	// 비밀번호 찾기 12/16

	//아이디 + 이메일 동시에 일치하는 회원만 조회
	MemberVO findByIdAndEmail(@Param("memberId") String memberId, @Param("email") String email);

	//인증번호 생성
	void insertCode(@Param("memberId") String memberId, @Param("code") String code);

	//기존 인증번호 제거
	void deleteOld(@Param("memberId") String memberId);

	//인증번호 검증
	Integer checkCode(@Param("memberId") String memberId, @Param("code") String code);

	//비밀번호 변경
	void updatePasswordByMemberId(@Param("memberId") String memberId, @Param("password") String encodedPassword);

	// 교수 로그인시 헤더에 학과명 보이기
	String selectMajorNameByMemberNumber(Integer memberNumber);
}