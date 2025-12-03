package com.example.joohyun.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.joohyun.domain.MemberVO;

@Mapper
public interface MemberRepository {

    /**
     * ⭐ MEMBER_ID로 조회 (학생이 설정한 로그인 아이디)
     * 예: "student001"
     */
    MemberVO findByMemberId(String memberId);

    /**
     * ⭐ MEMBER_NUMBER로 조회 (학번/교수코드/관리자코드 - PK)
     * 예: 20210001, 10000001, 80000001
     */
    MemberVO findByMemberNumber(Long memberNumber);

    /**
     * MEMBER_EMAIL로 조회
     */
    MemberVO findByMemberEmail(String memberEmail);

    /**
     * SNS_ID로 조회 (SNS 연동된 회원)
     */
    MemberVO findBySnsId(Long snsId);

    /**
     * 새로운 회원 등록 (학적 초기 데이터 INSERT)
     * - 학교에서 학생/교수/관리자 정보를 최초 등록할 때 사용
     */
    void save(MemberVO member);
        
    /**
     * ⭐ 회원가입 정보 UPDATE (학생이 회원가입할 때)
     * - member_id (로그인 아이디)
     * - member_password (암호화된 비밀번호)
     * - member_email
     * - member_phone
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
    void updateSnsId(@Param("memberNumber") Long memberNumber,
                     @Param("snsId") Long snsId);

    /**
     * 회원 정보 전체 UPDATE
     */
    void update(MemberVO member);

    /**
     * 회원 탈퇴
     */
    void delete(Long memberNumber);
}