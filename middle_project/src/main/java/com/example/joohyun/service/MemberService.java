package com.example.joohyun.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.repository.MemberRepository;
// import com.example.joohyun.repository.StudentRepository; // ❌ Student 테이블 삭제로 인해 삭제

/**
 * 회원 관련 비즈니스 로직을 처리하는 서비스 클래스 (Member 테이블 기반으로 통합)
 */
@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder; // ✅ 비밀번호 암호화를 위한 인코더 주입 (필수)
    // private final StudentRepository studentRepository; // ❌ StudentRepository 삭제

    // --------------------------------------------------------------------------------
    // 1. 회원 정보 조회 및 중복 확인
    // --------------------------------------------------------------------------------

    // true = 사용 가능, false = 이미 존재(중복)
    public boolean isMemberIdAvailable(String memberId) {
        MemberVO member = memberRepository.findByMemberId(memberId);
        return member == null;
    }
    
    /**
     * 이메일 중복 체크
     */
    public boolean isEmailDuplicate(String email) {
        MemberVO member = memberRepository.findByMemberEmail(email);
        return member != null;
    }

    /**
     * 회원 코드(학번/교수번호)로 회원 존재 여부 확인
     * (이전의 'isStudentAlreadyMember' 역할 대체)
     */
    public boolean isMemberCodeAlreadyExists(Long memberNumber) {
        // memberRepository.findByMemberNumber()는 MemberRepository에 정의되어 있어야 함
        MemberVO member = memberRepository.findByMemberNumber(memberNumber); 
        return member != null;
    }
    
    /**
     * 회원 코드(학번/교수번호)로 회원 정보 조회
     */
    public MemberVO getMemberByMemberNumber(Long memberNumber) {
        // findById 대신 findByMemberNumber 사용을 권장합니다. (PK가 Long 타입이므로 findById도 가능)
        return memberRepository.findByMemberNumber(memberNumber); 
    }

    // --------------------------------------------------------------------------------
    // 2. 회원 등록 및 관리
    // --------------------------------------------------------------------------------

    /**
     * 일반 회원가입 (학생이 직접 ID/PW를 입력하는 경우)
     * 입력된 비밀번호를 암호화하여 DB에 저장합니다.
     */
    @Transactional
    public boolean registerMember(MemberVO member) {
        try {
            // 1. 회원 코드(학번/교수번호) 중복 확인
            if (isMemberCodeAlreadyExists(member.getMember_number())) {
                System.err.println("이미 가입된 코드(학번/교수번호)입니다: " + member.getMember_number());
                return false;
            }

            // 2. 이메일 중복 확인
            if (isEmailDuplicate(member.getMember_email())) {
                System.err.println("이미 사용 중인 이메일입니다: " + member.getMember_email());
                return false;
            }
            
            // 3. ⭐️ 비밀번호 암호화 및 설정 (학생이 입력한 평문 비밀번호를 암호화)
            String rawPassword = member.getMember_password();
            String encryptedPassword = passwordEncoder.encode(rawPassword);
            member.setMember_password(encryptedPassword);

            // 4. 회원 등록
            memberRepository.save(member);
            System.out.println("회원가입 성공: " + member.getMember_number());
            return true;

        } catch (Exception e) {
            System.err.println("회원가입 실패: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * 👨‍🏫 교수/관리자 초기 계정 생성 (학교 부여 비밀번호를 DB에 암호화하여 저장)
     * 이 메서드는 관리자 페이지 등에서 초기 계정을 일괄 등록할 때 사용됩니다.
     */
    @Transactional
    public boolean createFacultyAccount(MemberVO memberData, String initialPassword) {
        try {
            // 1. 코드 중복 확인
            if (isMemberCodeAlreadyExists(memberData.getMember_number())) {
                System.err.println("이미 존재하는 교수/관리자 코드입니다: " + memberData.getMember_number());
                return false;
            }
            
            // 2. ⭐️ 초기 비밀번호 암호화 및 설정 (학교에서 부여한 평문 비밀번호를 암호화)
            String encryptedPassword = passwordEncoder.encode(initialPassword);
            memberData.setMember_password(encryptedPassword); 
            
            // 3. 회원 등록
            memberRepository.save(memberData);
            System.out.println("교수/관리자 계정 생성 성공: " + memberData.getMember_number());
            return true;
            
        } catch (Exception e) {
            System.err.println("교수/관리자 계정 생성 실패: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    // --------------------------------------------------------------------------------
    // 3. 자체 로그인 로직 (Spring Security 사용 시 불필요)
    // --------------------------------------------------------------------------------

    /**
     * 로그인 처리 (Spring Security가 아닌 자체 인증 로직 사용 시)
     * Spring Security를 사용 중이므로 이 메서드는 사용되지 않거나, 
     * LoginServiceImpl로 분리되어야 합니다.
     * 여기서는 참고용으로만 남겨두며, 비밀번호 비교에 PasswordEncoder를 사용하도록 수정했습니다.
     */
    public MemberVO login(String memberId, String rawPassword) {
        // 현재 로직은 이메일로 조회한다고 가정
        MemberVO member = memberRepository.findByMemberEmail(memberId); 
        
        if (member == null) {
            System.out.println("존재하지 않는 계정: " + memberId);
            return null;
        }

        // ⭐️ 암호화된 비밀번호와 입력된 평문 비밀번호 비교
        if (member.getMember_password() != null && passwordEncoder.matches(rawPassword, member.getMember_password())) {
            System.out.println("로그인 성공: " + memberId);
            return member;
        } else {
            System.out.println("비밀번호 불일치: " + memberId);
            return null;
        }
    }
}