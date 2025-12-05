package com.example.test.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.test.domain.TestMemberVO;
import com.example.test.repository.MemberRepository;

@Service
public class LoginServiceImpl implements LoginService {

    private MemberRepository memberRepository;
    private PasswordEncoder passwordEncoder; 
    
    @Autowired
    public void setMemberRepository(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Autowired
    public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * 사용자 인증 수행 (일반 로그인)
     */
    @Override
    public TestMemberVO authenticate(String memberId, String rawPassword) {

        System.out.println("=== 인증 시작 ===");
        System.out.println("입력된 Member_id: " + memberId);

        // Member 조회
        TestMemberVO member = memberRepository.findByMemberId(memberId);
        if (member == null) {
            System.out.println("회원 정보 없음");
            return null;
        }

        // 비밀번호 비교
        boolean isMatch = passwordEncoder.matches(rawPassword, member.getMember_password());
        if (!isMatch) {
            System.out.println("비밀번호 불일치");
            return null;
        }

        System.out.println("인증 성공");
        return member;
    }
    
    public TestMemberVO getMemberByMemberId(String memberId) {
    	return memberRepository.findByMemberId(memberId);

    }
    
    public TestMemberVO getMemberBySnsId(Long snsId) {
    	return memberRepository.findBySnsId(snsId);
    }
    
    public TestMemberVO getMemberByMemberNumber(long memberNumber) {
    	return memberRepository.findByMemberNumber(memberNumber);
    }
       
}    