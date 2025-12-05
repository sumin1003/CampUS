package com.example.test.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.test.domain.TestMemberVO;
import com.example.test.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

	@Autowired
	private MemberRepository memberRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;


    @Override
    public boolean isMemberIdAvailable(String memberId) {
        return memberRepository.findByMemberId(memberId) == null;
    }

    @Override
    public boolean isEmailDuplicate(String email) {
        return memberRepository.findByMemberEmail(email) != null;
    }

    @Override
    public boolean isMemberCodeAlreadyExists(Long memberNumber) {
        return memberRepository.findByMemberNumber(memberNumber) != null;
    }

    @Override
    public TestMemberVO getMemberByMemberNumber(Long memberNumber) {
        return memberRepository.findByMemberNumber(memberNumber);
    }

    @Override
    @Transactional
    public boolean registerMember(TestMemberVO member) {
        try {
            // 1️⃣ 학번/회원 코드 중복 확인 및 이메일 중복 확인
            if (isMemberCodeAlreadyExists(member.getMember_number()) || isEmailDuplicate(member.getMember_email())) {
                return false;
            }

            // 2️⃣ 비밀번호 암호화
            String encryptedPassword = passwordEncoder.encode(member.getMember_password());
            member.setMember_password(encryptedPassword);

            // 3️⃣ 회원 저장
            memberRepository.save(member);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    @Transactional
    public boolean createFacultyAccount(TestMemberVO memberData, String initialPassword) {
        try {
            if (isMemberCodeAlreadyExists(memberData.getMember_number())) return false;
            memberData.setMember_password(passwordEncoder.encode(initialPassword));
            memberRepository.save(memberData);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public TestMemberVO login(String memberId, String rawPassword) {
        TestMemberVO member = memberRepository.findByMemberEmail(memberId);
        if (member != null && passwordEncoder.matches(rawPassword, member.getMember_password())) {
            return member;
        }
        return null;
    }
    
    @Override
    @Transactional
    public void updateMemberInfo(TestMemberVO member) {
        // 1. DB에서 기존 회원 조회 (PK로 찾기)
        TestMemberVO existingMember = memberRepository.findByMemberNumber(member.getMember_number());
        System.out.println("회원정보 수정 할 회원 : "+ existingMember.toString());
        if (existingMember != null) {
            // 2. 수정 가능한 필드만 업데이트
            existingMember.setMember_email(member.getMember_email());
            existingMember.setMember_phone(member.getMember_phone());
            // 3. save 호출하면 JPA 기준으로 업데이트됨
            memberRepository.updateNewMemberInfo(existingMember);
        }
        System.out.println("회원정보 수정 완료");
    }
}
