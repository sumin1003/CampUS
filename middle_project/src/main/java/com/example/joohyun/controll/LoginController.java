package com.example.joohyun.controll;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SessionMemberVO;
import com.example.joohyun.service.LoginService;
import com.example.joohyun.service.MemberService;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    private final MemberService memberService;
    private final LoginService loginService;

    // 생성자 주입: LoginService와 MemberService를 Controller에 주입
    public LoginController(LoginService loginService, MemberService memberService) {
        this.loginService = loginService;
        this.memberService = memberService;
    }

    /**
     * 1️⃣ 로그인 페이지 표시(GET 요청)
     * URL: /login
     * - optional query parameter 'redirect'가 있으면 로그인 후 이동할 페이지
     */
    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String redirect, Model model) {
        // redirect URL이 존재하면 모델에 메시지와 URL 전달
        if (redirect != null && !redirect.isEmpty()) {
            model.addAttribute("redirectUrl", redirect);
            model.addAttribute("message", "로그인이 필요한 페이지입니다."); // 로그인 필요 안내
        }
        return "login";  // login.jsp 또는 login.html 뷰 반환
    }

    /**
     * 2️⃣ 로그인 처리(POST 요청)
     * URL: /login
     * 파라미터: memberId, password, optional redirectUrl
     */
    @PostMapping("/login")
    public String handleLogin(@RequestParam String memberId, 
                              @RequestParam String password,
                              @RequestParam(required = false) String redirectUrl,
                              HttpSession session) {
        
        System.out.println("=== 일반 로그인 시도 ===");
        
        // LoginService를 통해 인증 시도
        MemberVO member = loginService.authenticate(memberId, password); 
        
        // 인증 실패 시 로그인 페이지로 리다이렉트
        if (member == null) {  
            System.out.println("❌ 로그인 실패: ID 또는 비밀번호 불일치");
            return "redirect:/login?error=invalid";
        }
        
        // 로그인 성공
        System.out.println("✅ 로그인 성공: " + member.getMember_id());
        System.out.println("✅ 권한: " + member.getMember_role());
        
        // 세션용 VO 생성 (SessionMemberVO)
        // - 세션에는 PK(member_number)와 권한(member_role)만 저장
        SessionMemberVO sessionMember = new SessionMemberVO(
        		member.getMember_number(),
        		member.getMember_role()
        );

        // 1. 세션에 SessionMemberVO 객체 저장
        session.setAttribute("SESSION_MEMBER", sessionMember); 
        System.out.println("✅ SESSION_MEMBER 세션 저장 완료. Member ID: " + member.getMember_id());
        
        // 2. SNS 로그인 관련 세션 제거 (일반 로그인 시 필요)
        session.removeAttribute("SNS_TYPE");
        
        // 3. 권한(role)에 따라 이동할 페이지 결정
        String targetPage = getRedirectPageByRole(member.getMember_role(), redirectUrl);
        
        System.out.println("✅ 리다이렉트: " + targetPage);
        return "redirect:" + targetPage; // 권한별 페이지로 리다이렉트
    }
    
    /**
     * 3️⃣ 권한(role)에 따른 페이지 분기 처리
     * - ADMIN: /admin/admin_dashboard
     * - PROFESSOR: /professor/professor_dashboard
     * - STUDENT: /student/student_dashboard
     * - 기타: /dashboard
     * - redirectUrl이 존재하면 우선 적용
     */
    private String getRedirectPageByRole(String role, String redirectUrl) {
        // redirectUrl이 있으면 우선 적용
        if (redirectUrl != null && !redirectUrl.isEmpty()) {
            return redirectUrl;
        }
        
        // role이 null이면 오류 페이지로 이동
        if (role == null) {
            return "/login?error=noRole";
        }
        
        // role 값에 따라 기본 페이지 결정
        switch (role.toUpperCase()) {
            case "ADMIN":
                return "/admin/admin_dashboard";
            case "PROFESSOR":
                return "/professor/professor_dashboard";
            case "STUDENT":
                return "/student/dashboard";
            default:
                return "/dashboard"; // 기타 기본 페이지
        }
    }
}
