package com.example.test.repository;

import com.example.test.domain.TestMemberVO;

public interface MemberRepository {
    TestMemberVO findByMemberId(String memberId);
    TestMemberVO findByMemberNumber(Long memberNumber);
    TestMemberVO findByMemberEmail(String memberEmail);
    TestMemberVO findBySnsId(Long snsId);

    void save(TestMemberVO member);
    void updateNewMemberInfo(TestMemberVO member);
    void updateLoginInfo(TestMemberVO member);
    void updateSnsInfo(TestMemberVO member);
    void updateSnsId(Long memberNumber, Long snsId);
    void update(TestMemberVO member);
    void delete(Long memberNumber);
}
