package com.example.joohyun.service;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.repository.MemberRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class LocalUserDetailsService implements UserDetailsService {

    private final MemberRepository memberRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        System.out.println("=== 🔍 Spring Security 인증 시작 ===");
        System.out.println("입력된 username: " + username);
        
        MemberVO member = null;

        // 1. **MEMBER_ID로 조회 시도 (학생 로그인용 아이디)**
        member = memberRepository.findByMemberId(username);
        System.out.println("member_id로 조회 결과: " + (member != null ? "발견" : "없음"));

        // 2. **찾지 못했으면, MEMBER_NUMBER(학번/교수코드)로 조회 시도**
        if (member == null) {
            try {
            	Integer memberNumber = Integer.parseInt(username);
                member = memberRepository.findByMemberNumber(memberNumber);
                System.out.println("member_number로 조회 결과: " + (member != null ? "발견" : "없음"));
            } catch (NumberFormatException e) {
                // 숫자가 아니면 무시
            }
        }

        // 3. **회원을 찾지 못한 경우**
        if (member == null) {
            System.out.println("❌ 회원을 찾을 수 없습니다: " + username);
            throw new UsernameNotFoundException("등록된 로그인 정보를 찾을 수 없습니다: " + username);
        }
        
        System.out.println("✅ 회원 발견: " + member.getMember_name());
        System.out.println("   - member_number: " + member.getMember_number());
        System.out.println("   - member_id: " + member.getMember_id());
        System.out.println("   - member_role: " + member.getMember_role());
        
        // 4. **비밀번호 설정 여부 확인**
        if (member.getMember_password() == null || member.getMember_password().isEmpty()) {
            System.out.println("❌ 비밀번호가 설정되지 않음 (미가입 상태)");
            throw new UsernameNotFoundException("비밀번호가 설정되지 않아 로그인할 수 없습니다.");
        }

        // 5. 권한(ROLE) 정보 생성
        String authority = "ROLE_" + member.getMember_role().toUpperCase();
        
        System.out.println("✅ 인증 준비 완료");
        System.out.println("   - Principal(식별자): " + member.getMember_number());
        System.out.println("   - 권한: " + authority);
        
        // 6. ⭐ Principal은 member_number를 String으로 반환
        return new org.springframework.security.core.userdetails.User(
            String.valueOf(member.getMember_number()), // Principal (식별자)
            member.getMember_password(),                // 비밀번호
            Collections.singletonList(new SimpleGrantedAuthority(authority))
        );
    }
}