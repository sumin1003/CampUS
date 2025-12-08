package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.joohyun.service.SnsLoginService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LogoutController {

    private final SnsLoginService snsLoginService;
    
    @Value("${spring.security.oauth2.client.registration.kakao.client-id}")
    private String kakaoClientId;

    
    /*
     * SecurityConfig가 가로채서 실행 안됨  SecurityConfig의 addLogoutHandler 실행
     */
    @GetMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response, 
                         Authentication authentication) {
        
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🔴 로그아웃 시작");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        HttpSession session = request.getSession(false);
        String snsType = null;
        String snsUserId = null;
        
        // 1. 세션 정보 출력
        if (session != null) {
            System.out.println("📋 세션 ID: " + session.getId());
            
         // 1. 세션에서 MEMBER_NUMBER (Long 타입)를 가져옵니다.
    	    Long memberNumber = (Long) session.getAttribute("MEMBER_NUMBER");
            
            snsType = (String) session.getAttribute("SNS_TYPE");
            snsUserId = (String) session.getAttribute("SNS_USER_ID");
            
            System.out.println("📌 세션 정보:");
            System.out.println("   - SESSION_MEMBER: " + (memberNumber != null ? "존재" : "null"));
            System.out.println("   - SNS_TYPE: " + snsType);
            System.out.println("   - SNS_USER_ID: " + snsUserId);
        } else {
            System.out.println("⚠️ 세션이 없습니다 (이미 로그아웃 상태)");
        }
        
        // 2. OAuth2 인증 정보 확인
        if (authentication != null && authentication.getPrincipal() instanceof OAuth2User) {
            OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
            
            if (snsUserId == null) {
                snsUserId = oAuth2User.getAttribute("id").toString();
            }
            
            System.out.println("🔐 OAuth2 인증 정보:");
            System.out.println("   - SNS 타입: " + snsType);
            System.out.println("   - SNS 사용자 ID: " + snsUserId);
            
            // 3. DB에서 토큰 삭제
            if (snsType != null && snsUserId != null) {
                try {
                    snsLoginService.logout(snsType, snsUserId);
                    System.out.println("✅ DB 토큰 삭제 완료");
                } catch (Exception e) {
                    System.err.println("❌ DB 토큰 삭제 실패: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        } else {
            System.out.println("🔓 일반 로그인 사용자");
        }
        
        // 4. Spring Security 세션 로그아웃
        new SecurityContextLogoutHandler().logout(request, response, authentication);
        System.out.println("✅ Spring Security 로그아웃 완료");
        
        // 5. 세션 무효화 확인
        HttpSession sessionAfter = request.getSession(false);
        if (sessionAfter == null) {
            System.out.println("✅ 세션 무효화 성공");
        } else {
            System.out.println("⚠️ 세션이 아직 존재함 (자동 생성될 수 있음)");
        }
        
        // 6. SNS별 로그아웃 URL로 리다이렉트
        String logoutUrl = "/login?logout=true";
        
        if ("KAKAO".equals(snsType)) {
            logoutUrl = String.format(
                "https://kauth.kakao.com/oauth/logout?client_id=%s&logout_redirect_uri=%s",
                kakaoClientId,
                "http://localhost:8080/login?logout=true"// 카카오 디벨로퍼 로그아웃url 지정경로
            );
            System.out.println("🟡 카카오 로그아웃 URL로 리다이렉트");
        } else if ("NAVER".equals(snsType)) {
            System.out.println("🟢 네이버 로그아웃 (별도 처리 불필요)");
        } else if ("GOOGLE".equals(snsType)) {
            System.out.println("🔴 구글 로그아웃 (별도 처리 불필요)");
        } else {
            System.out.println("🔵 일반 로그인 로그아웃");
        }
        
        System.out.println("🏁 리다이렉트: " + logoutUrl);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        return "redirect:" + logoutUrl;
    }
}