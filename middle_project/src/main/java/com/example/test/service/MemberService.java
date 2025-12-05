package com.example.test.service;

import com.example.test.domain.TestMemberVO;

public interface MemberService {

    // 1. 회원 정보 조회 및 중복 확인
    boolean isMemberIdAvailable(String memberId);
    boolean isEmailDuplicate(String email);
    boolean isMemberCodeAlreadyExists(Long memberNumber);
    TestMemberVO getMemberByMemberNumber(Long memberNumber);

    // 2. 회원 등록
    boolean registerMember(TestMemberVO member);
    boolean createFacultyAccount(TestMemberVO memberData, String initialPassword);

    // 3. 자체 로그인 (Spring Security 사용 시 불필요)
    TestMemberVO login(String memberId, String rawPassword);
    
    // 4. 회원정보 수정
    void updateMemberInfo(TestMemberVO member);
    
}
