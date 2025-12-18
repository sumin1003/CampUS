package com.example.joohyun.service;

import com.example.joohyun.domain.MemberVO;

public interface LoginService {
    
    /**
     * 사용자 ID와 평문 비밀번호를 받아 인증을 시도하고, 성공하면 Member 객체를 반환
     * @param userId 사용자가 입력한 아이디 (MEMBER_ID)
     * @param password 사용자가 입력한 비밀번호 (평문)
     * @return 인증 성공 시 Member 객체, 실패 시 null
     */
    MemberVO authenticate(String memberId, String password);
    
    /**
     * 사용자 ID만으로 Member 객체를 조회
     * @param userId 사용자 아이디 (인증된 상태)
     * @return Member 객체
     */
    MemberVO getMemberByMemberId(String memberId);
    
    /**
     * SNS ID로 Member 객체 조회 (OAuth2 로그인용)
     * @param snsId SNS 테이블의 PK
     * @return Member 객체 (없으면 null)
     */
    MemberVO getMemberBySnsId(Integer snsId);
    
    MemberVO getMemberByMemberNumber(Integer memberNumber);
    
    // 교수 로그인시 헤더에 학과명 보이기
    String getMajorNameByMemberNumber(Integer memberNumber);
}