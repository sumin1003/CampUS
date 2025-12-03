package com.example.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// import lombok.RequiredArgsConstructor; // 👈 제거

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.stereotype.Component;

import com.example.joohyun.service.SnsLoginService;

@Component
// @RequiredArgsConstructor // 👈 제거
public class OAuth2LogoutHandler implements LogoutHandler {

    // 1. final 키워드를 제거하고 private 필드로 선언합니다.
    private SnsLoginService snsLoginService;

    // 2. Setter 주입 메서드를 추가합니다.
    @Autowired
    public void setSnsLoginService(SnsLoginService snsLoginService) {
        this.snsLoginService = snsLoginService;
    }

    @Override
    public void logout(HttpServletRequest request, HttpServletResponse response,
                        Authentication authentication) {
        
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            // 세션에서 SNS 정보 가져오기
            String snsType = (String) session.getAttribute("SNS_TYPE");
            String snsUserId = (String) session.getAttribute("SNS_USER_ID");
            
            if (snsType != null && snsUserId != null) {
                try {
                    // DB에서 토큰만 삭제 (회원 정보는 유지)
                    snsLoginService.logout(snsType, snsUserId);
                    System.out.println(snsType + " 로그아웃: 토큰 삭제 완료");
                } catch (Exception e) {
                    System.err.println("로그아웃 처리 실패: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
    }
}