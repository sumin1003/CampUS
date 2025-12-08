package com.example.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * 로컬 로그인(일반 ID/PW) 성공 시 처리 핸들러
 * - Principal(member_number)을 기반으로 세션 설정
 * - 권한별 대시보드로 리다이렉트
 */
@Component
public class LocalAuthSuccessHandler implements AuthenticationSuccessHandler {

    private LoginService loginService;

    @Autowired
    public void setLoginService(LoginService loginService) {
        this.loginService = loginService;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, 
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        System.out.println("==================================================");
        System.out.println("✅ LocalAuthSuccessHandler: 로컬 로그인 성공 후 처리 시작");

        // 🚨 반드시 세션을 새로 생성하도록 getSession(true) 사용
        HttpSession session = request.getSession(true);

        // authentication.getName()은 LocalUserDetailsService에서 설정한 member_number(String)
        String memberNumberStr = authentication.getName();
        String redirectUrl = request.getContextPath();

        try {
            // 1️⃣ 인증된 member_number를 Integer로 변환
            Integer memberNumber = Integer.parseInt(memberNumberStr);

            // 2️⃣ DB에서 member_number 기준으로 Member 객체 조회
            MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

            if (member == null) {
                System.out.println("❌ 심각한 오류: 인증은 성공했으나 DB에서 Member 객체를 찾을 수 없습니다. Member Number: " + memberNumber);
                throw new ServletException("Member data inconsistency error after successful authentication.");
            }

            System.out.println("📋 Member 객체 조회 완료. 이름: " + member.getMember_name() + ", 역할: " + member.getMember_role());
          
            // 4️⃣ 세션에 저장
            session.setAttribute("MEMBER_NUMBER", member.getMember_number());
            session.setAttribute("MEMBER_ROLE", member.getMember_role());
            
            System.out.println("✅ MEMBER 세션 저장 완료. Member ID: " + member.getMember_id());

            // 5️⃣ SNS_TYPE 세션 제거 (로컬 로그인 시)
            session.removeAttribute("SNS_TYPE");
            System.out.println("✅ SNS_TYPE 세션 제거 완료 (로컬 로그인).");

            // ✅ 권한에 따라 다른 URL로 리다이렉트
            String role = member.getMember_role();
            
            switch (role.toUpperCase()) {
                case "ADMIN":
                    redirectUrl += "/admin_dashboard";  // 관리자용 - AdminDashboardController로 이동
                    System.out.println("🚀 관리자 대시보드로 리다이렉트");
                    break;
                    
                case "PROFESSOR":
                    redirectUrl += "/professor_dashboard";  // ✅ 교수용 - ProfessorDashboardController로 이동
                    System.out.println("🚀 교수 대시보드로 리다이렉트");
                    break;
                    
                case "STUDENT":
                    redirectUrl += "/student_dashboard";  // 학생용 - StudentDashboardController로 이동
                    System.out.println("🚀 학생 대시보드로 리다이렉트");
                    break;
                    
                default:
                    redirectUrl += "/dashboard";
                    System.out.println("⚠️ 알 수 없는 권한, 기본 대시보드로");
                    break;
            }

            System.out.println("🚀 최종 리디렉션 URL: " + redirectUrl);
            response.sendRedirect(redirectUrl);

        } catch (NumberFormatException e) {
            System.out.println("❌ Member Number 변환 실패: " + e.getMessage());
            throw new ServletException("Invalid member number format", e);
        } catch (Exception e) {
            System.out.println("❌ LocalAuthSuccessHandler 처리 중 오류: " + e.getMessage());
            e.printStackTrace();
            throw new ServletException("Failed to process success handler", e);
        } finally {
            System.out.println("✅ LocalAuthSuccessHandler: 처리 완료.");
            System.out.println("==================================================");
        }
    }
}