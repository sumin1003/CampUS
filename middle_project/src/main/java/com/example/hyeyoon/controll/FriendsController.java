package com.example.hyeyoon.controll;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.hyeyoon.service.FriendsService;
import com.example.test.domain.SessionMemberVO;
import com.example.test.domain.TestMemberVO;
import com.example.test.service.LoginService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Controller
public class FriendsController {
	
	
	@Autowired
	private FriendsService friendsService;
	@Autowired
	private LoginService loginService;
	
	
	@RequestMapping("/")
	public String saveSession(HttpSession session, Model m) {
//		session.invalidate();
//		session.setAttribute("id", "20210028");
//		session.setAttribute("role", "STUDENT");
//		System.out.println(session.getAttribute("id"));

        SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
        
        if (sessionMember == null) {
            return "redirect:/login";
        }
        
        // ✅ /dashboard로 리디렉트 (권한 자동 판별)
        return "redirect:/chat";
		
	}
	
	@GetMapping("/chat")
	public String chatView(Model m, HttpSession session) {
		SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
        
        if (sessionMember == null) {
            return "redirect:/login"; 
        }
        
        // 공통 정보 모델에 추가
//        m.addAttribute("SESSION_MEMBER", sessionMember);
//        m.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));
        
        // DB에서 추가 정보 조회
        TestMemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
        m.addAttribute("member_name", member.getMember_name());
 
        
        // ✅ 권한별로 다른 JSP 반환
        String role = sessionMember.getMember_role();
        
        System.out.println("=== Dashboard 접근 ===");
        System.out.println("요청 URL: /dashboard");
        System.out.println("사용자 권한: " + role);
        
        return "chat";
        
//        switch (role.toUpperCase()) {
//            case "ADMIN":
//                return "admin_dashboard";  // admin_dashboard.jsp
//                
//            case "PROFESSOR":
//                m.addAttribute("major_id", member.getMajor_id());
//                return "professor_dashboard";  // professor_dashboard.jsp
//                
//            case "STUDENT":
//                return "dashboard";  // dashboard.jsp (학생용)
//                
//            default:
//                m.addAttribute("message", "사용자 권한("+ role +")이 명확하지 않습니다.");
//                return "default/dashboard";
//        }
    
	}
	
	

	@GetMapping("getFriendsList")
	@ResponseBody
	public List<HashMap> getFriendsList(HttpSession session) {
		
		String member_id = (String) session.getAttribute("id");
		int member_number = Integer.parseInt(member_id);
		
		List<HashMap> result = friendsService.getFriendsList(member_number);
		//log.info("result: " + result.size());
		//m.addAttribute("friendsList", result);
		
		//return "chat";
		return result;
	}
	
	@GetMapping("searchFriends")
	@ResponseBody
	public HashMap searchFriends(String searchMemberId, HttpSession session) {
		
		int searchMemberNum = Integer.parseInt(searchMemberId);
		
		HashMap result = friendsService.searchFriends(searchMemberNum);
		//log.info(result.toString());
		
//		if(result == null) {
//			result = new HashMap();
//		}
		
		return result;
		
	}
}
