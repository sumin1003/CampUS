package com.example.joohyun.service;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SnsVO;
import com.example.joohyun.repository.MemberRepository;
import com.example.joohyun.repository.SnsRepository;

@Service
public class SignupServiceImpl implements SignupService {

    private PasswordEncoder passwordEncoder;
    private MemberRepository memberRepository;
    private SnsRepository snsRepository;

    @Autowired
    public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Autowired
    public void setMemberRepository(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }
    
    @Autowired
    public void setSnsRepository(SnsRepository snsRepository) {
        this.snsRepository = snsRepository;
    }

    /**
     * 학번과 이름으로 학생 존재 여부 확인
     */
    @Override
    public boolean verifyStudentExists(Integer memberNumber, String memberName) {
        System.out.println("=== 학생 정보 검증 시작 ===");
        System.out.println("입력된 학번: " + memberNumber);
        System.out.println("입력된 이름: " + memberName);
        
        MemberVO member = memberRepository.findByMemberNumber(memberNumber);
        
        if (member == null) {
            System.out.println("❌ 해당 학번이 학적 DB에 존재하지 않습니다");
            return false;
        }
        
        if (!"STUDENT".equals(member.getMember_role())) {
            System.out.println("❌ 해당 계정은 학생이 아닙니다. 권한: " + member.getMember_role());
            return false;
        }
        
        if (!memberName.equals(member.getMember_name())) {
            System.out.println("❌ 이름이 일치하지 않습니다. DB: " + member.getMember_name());
            return false;
        }
        
        System.out.println("✅ 학생 정보 검증 성공");
        return true;
    }
    
    public boolean isIdDuplicate(String memberId) {
    	MemberVO member = memberRepository.findByMemberId(memberId);
    	return (member != null);
    }

    /**
     * 이미 회원가입 완료 여부 확인 (비밀번호 설정 여부)
     */
    @Override
    public boolean isAlreadyRegistered(Integer memberNumber) {
        MemberVO member = memberRepository.findByMemberNumber(memberNumber);
        
        if (member == null) {
            return false;
        }
        
        boolean hasPassword = (member.getMember_password() != null && 
                               !member.getMember_password().isEmpty());
        
        System.out.println("회원번호 " + memberNumber + " 가입 완료 여부: " + hasPassword);
        return hasPassword;
    }

    /**
     * 이메일 중복 확인
     */
    @Override
    public boolean isEmailDuplicate(String email) {
        MemberVO member = memberRepository.findByMemberEmail(email);
        boolean isDuplicate = (member != null);
        System.out.println("이메일 " + email + " 중복 여부: " + isDuplicate);
        return isDuplicate;
    }
    
    /**
     * 학번으로 Member 조회
     */
    @Override
    public MemberVO getMemberByMemberNumber(Integer memberNumber) {
        System.out.println("🔍 학번으로 Member 조회: " + memberNumber);
        return memberRepository.findByMemberNumber(memberNumber);
    }
    
    /**
     * ⭐ 최종 회원가입 처리 (UPDATE 방식)
     * 기존 학적 레코드에 로그인 정보(아이디, 비밀번호, 이메일, 전화번호)를 추가
     */
    @Override
    @Transactional
    public void registerNewMember(MemberVO newMember) {
        System.out.println("=== 회원가입 정보 UPDATE 시작 ===");
        
        Integer memberNumber = newMember.getMember_number();
        
        // 1. 기존 학적 정보 레코드 조회
        MemberVO existingMember = memberRepository.findByMemberNumber(memberNumber);
        
        if (existingMember == null) {
            throw new RuntimeException("회원 정보를 찾을 수 없습니다: " + memberNumber);
        }
        
        System.out.println("기존 회원 정보:");
        System.out.println("  - member_number: " + existingMember.getMember_number());
        System.out.println("  - member_name: " + existingMember.getMember_name());
        System.out.println("  - member_role: " + existingMember.getMember_role());
        System.out.println("  - member_password: " + (existingMember.getMember_password() == null ? "없음" : "있음"));
        
        // 2. 새로운 로그인 정보 설정
        existingMember.setMember_id(newMember.getMember_id());               // 로그인 아이디
        existingMember.setMember_password(passwordEncoder.encode(newMember.getMember_password())); // 비밀번호 암호화
        existingMember.setMember_email(newMember.getMember_email());         // 이메일
        existingMember.setMember_phone(newMember.getMember_phone());         // 전화번호
        
        System.out.println("업데이트할 정보:");
        System.out.println("  - member_id: " + existingMember.getMember_id());
        System.out.println("  - member_email: " + existingMember.getMember_email());
        System.out.println("  - member_phone: " + existingMember.getMember_phone());
        System.out.println("  - member_password: (암호화됨)");
        
        // 3. UPDATE 실행
        memberRepository.updateNewMemberInfo(existingMember);
        
        System.out.println("✅ 회원가입 정보 UPDATE 완료");
    }

    // --- SNS 관련 로직 (기존 유지) ---

    @Override
    @Transactional
    public void registerWithSns(Integer memberNumber, Integer snsId, String email) {
        System.out.println("=== SNS 회원가입 처리 시작 ===");
        
        MemberVO member = memberRepository.findByMemberNumber(memberNumber);
        
        if (member == null) {
            throw new RuntimeException("회원 정보를 찾을 수 없습니다: " + memberNumber);
        }
        
        member.setSns_id(snsId);
        
        if (email != null && !email.isEmpty()) {
            member.setMember_email(email);
        }
        
        memberRepository.updateSnsInfo(member);
        
        System.out.println("✅ SNS 회원가입 완료");
    }
    
    @Override
    @Transactional
    public SnsVO saveSnsTemporary(String snsType, String snsUserId, String email, Map<String, Object> attributes) {
        System.out.println("=== SNS 임시 레코드 INSERT 시작 ===");
        
        SnsVO sns = new SnsVO();
        sns.setSns_type(snsType);
        sns.setSns_user_id(snsUserId);
        sns.setSns_email(email);
        
        snsRepository.save(sns); 
        
        System.out.println("✅ SNS 임시 레코드 INSERT 완료. SnsId: " + sns.getSns_id());
        return sns;
    }
}