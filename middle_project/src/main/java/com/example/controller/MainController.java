package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.slf4j.Slf4j;

/**
 * 메인 컨트롤러
 * 
 * 📌 역할:
 * 1. 루트 경로("/") 접근 시 로그인 페이지로 리다이렉트
 * 2. 동적 경로 매핑 (JSP 파일명 기반)
 * 
 * ⚠️ 주의사항:
 * - @RequestMapping("/{step}")은 모든 경로를 잡아먹을 수 있으므로 주의 필요
 * - 다른 컨트롤러의 매핑과 충돌하지 않도록 순서 조정 필요
 */
@Slf4j
@Controller
public class MainController {
	
    /**
     * 루트 경로 접근 시 로그인 페이지로 리다이렉트
     * 
     * 📌 URL 예시: http://localhost:8080/
     * 📌 결과: /login으로 리다이렉트
     */
    @GetMapping("/")
    public String viewFirstPage() {
        log.info("=== 루트 경로 접근 → 로그인 페이지로 리다이렉트 ===");
        return "redirect:/login";  // ✅ "login" → "redirect:/login"으로 수정
    }
    
    /**
     * 동적 JSP 파일 매핑
     * 
     * 📌 URL 예시: http://localhost:8080/example
     * 📌 결과: /WEB-INF/views/example.jsp 렌더링
     * 
     * ⚠️ 주의: 이 매핑은 모든 경로를 잡아먹을 수 있으므로
     *         다른 컨트롤러의 구체적인 매핑이 우선 처리되도록 해야 함
     *         (Spring은 더 구체적인 매핑을 우선 처리함)
     */
    @RequestMapping("/{step}")
    public String viewPage(@PathVariable String step) {
        log.info("=== 동적 경로 접근: {} ===", step);
        return step;  // JSP 파일명 반환 (.jsp는 ViewResolver가 자동으로 추가)
    }
}