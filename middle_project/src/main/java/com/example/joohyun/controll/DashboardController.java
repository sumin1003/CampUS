package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping; // 사용되지 않아 제거 가능하지만, 원본에 있으므로 유지

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SessionMemberVO;
import com.example.joohyun.service.LoginService;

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
        // 세션에서 Member 객체를 가져와 현재 사용자의 정보를 확인합니다.
        MemberVO memberInfo = (MemberVO) session.getAttribute("MEMBER");
        
        // 1. 세션에 사용자 정보가 없으면, 로그인 페이지로 리다이렉트
        if (memberInfo == null) {
            System.err.println("Root 접근: 세션에 MEMBER 정보가 없어 로그인 페이지로 리다이렉트합니다.");
            return "redirect:/login";
        }
        
        // 2. 권한에 따른 역할별 페이지로 리다이렉트 (SignupController의 로직 재활용)
        String role = memberInfo.getMember_role();
        
        if (role == null) {
            return "redirect:/default/dashboard";
        }
        
        switch (role.toUpperCase()) {
            case "ADMIN":
                return "redirect:/admin/admin_dashboard";
            case "PROFESSOR":
                return "redirect:/professor/professor_dashboard";
            case "STUDENT":
                return "redirect:/student/dashboard";
            default:
                // 역할이 불분명할 경우, 기본 대시보드로 리다이렉트
                return "redirect:/default/dashboard";
        }
    }
    
    /**
     * 학생 대시보드 페이지를 처리합니다.
     * URL: /student/student_dashboard
     */
    @GetMapping("student/dashboard")
    public String studentDashboardView(Model model, HttpSession session) {
        
        // 1. LocalAuthSuccessHandler나 OAuth2 Success Handler가 세션에 저장한 Member 객체를 가져옵니다.
        // 세션 키는 "SESSION_MEMBER"를 사용합니다.
    	
    	//getAttribute(String name)는 세션에 저장된 값을 키(name)를 이용해 가져오는 메서드입니다.
//    	세션에서 "SESSION_MEMBER"라는 이름으로 저장된 객체를 가져옵니다.
//    	타입이 SessionMemberVO라고 가정하고 형변환((SessionMemberVO)) 합니다.
//    	만약 세션에 값이 없으면 null을 반환합니다. → 이 때문에 null 체크를 하는 거예요.
//    	결론: 세션에서 로그인한 사용자 최소 정보(member_number, member_role)를 가져오는 부분입니다.
        SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
        
        // 비정상적인 접근 (세션이 없는 세션 만료 또는 정보 누락) 시 로그인 페이지로 리디렉션
        if (sessionMember == null) {
            System.err.println("Dashboard 접근: 세션에 MEMBER 정보가 없습니다.");
            return "redirect:/login"; 
        }
        
        // 최소 세션 정보는 그대로 모델에
//        model.addAttribute(String attributeName, Object attributeValue);
//        attributeName : 뷰에서 사용할 이름(key)
//        attributeValue : 뷰에서 접근할 값(value)
        model.addAttribute("SESSION_MEMBER", sessionMember);
        model.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));

        // 필요하면 DB에서 추가 정보 조회
//        세션에는 최소 정보만 저장되어 있어서, 사용자 이름, 이메일 등 추가 정보는 DB에서 조회해야 합니다.
//        여기서는 member_number를 키로 DB 조회 후 member_name을 모델에 넣고 JSP에서 출력할 수 있도록 합니다.
        MemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
        model.addAttribute("member_name", member.getMember_name());
        
        // 4. dashboard.jsp 뷰를 반환합니다.
        return "dashboard";
    }

    /**
     * 교수 대시보드 페이지를 처리합니다.
     * URL: /professor/dashboard
     */
    @GetMapping("/professor/professor_dashboard")
    public String professorDashboardView(Model model, HttpSession session) {
        SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
        
        if (sessionMember == null) {
            System.err.println("Professor Dashboard 접근: 세션에 MEMBER 정보가 없습니다.");
            return "redirect:/login"; 
        }
        
        model.addAttribute("SESSION_MEMBER", sessionMember);
        model.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));
        
        MemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
        model.addAttribute("member_name", member.getMember_name());
        model.addAttribute("major_id", member.getMajor_id());

        // professor/dashboard.jsp 뷰를 반환합니다.
        return "professor_dashboard";
    }

    /**
     * 관리자 대시보드 페이지를 처리합니다.
     * URL: /admin/dashboard
     */
    @GetMapping("/admin/admin_dashboard")
    public String adminDashboardView(Model model, HttpSession session) {
        SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
        
        if (sessionMember == null) {
            System.err.println("Admin Dashboard 접근: 세션에 MEMBER 정보가 없습니다.");
            return "redirect:/login"; 
        }

        model.addAttribute("SESSION_MEMBER", sessionMember);
        model.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));
        
        MemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
        model.addAttribute("member_name", member.getMember_name());

        // admin/dashboard.jsp 뷰를 반환합니다.
        return "admin_dashboard";
    }

    /**
     * 기본 대시보드 페이지를 처리합니다 (LocalAuthSuccessHandler의 else 블록용).
     * URL: /default/dashboard
     * 404 오류 방지 및 역할이 불분명한 사용자를 위한 페이지입니다.
     */
    @GetMapping("/default/dashboard")
    public String defaultDashboardView(Model model, HttpSession session) {
        SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
        
        if (sessionMember == null) {
            System.err.println("Default Dashboard 접근: 세션에 MEMBER 정보가 없습니다.");
            return "redirect:/login"; 
        }

        model.addAttribute("SESSION_MEMBER", sessionMember);
        String snsType = (String) session.getAttribute("SNS_TYPE");
        model.addAttribute("SNS_TYPE", snsType);
        model.addAttribute("message", "사용자 권한("+ sessionMember.getMember_role() +")이 명확하지 않습니다. 관리자에게 문의하세요.");

        // default/dashboard.jsp 뷰를 반환합니다. (새로운 JSP 파일이 필요합니다.)
        return "default/dashboard";
    }
}