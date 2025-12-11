package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

/**
 * 대시보드 컨트롤러
 * 
 * 📌 역할:
 * - 권한별 대시보드 페이지 표시
 * - 학생, 교수, 관리자 대시보드 각각 처리
 * 
 * 📌 접근 흐름:
 * 1. 사용자 로그인 성공
 * 2. SuccessHandler에서 권한별로 해당 대시보드 URL로 리다이렉트
 * 3. 이 컨트롤러에서 세션 확인 후 대시보드 페이지 렌더링
 */
@Slf4j
@Controller
public class DashboardController {

    @Autowired
    private LoginService loginService;

    /**
     * 세션에서 회원 정보 조회하는 공통 메서드
     * 
     * @param session HttpSession
     * @return MemberVO 객체 (없으면 null)
     */
    private MemberVO getSessionMember(HttpSession session) {
        Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
        
        if (memberNumber == null) {
            log.warn("세션에 MEMBER_NUMBER가 없습니다");
            return null;
        }
        
        MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
        
        if (member == null) {
            log.error("DB에서 회원 정보를 찾을 수 없습니다. Member Number: {}", memberNumber);
        }
        
        return member;
    }

    /**
     * 학생 대시보드
     * 
     * 📌 URL: /student_dashboard
     * 📌 권한: STUDENT
     * 📌 View: student_dashboard.jsp
     */
    @GetMapping("/student_dashboard")
    public String studentDashboard(Model m, HttpSession session) {
        log.info("=== 학생 대시보드 접근 ===");

        // 1. 세션에서 회원 정보 조회
        MemberVO member = getSessionMember(session);
        
        // 2. 회원 정보가 없으면 로그인 페이지로 리다이렉트
        if (member == null) {
            log.warn("세션 정보 없음 → 로그인 페이지로 리다이렉트");
            return "redirect:/login";
        }

        // 3. 권한 확인 (추가 보안)
        if (!"STUDENT".equalsIgnoreCase(member.getMember_role())) {
            log.warn("권한 불일치: {} → 접근 거부", member.getMember_role());
            return "redirect:/login?error=unauthorized";
        }

        // 4. 모델에 데이터 추가
        m.addAttribute("MEMBER_NUMBER", member.getMember_number());
        m.addAttribute("MEMBER_ROLE", member.getMember_role());
        m.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));
        m.addAttribute("member_name", member.getMember_name());

        log.info("학생 대시보드 렌더링: {}", member.getMember_name());
        return "student_dashboard";
    }

    /**
     * 교수 대시보드
     * 
     * 📌 URL: /professor_dashboard
     * 📌 권한: PROFESSOR
     * 📌 View: professor_dashboard.jsp
     */
    //@GetMapping("/professor_dashboard")  // // 로그인 후 페이지 이동 때문에 임의로 작성(통합 후 삭제 예정) 
    public String professorDashboard(Model m, HttpSession session) {
        log.info("=== 교수 대시보드 접근 ===");

        // 1. 세션에서 회원 정보 조회
        MemberVO member = getSessionMember(session);
        
        // 2. 회원 정보가 없으면 로그인 페이지로 리다이렉트
        if (member == null) {
            log.warn("세션 정보 없음 → 로그인 페이지로 리다이렉트");
            return "redirect:/login";
        }

        // 3. 권한 확인 (추가 보안)
        if (!"PROFESSOR".equalsIgnoreCase(member.getMember_role())) {
            log.warn("권한 불일치: {} → 접근 거부", member.getMember_role());
            return "redirect:/login?error=unauthorized";
        }

        // 4. 모델에 데이터 추가
        m.addAttribute("MEMBER_NUMBER", member.getMember_number());
        m.addAttribute("MEMBER_ROLE", member.getMember_role());
        m.addAttribute("member_name", member.getMember_name());
        m.addAttribute("major_id", member.getMajor_id());
        m.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));

        log.info("교수 대시보드 렌더링: {}", member.getMember_name());
        return "professor_dashboard";
    }

    /**
     * 관리자 대시보드
     * 
     * 📌 URL: /admin_dashboard
     * 📌 권한: ADMIN
     * 📌 View: admin_dashboard.jsp
     */
    //@GetMapping("/admin_dashboard")  // 로그인 후 페이지 이동 때문에 임의로 작성(통합 후 삭제 예정) 
    public String adminDashboard(Model m, HttpSession session) {
        log.info("=== 관리자 대시보드 접근 ===");

        // 1. 세션에서 회원 정보 조회
        MemberVO member = getSessionMember(session);
        
        // 2. 회원 정보가 없으면 로그인 페이지로 리다이렉트
        if (member == null) {
            log.warn("세션 정보 없음 → 로그인 페이지로 리다이렉트");
            return "redirect:/login";
        }

        // 3. 권한 확인 (추가 보안)
        if (!"ADMIN".equalsIgnoreCase(member.getMember_role())) {
            log.warn("권한 불일치: {} → 접근 거부", member.getMember_role());
            return "redirect:/login?error=unauthorized";
        }

        // 4. 모델에 데이터 추가
        m.addAttribute("MEMBER_NUMBER", member.getMember_number());
        m.addAttribute("MEMBER_ROLE", member.getMember_role());
        m.addAttribute("member_name", member.getMember_name());
        m.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));

        log.info("관리자 대시보드 렌더링: {}", member.getMember_name());
        return "admin_dashboard";
    }
}