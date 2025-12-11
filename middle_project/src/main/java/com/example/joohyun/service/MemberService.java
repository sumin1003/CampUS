package com.example.joohyun.service;

import com.example.joohyun.domain.MemberVO;

public interface MemberService {

    // 1. 회원 정보 조회 및 중복 확인
    boolean isMemberIdAvailable(String memberId);
    boolean isEmailDuplicate(String email);
    boolean isMemberCodeAlreadyExists(Integer memberNumber);
    MemberVO getMemberByMemberNumber(Integer memberNumber);

    // 2. 회원 등록
    boolean registerMember(MemberVO member);
    boolean createFacultyAccount(MemberVO memberData, String initialPassword);

    // 3. 자체 로그인 (Spring Security 사용 시 불필요)
    MemberVO login(String memberId, String rawPassword);
    
    // 4. 회원정보 수정
    void updateLoginInfo(MemberVO member);
    
    // 5. 비밀번호 변경
    void updatePassword(MemberVO member, String newPassword);
    
    // 6. ⭐ 회원 탈퇴
    void withdrawMember(Integer memberNumber);
}