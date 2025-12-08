package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping; // 사용되지 않아 제거 가능하지만, 원본에 있으므로 유지

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
// 기존의 HomeController 대신 역할을 처리하는 DashboardController로 클래스명 변경
public class DashboardController {

    private final AttendanceController attendanceController;
	
	@Autowired
	private LoginService loginService;

    DashboardController(AttendanceController attendanceController) {
        this.attendanceController = attendanceController;
    }

    /**
     * 루트 경로("/") 요청 처리 (404 오류 해결 및 리다이렉션)
     * 사용자의 세션을 확인하여 권한에 맞는 대시보드로 리다이렉트합니다.
     */
	
    @GetMapping("/")
    public String rootRedirect(HttpSession session, Model m) {
    	log.info("[AttendanceController-AttendanceList] 요청");

		// 1. 세션에서 MEMBER_NUMBER (Long 타입)를 가져옵니다.
	    Long memberNumber = (Long) session.getAttribute("MEMBER_NUMBER");

	    // 2. 로그인 상태가 아니거나(null) 회원 번호가 없으면 로그인 페이지로 리다이렉트 (선택 사항)
	    if (memberNumber == null) {
	        log.warn("MEMBER_NUMBER가 세션에 없습니다. 로그인 페이지로 리다이렉트합니다.");
	        return "redirect:/login"; 
	    }
	    // 3. 세션에서 가져온 회원 번호로 DB에서 MemberVO 객체를 조회합니다.
	    MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
	    m.addAttribute("member_name", member.getMember_name());
	    
	    return "redirect:/dashboard";
	}
    
    /**
     * ✅ 통합 대시보드 엔드포인트 - 권한별 자동 분기
     * URL: /dashboard (모든 권한 공통)
     */
    @GetMapping("/dashboard")
    public String dashboardView(Model m, HttpSession session) {
        
    	// 1. 세션에서 MEMBER_NUMBER (Long 타입)를 가져옵니다.
	    Long memberNumber = (Long) session.getAttribute("MEMBER_NUMBER");
        
        if (memberNumber == null) {
            return "redirect:/login"; 
        }
        
        // 3. 세션에서 가져온 회원 번호로 DB에서 MemberVO 객체를 조회합니다.
	    MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
        // 공통 정보 모델에 추가
        m.addAttribute("MEMBER_NUMBER", member.getMember_number() );
        m.addAttribute("MEMBER_ROLE", member.getMember_role());
        m.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));
        
       
        m.addAttribute("member_name", member.getMember_name());
        
        // ✅ 권한별로 다른 JSP 반환
        String role = member.getMember_role();
        
        System.out.println("=== Dashboard 접근 ===");
        System.out.println("요청 URL: /dashboard");
        System.out.println("사용자 권한: " + role);
        
        switch (role.toUpperCase()) {
            case "ADMIN":
                return "admin_dashboard";  // admin_dashboard.jsp
                
            case "PROFESSOR":
                m.addAttribute("major_id", member.getMajor_id());
                return "professor_dashboard";  // professor_dashboard.jsp
                
            case "STUDENT":
                return "student_dashboard";  // dashboard.jsp (학생용)
                
            default:
                m.addAttribute("message", "사용자 권한("+ role +")이 명확하지 않습니다.");
                return "default/dashboard";
        }
    }
}