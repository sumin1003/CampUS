package com.example.joohyun.controll;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;
import com.example.joohyun.service.MemberServiceImpl;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    private final MemberServiceImpl memberService;
    private final LoginService loginService;

    // 생성자 주입: LoginService와 MemberService를 Controller에 주입
    public LoginController(LoginService loginService, MemberServiceImpl memberService) {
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

    
}
