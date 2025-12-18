package com.example.config;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SnsVO;
import com.example.joohyun.service.SignupService;
import com.example.joohyun.service.SnsLinkService;
import com.example.joohyun.service.SnsLoginService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

/**
 * OAuth2 로그인 성공 후 처리 핸들러
 * - SNS 연동 계정 확인
 * - 연동 안 된 경우: SNS 연동 페이지로 이동
 * - 연동된 경우: 세션 설정 후 권한별 대시보드로 리다이렉트
 */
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
        HttpSession session = request.getSession(true);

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
        MemberVO member = snsLinkService.findMemberBySnsUser(snsType, snsUserId);

        if (member != null) {
            // ✅ 케이스 1: 이미 연동된 계정이 있음 → 바로 로그인
            System.out.println("✅ 기존 연동 계정 발견 → 로그인 처리");
            
            handleExistingMember(session, snsType, snsUserId);

            // 권한에 따른 대시보드로 리다이렉트
            String targetUrl = getRedirectPageByRole(member.getMember_role());
            getRedirectStrategy().sendRedirect(request, response, targetUrl);
            return;
        }

        // 4. SNS 테이블에 임시 저장 (또는 기존 SNS 레코드 조회)
        SnsVO sns = snsLoginService.getOrCreateSns(snsType, snsUserId, email, null, null);
        Integer snsId = sns.getSns_id();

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
     * 📹 세션에는 MemberVO MEMBER_NUMBER,MEMBER_ROLE만 저장
     */
    private void handleExistingMember(HttpSession session, String snsType, String snsUserId) {
        
    	MemberVO member = snsLinkService.findMemberBySnsUser(snsType, snsUserId);
    	
        // 1. 일반 세션 정보 저장
        session.setAttribute("MEMBER_NUMBER", member.getMember_number());
        session.setAttribute("MEMBER_ROLE", member.getMember_role());
        session.setAttribute("SNS_TYPE", snsType);
        session.setAttribute("SNS_USER_ID", snsUserId);
        
        System.out.println("✅ 세션 저장 완료 (member_number, member_role)");
        System.out.println("    - MEMBER NUMBER: " + member.getMember_number());
        System.out.println("    - MEMBER ROLE: " + member.getMember_role());
        
        // 2. Spring Security Context 업데이트 (403 Forbidden 방지 핵심)
        //String principalId = String.valueOf(member.getMember_number());
        String roleName = member.getMember_role();

        Authentication newAuthentication = new UsernamePasswordAuthenticationToken(
            //principalId, 
        	member.getMember_number(),
            null,
            Collections.singletonList(new SimpleGrantedAuthority(roleName))
        );
        
        SecurityContextHolder.getContext().setAuthentication(newAuthentication);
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
     * ✅ 권한별 컨트롤러로 라우팅
     */
    private String getRedirectPageByRole(String role) {
        if (role == null) return "/login";
        
        switch (role.toUpperCase()) {
            case "ADMIN":
                return "/admin_dashboard";  // AdminDashboardController
            case "PROFESSOR":
                return "/professor_dashboard";  // ProfessorDashboardController
            case "STUDENT":
                return "/student_dashboard";  // StudentDashboardController
            default:
                return "/dashboard";
        }
    }
}