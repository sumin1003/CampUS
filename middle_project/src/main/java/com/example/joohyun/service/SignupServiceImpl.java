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

import lombok.extern.slf4j.Slf4j;

@Slf4j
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
        log.info("=== 학생 정보 검증 시작 ===");
        log.info("입력된 학번: {}", memberNumber);
        log.info("입력된 이름: {}", memberName);
        
        MemberVO member = memberRepository.findByMemberNumber(memberNumber);
        
        if (member == null) {
            log.warn("❌ 해당 학번이 학적 DB에 존재하지 않습니다");
            return false;
        }
        
        if (!"STUDENT".equals(member.getMember_role())) {
            log.warn("❌ 해당 계정은 학생이 아닙니다. 권한: {}", member.getMember_role());
            return false;
        }
        
        if (!memberName.equals(member.getMember_name())) {
            log.warn("❌ 이름이 일치하지 않습니다. DB: {}", member.getMember_name());
            return false;
        }
        
        log.info("✅ 학생 정보 검증 성공");
        return true;
    }
    
    @Override
    public boolean isIdDuplicate(String memberId) {
        MemberVO member = memberRepository.findByMemberId(memberId);
        return (member != null);
    }

    /**
     * ⭐ 이미 회원가입 완료 여부 확인 (비밀번호 설정 여부)
     * 수정: 탈퇴한 회원은 재가입 가능하도록 체크
     */
    @Override
    public boolean isAlreadyRegistered(Integer memberNumber) {
        MemberVO member = memberRepository.findByMemberNumber(memberNumber);
        
        if (member == null) {
            return false;
        }
        
        // ⭐ 탈퇴한 회원은 미가입 상태로 간주
        if ("DELETED".equals(member.getMember_condition())) {
            log.info("탈퇴한 회원 - 재가입 가능: {}", memberNumber);
            return false;
        }
        
        boolean hasPassword = (member.getMember_password() != null && 
                               !member.getMember_password().isEmpty());
        
        log.info("회원번호 {} 가입 완료 여부: {}", memberNumber, hasPassword);
        return hasPassword;
    }

    /**
     * 이메일 중복 확인
     */
    @Override
    public boolean isEmailDuplicate(String email) {
        MemberVO member = memberRepository.findByMemberEmail(email);
        
        // ⭐ 탈퇴한 회원의 이메일은 중복으로 간주하지 않음
        if (member != null && "DELETED".equals(member.getMember_condition())) {
            log.info("탈퇴한 회원의 이메일 - 사용 가능: {}", email);
            return false;
        }
        
        boolean isDuplicate = (member != null);
        log.info("이메일 {} 중복 여부: {}", email, isDuplicate);
        return isDuplicate;
    }
    
    /**
     * 학번으로 Member 조회
     */
    @Override
    public MemberVO getMemberByMemberNumber(Integer memberNumber) {
        log.info("🔍 학번으로 Member 조회: {}", memberNumber);
        return memberRepository.findByMemberNumber(memberNumber);
    }
    
    /**
     * ⭐ 최종 회원가입 처리 (UPDATE 방식)
     * 수정: 탈퇴한 회원인 경우 재활성화 처리
     */
    @Override
    @Transactional
    public void registerNewMember(MemberVO newMember) {
        log.info("=== 회원가입 정보 UPDATE 시작 ===");
        
        Integer memberNumber = newMember.getMember_number();
        
        // 1. 기존 학적 정보 레코드 조회
        MemberVO existingMember = memberRepository.findByMemberNumber(memberNumber);
        
        if (existingMember == null) {
            throw new RuntimeException("회원 정보를 찾을 수 없습니다: " + memberNumber);
        }
        
        log.info("기존 회원 정보:");
        log.info("  - member_number: {}", existingMember.getMember_number());
        log.info("  - member_name: {}", existingMember.getMember_name());
        log.info("  - member_role: {}", existingMember.getMember_role());
        log.info("  - member_condition: {}", existingMember.getMember_condition());
        log.info("  - member_password: {}", (existingMember.getMember_password() == null ? "없음" : "있음"));
        
        // ⭐ 2. 탈퇴한 회원인 경우 재활성화 처리
        if ("DELETED".equals(existingMember.getMember_condition())) {
            log.info("⚠️ 탈퇴한 회원 재가입 처리");
            
            // MEMBER_CONDITION을 NULL 또는 정상 상태로 변경
            existingMember.setMember_condition(null);
            
            log.info("✅ 회원 상태 재활성화 완료");
        }
        
        // 3. 새로운 로그인 정보 설정
        existingMember.setMember_id(newMember.getMember_id());
        existingMember.setMember_password(passwordEncoder.encode(newMember.getMember_password()));
        existingMember.setMember_email(newMember.getMember_email());
        existingMember.setMember_phone(newMember.getMember_phone());
        
        log.info("업데이트할 정보:");
        log.info("  - member_id: {}", existingMember.getMember_id());
        log.info("  - member_email: {}", existingMember.getMember_email());
        log.info("  - member_phone: {}", existingMember.getMember_phone());
        log.info("  - member_password: (암호화됨)");
        
        // 4. UPDATE 실행
        memberRepository.updateNewMemberInfo(existingMember);
        
        log.info("✅ 회원가입 정보 UPDATE 완료");
    }

    // --- SNS 관련 로직 (기존 유지) ---

    @Override
    @Transactional
    public void registerWithSns(Integer memberNumber, Integer snsId, String email) {
        log.info("=== SNS 회원가입 처리 시작 ===");
        
        MemberVO member = memberRepository.findByMemberNumber(memberNumber);
        
        if (member == null) {
            throw new RuntimeException("회원 정보를 찾을 수 없습니다: " + memberNumber);
        }
        
        member.setSns_id(snsId);
        
        if (email != null && !email.isEmpty()) {
            member.setMember_email(email);
        }
        
        memberRepository.updateSnsInfo(member);
        
        log.info("✅ SNS 회원가입 완료");
    }
    
    @Override
    @Transactional
    public SnsVO saveSnsTemporary(String snsType, String snsUserId, String email, Map<String, Object> attributes) {
        log.info("=== SNS 임시 레코드 INSERT 시작 ===");
        
        SnsVO sns = new SnsVO();
        sns.setSns_type(snsType);
        sns.setSns_user_id(snsUserId);
        sns.setSns_email(email);
        
        snsRepository.save(sns); 
        
        log.info("✅ SNS 임시 레코드 INSERT 완료. SnsId: {}", sns.getSns_id());
        return sns;
    }
}