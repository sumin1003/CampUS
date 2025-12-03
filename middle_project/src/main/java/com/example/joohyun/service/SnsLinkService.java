package com.example.joohyun.service;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SnsVO;

public interface SnsLinkService {
	
	/**
	 * [SNS 로그인] SNS 사용자 ID로 연동된 계정 찾기
	 * - OAuth 로그인 시도시, 이미 연동된 계정인지 확인합니다.
	 * @param snsType SNS 타입 (KAKAO, NAVER, GOOGLE)
	 * @param snsUserId SNS 고유 ID
	 * @return 연동된 Member 객체 또는 null
	 */
	MemberVO findMemberBySnsUser(String snsType, String snsUserId);
	
	/**
	 * [계정 연동] 일반 로그인 계정에 SNS 정보 연결
	 * - 기존 학번/비밀번호로 본인 인증 후, SNS_ID를 회원 정보에 업데이트합니다.
	 * @param userId 로그인 아이디 (학번/교직원 번호)
	 * @param password 비밀번호 (본인 인증용)
	 * @param snsId SNS 테이블 PK
	 * @return 연동 성공 여부
	 */
	boolean linkSnsToExistingAccount(String userId, String password, Long snsId);
	
	/**
	 * [회원 정보 조회] 로그인 ID(String)를 기반으로 회원 정보 조회
	 * - SNS 연동 성공 후, 갱신된 회원 정보를 세션에 저장하기 위해 사용됩니다.
	 * @param memberNumber 학번 또는 교직원 번호 (로그인 ID - String)
	 * @return Member 객체
	 */
	MemberVO findMemberByMemberNumber(String memberNumber);
	
	/**
	 * [연동 해제] 회원 계정에서 SNS_ID 정보 제거
	 * - 마이페이지 등에서 사용자가 SNS 연동을 해제할 때 사용됩니다.
	 * @param memberNumber 회원 PK (Long)
	 * @return 성공 여부
	 */
	boolean unlinkSns(Long memberNumber);
}