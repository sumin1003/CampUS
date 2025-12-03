package com.example.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SessionMemberVO;
import com.example.joohyun.service.LoginService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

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
        HttpSession session = request.getSession(true); // 세션이 없으면 새로 생성

        // authentication.getName()은 LocalUserDetailsService에서 설정한 member_number(String)
        String memberNumberStr = authentication.getName();
        String redirectUrl = request.getContextPath(); // 기본 경로 설정

        try {
            // 1️⃣ 인증된 member_number를 Long으로 변환
            Long memberNumber = Long.parseLong(memberNumberStr);

            // 2️⃣ DB에서 member_number 기준으로 Member 객체 조회
            MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

            if (member == null) {
                System.out.println("❌ 심각한 오류: 인증은 성공했으나 DB에서 Member 객체를 찾을 수 없습니다. Member Number: " + memberNumber);
                throw new ServletException("Member data inconsistency error after successful authentication.");
            }

            System.out.println("🔍 Member 객체 조회 완료. 이름: " + member.getMember_name() + ", 역할: " + member.getMember_role());

            // 3️⃣ 세션용 VO 생성 (PK + 권한만 저장)
            SessionMemberVO sessionMember = new SessionMemberVO(
                    member.getMember_number(),
                    member.getMember_role()
            );

            // 4️⃣ 세션에 저장
            session.setAttribute("SESSION_MEMBER", sessionMember);
            System.out.println("✅ SESSION_MEMBER 세션 저장 완료. Member ID: " + member.getMember_id());

            // 5️⃣ SNS_TYPE 세션 제거 (로컬 로그인 시)
            session.removeAttribute("SNS_TYPE");
            System.out.println("✅ SNS_TYPE 세션 제거 완료 (로컬 로그인).");

            // 6️⃣ 권한에 따라 리디렉션 URL 설정
            String role = member.getMember_role();

            if ("ADMIN".equals(role)) {
                redirectUrl += "/admin/admin_dashboard";
            } else if ("PROFESSOR".equals(role)) {
                redirectUrl += "/professor/professor_dashboard";
            } else if ("STUDENT".equals(role)) {
                redirectUrl += "/student/dashboard";
            } else {
                redirectUrl += "/default/dashboard";
            }

            System.out.println("🚀 최종 리디렉션 URL: " + redirectUrl);

            // 7️⃣ 최종 리디렉션
            response.sendRedirect(redirectUrl);

        } catch (NumberFormatException e) {
            System.out.println("❌ Member Number 변환 실패: " + e.getMessage());
            throw new ServletException("Invalid member number format from authentication principal.", e);
        } catch (Exception e) {
            System.out.println("❌ LocalAuthSuccessHandler 처리 중 오류 발생: " + e.getMessage());
            throw new ServletException("Failed to process success handler.", e);
        } finally {
            System.out.println("✅ LocalAuthSuccessHandler: 처리 완료.");
            System.out.println("==================================================");
        }
    }
}
