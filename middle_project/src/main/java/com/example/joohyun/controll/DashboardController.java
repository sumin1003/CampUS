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
public class DashboardController {

    @Autowired
    private LoginService loginService;

    private MemberVO getSessionMember(HttpSession session) {
        Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
        if (memberNumber == null) return null;
        return loginService.getMemberByMemberNumber(memberNumber);
    }

    @GetMapping("/student_dashboard")
    public String studentDashboard(Model m, HttpSession session) {

        MemberVO member = getSessionMember(session);
        if (member == null) return "redirect:/login";

        m.addAttribute("MEMBER_NUMBER", member.getMember_number());
        m.addAttribute("MEMBER_ROLE", member.getMember_role());
        m.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));
        m.addAttribute("member_name", member.getMember_name());

        return "student_dashboard";
    }

//    @GetMapping("/professor_dashboard")
//    public String professorDashboard(Model m, HttpSession session) {
//
//        MemberVO member = getSessionMember(session);
//        if (member == null) return "redirect:/login";
//
//        m.addAttribute("MEMBER_NUMBER", member.getMember_number());
//        m.addAttribute("MEMBER_ROLE", member.getMember_role());
//        m.addAttribute("member_name", member.getMember_name());
//        m.addAttribute("major_id", member.getMajor_id());
//
//        return "professor_dashboard";
//    }
//
//    @GetMapping("/admin_dashboard")
//    public String adminDashboard(Model m, HttpSession session) {
//
//        MemberVO member = getSessionMember(session);
//        if (member == null) return "redirect:/login";
//
//        m.addAttribute("MEMBER_NUMBER", member.getMember_number());
//        m.addAttribute("MEMBER_ROLE", member.getMember_role());
//        m.addAttribute("member_name", member.getMember_name());
//
//        return "admin_dashboard";
//    }
    
}