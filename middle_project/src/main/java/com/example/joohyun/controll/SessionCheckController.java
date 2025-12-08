package com.example.joohyun.controll;

import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionCheckController {

    @GetMapping("/session-check")
    public Map<String, Object> checkMemberSession(HttpSession session) {
        
        // 1. 세션에 저장된 모든 속성을 HashMap에 담습니다.
        Map<String, Object> sessionData = new HashMap<>();
        
        // 2. 현재 저장된 주요 키들을 직접 가져와 확인합니다.
        sessionData.put("MEMBER_NUMBER", session.getAttribute("MEMBER_NUMBER"));
        sessionData.put("MEMBER_ROLE", session.getAttribute("MEMBER_ROLE"));
        sessionData.put("member_name", session.getAttribute("member_name"));
        sessionData.put("SNS_TYPE", session.getAttribute("SNS_TYPE"));
        
        // 3. (선택 사항) 세션의 기본 정보도 추가
        sessionData.put("sessionId", session.getId());
        sessionData.put("creationTime", session.getCreationTime());
        
        // 4. Map을 반환하면 Spring이 자동으로 JSON 형태로 변환합니다.
        return sessionData; 
    }
  //http://localhost:8080/session-check 로그인 후 세션값 확인
}