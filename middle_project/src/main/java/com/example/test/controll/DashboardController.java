package com.example.test.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.test.domain.TestMemberVO;
import com.example.test.domain.SessionMemberVO;
import com.example.test.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
// 기존의 HomeController 대신 역할을 처리하는 DashboardController로 클래스명 변경
public class DashboardController {
	
	@Autowired
	private LoginService loginService;

    /**
     * 루트 경로("/") 요청 처리 (404 오류 해결 및 리다이렉션)
     * 사용자의 세션을 확인하여 권한에 맞는 대시보드로 리다이렉트합니다.
     */
	
    @GetMapping("/")
    public String rootRedirect(HttpSession session) {
        SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
        
        if (sessionMember == null) {
            return "redirect:/login";
        }
        
        // ✅ /dashboard로 리디렉트 (권한 자동 판별)
        return "redirect:/dashboard";
    }

    
    /**
     * ✅ 통합 대시보드 엔드포인트 - 권한별 자동 분기
     * URL: /dashboard (모든 권한 공통)
     */
    @GetMapping("/dashboard")
    public String dashboardView(Model model, HttpSession session) {
        
        SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
        
        if (sessionMember == null) {
            return "redirect:/login"; 
        }
        
        // 공통 정보 모델에 추가
        model.addAttribute("SESSION_MEMBER", sessionMember);
        model.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));
        
        // DB에서 추가 정보 조회
        TestMemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
        model.addAttribute("member_name", member.getMember_name());
        
        // ✅ 권한별로 다른 JSP 반환
        String role = sessionMember.getMember_role();
        
        System.out.println("=== Dashboard 접근 ===");
        System.out.println("요청 URL: /dashboard");
        System.out.println("사용자 권한: " + role);
        
        switch (role.toUpperCase()) {
            case "ADMIN":
                return "admin_dashboard";  // admin_dashboard.jsp
                
            case "PROFESSOR":
                model.addAttribute("major_id", member.getMajor_id());
                return "professor_dashboard";  // professor_dashboard.jsp
                
            case "STUDENT":
                return "dashboard";  // dashboard.jsp (학생용)
                
            default:
                model.addAttribute("message", "사용자 권한("+ role +")이 명확하지 않습니다.");
                return "default/dashboard";
        }
    }
}