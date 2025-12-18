package com.example.joohyun.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.repository.MemberRepository;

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
    public MemberVO authenticate(String memberId, String rawPassword) {

        System.out.println("=== 인증 시작 ===");
        System.out.println("입력된 Member_id: " + memberId);

        // Member 조회
        MemberVO member = memberRepository.findByMemberId(memberId);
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
    
    public MemberVO getMemberByMemberId(String memberId) {
    	return memberRepository.findByMemberId(memberId);

    }
    
    public MemberVO getMemberBySnsId(Integer snsId) {
    	return memberRepository.findBySnsId(snsId);
    }
    
    public MemberVO getMemberByMemberNumber(Integer memberNumber) {
    	return memberRepository.findByMemberNumber(memberNumber);
    }
       
    // 교수 로그인시 헤더에 학과명 보이기
    public String getMajorNameByMemberNumber(Integer memberNumber) {
        return memberRepository.selectMajorNameByMemberNumber(memberNumber);
    }
}    