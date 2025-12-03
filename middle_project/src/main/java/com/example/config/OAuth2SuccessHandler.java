package com.example.config;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken; // ✅ 추가
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority; // ✅ 추가
import org.springframework.security.core.context.SecurityContextHolder; // ✅ 추가
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SessionMemberVO;
import com.example.joohyun.domain.SnsVO;
import com.example.joohyun.service.SignupService;
import com.example.joohyun.service.SnsLinkService;
import com.example.joohyun.service.SnsLoginService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final SnsLoginService snsLoginService;
    private final SignupService signupService;
    private final SnsLinkService snsLinkService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        System.out.println("========================================");
        System.out.println("🎉 OAuth2 로그인 성공!");
        System.out.println("========================================");

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        HttpSession session = request.getSession(true); // 세션 항상 생성

        // 1. SNS 타입 결정
        String registrationId = (String) request.getAttribute("registrationId");
        if (registrationId == null) {
            registrationId = determineRegistrationId(request);
        }
        
        String snsType = registrationId.toUpperCase();
        System.out.println("🔑 SNS 타입: " + snsType);

        // 2. SNS 정보 추출
        Map<String, Object> attributes = oAuth2User.getAttributes();
        String snsUserId = extractSnsUserId(snsType, attributes);
        String email = extractEmail(snsType, attributes);

        System.out.println("📧 SNS 사용자 ID: " + snsUserId);
        System.out.println("📧 이메일: " + email);

        // 3. 기존 SNS 연동 계정 확인
        MemberVO existingMember = snsLinkService.findMemberBySnsUser(snsType, snsUserId);

        if (existingMember != null) {
            // ✅ 케이스 1: 이미 연동된 계정이 있음 → 바로 로그인
            System.out.println("✅ 기존 연동 계정 발견 → 로그인 처리");
            
         // 세션에는 SessionMemberVO만 저장 (member_number, member_role)
            SessionMemberVO sessionMember = new SessionMemberVO(
                    existingMember.getMember_number(),
                    existingMember.getMember_role()
                    
            );

            handleExistingMember(session, sessionMember, snsType, snsUserId);

            // 권한에 따른 대시보드로 리다이렉트
            String targetUrl = getRedirectPageByRole(existingMember.getMember_role());
            getRedirectStrategy().sendRedirect(request, response, targetUrl);
            return;
        }

        // 4. SNS 테이블에 임시 저장 (또는 기존 SNS 레코드 조회)
        SnsVO sns = snsLoginService.getOrCreateSns(snsType, snsUserId, email, null, null);
        Long snsId = sns.getSns_id();

        // 5. 세션에 임시 정보 저장
        session.setAttribute("tempSnsId", snsId);
        session.setAttribute("tempSnsType", snsType);
        session.setAttribute("tempSnsUserId", snsUserId);
        session.setAttribute("tempEmail", email);

        System.out.println("ℹ️ 연동된 계정이 없습니다");
        
        // ✅ 케이스 2: 연동된 계정 없음 → SNS 연동 또는 회원가입 선택 페이지로
        System.out.println("→ SNS 연동 페이지로 이동");
        getRedirectStrategy().sendRedirect(request, response, "/sns/link");
    }

    /**
     * 기존 회원 로그인 처리 및 Spring Security Context 업데이트
     * 🔹 세션에는 SessionMemberVO만 저장
     */
    private void handleExistingMember(HttpSession session, SessionMemberVO sessionMember, String snsType, String snsUserId) {
        
        // 1. 일반 세션 정보 저장
        session.setAttribute("SESSION_MEMBER", sessionMember);
        session.setAttribute("SNS_TYPE", snsType);
        session.setAttribute("SNS_USER_ID", snsUserId);
        
        System.out.println("✅ 세션 저장 완료 (member_number, member_role)");
        System.out.println("    - MEMBER NUMBER: " + sessionMember.getMember_number());
        System.out.println("    - MEMBER ROLE: " + sessionMember.getMember_role());
        
        // 2. Spring Security Context 업데이트 (403 Forbidden 방지 핵심)
        // LocalUserDetailsService의 Principal이 member_number의 String 값인 것을 참고합니다.
        String principalId = String.valueOf(sessionMember.getMember_number());
        String roleName = sessionMember.getMember_role().toUpperCase();

        //Authentication: "인증" 또는 "신원 확인"
        Authentication newAuthentication = new UsernamePasswordAuthenticationToken(
            principalId, 
            null, // 인증이 완료되었으므로 비밀번호는 null
            Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + roleName))
        );
        
        // Security Context에 새로운 인증 정보 설정
        SecurityContextHolder.getContext().setAuthentication(newAuthentication);
        
        // 리다이렉트 후에도 컨텍스트가 유지되도록 세션에 명시적 저장 (Optional이지만 403 방지에 도움)
        session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());

        System.out.println("✅ Spring Security Context 업데이트 완료 (ROLE: ROLE_" + roleName + ")");
    }

    /**
     * SNS 타입 결정
     */
    private String determineRegistrationId(HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        if (requestUri.contains("kakao")) return "kakao";
        if (requestUri.contains("naver")) return "naver";
        if (requestUri.contains("google")) return "google";
        return "unknown";
    }

    /**
     * SNS 사용자 ID 추출
     */
    private String extractSnsUserId(String snsType, Map<String, Object> attributes) {
        switch (snsType) {
            case "KAKAO":
                return attributes.get("id").toString();
            case "NAVER":
                Map<String, Object> naverResponse = (Map<String, Object>) attributes.get("response");
                return (String) naverResponse.get("id");
            case "GOOGLE":
                return (String) attributes.get("sub");
            default:
                throw new IllegalArgumentException("지원하지 않는 SNS 타입: " + snsType);
        }
    }

    /**
     * 이메일 추출
     */
    private String extractEmail(String snsType, Map<String, Object> attributes) {
        switch (snsType) {
            case "KAKAO":
                Map<String, Object> kakaoAccount = (Map<String, Object>) attributes.get("kakao_account");
                // null 체크 추가: 카카오에서 이메일 동의를 안 했을 수도 있음
                if (kakaoAccount == null) return null; 
                return (String) kakaoAccount.get("email");
            case "NAVER":
                Map<String, Object> naverResponse = (Map<String, Object>) attributes.get("response");
                return (String) naverResponse.get("email");
            case "GOOGLE":
                return (String) attributes.get("email");
            default:
                return null;
        }
    }

    /**
     * 권한별 페이지 리다이렉트
     */
    private String getRedirectPageByRole(String role) {
        if (role == null) {
            System.out.println("❌ 역할 정보가 없어 /dashboard로 기본 리다이렉트.");
            return "/dashboard";
        }
        
        switch (role.toUpperCase()) {
            case "ADMIN": return "/admin/admin_dashboard";
            case "PROFESSOR": return "/professor/professor_dashboard";
            case "STUDENT": return "/student/dashboard";
            default: return "/dashboard";
        }
    }
}