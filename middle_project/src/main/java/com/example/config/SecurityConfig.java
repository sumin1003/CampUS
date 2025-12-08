package com.example.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private OAuth2SuccessHandler oauth2SuccessHandler;
    private OAuth2LogoutHandler oAuth2LogoutHandler;
    private LocalAuthSuccessHandler localAuthSuccessHandler;
    
    @Autowired
    public void setOauth2SuccessHandler(OAuth2SuccessHandler oauth2SuccessHandler) {
        this.oauth2SuccessHandler = oauth2SuccessHandler;
    }

    @Autowired
    public void setOAuth2LogoutHandler(OAuth2LogoutHandler oAuth2LogoutHandler) {
        this.oAuth2LogoutHandler = oAuth2LogoutHandler;
    }

    @Autowired
    public void setLocalAuthSuccessHandler(LocalAuthSuccessHandler localAuthSuccessHandler) {
        this.localAuthSuccessHandler = localAuthSuccessHandler;
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

    	
    	// CSRF 비활성화 (개발 환경 단순화를 위함)
        http.csrf(csrf -> csrf.disable());
       // ✅ CSRF 설정 개선 (CookieCsrfTokenRepository 사용)
//        http.csrf(csrf -> csrf
//            .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
//        );

        http.authorizeHttpRequests(auth -> auth
                // 1️⃣ 인증 없이 접근 가능한 페이지
                .requestMatchers(
                    "/login", 
                    "/signup_step1", 
                    "/signup_step2", 
                    "/member/signup",                    // 최종 회원가입 처리 (POST)
                    "/member/checkId",                   // 아이디 중복 확인 (GET)
                    "/member/authenticateStudent",       // ✅ 학적 인증 (POST) - 추가!
                    "/sns/link",                         // SNS 연동 페이지
                    "/css/**", 
                    "/js/**", 
                    "/images/**", 
                    "/error"

                ).permitAll()
                
                // 2️⃣ 권한별 접근 제한 - 간소화! ✅
                .requestMatchers("/dashboard").authenticated()
                .requestMatchers("/mypage").authenticated()
                .requestMatchers("/attendance").authenticated()
                .requestMatchers("/professor_dashboard").authenticated()
                .requestMatchers("/admin_dashboard").authenticated()
                
                // 3️⃣ 나머지는 인증 필요
                .anyRequest().authenticated()
        );


        // OAuth2 로그인 설정
        http.oauth2Login(oauth -> oauth
                .loginPage("/login")
                .successHandler(oauth2SuccessHandler)
        );
        
        // 폼 기반 로그인 설정
        http.formLogin(form -> form
                .loginPage("/login") 
                .loginProcessingUrl("/perform_login")
                .usernameParameter("memberId") 
                .passwordParameter("password") 
                .successHandler(localAuthSuccessHandler)
                .failureUrl("/login?error")
                .permitAll()
        );

        // 4️⃣ 로그아웃 설정
        http.logout(logout -> logout
                .logoutUrl("/logout")
                .addLogoutHandler(oAuth2LogoutHandler) //OAuth2LogoutHandler 실행
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
        );
        
        // 5️⃣ 인증 실패 시 로그인 페이지로 리다이렉트
        http.exceptionHandling(exception -> exception
                .authenticationEntryPoint((request, response, authException) -> {
                    response.sendRedirect("/login?redirect=" + request.getRequestURI());
                })
        );

        return http.build();
    }
}