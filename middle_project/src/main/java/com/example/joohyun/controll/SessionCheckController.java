package com.example.joohyun.controll;

//import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SessionMemberVO;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionCheckController {

    @GetMapping("/session-check")
    public SessionMemberVO checkMemberSession(HttpSession session) {
        SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
        return sessionMember; // 브라우저에 JSON 형태로 MEMBER 정보가 나옴
    }
    
//    @GetMapping("/session-check1")
//    public MemberVO checkMemberSession1(HttpSession session) {
//        MemberVO member = (MemberVO) session.getAttribute("MEMBER");
//        return member; // 브라우저에 JSON 형태로 MEMBER 정보가 나옴
//    }
}
//http://localhost:8080/session-check 로그인 후 세션값 확인
//http://localhost:8080/session-check1
