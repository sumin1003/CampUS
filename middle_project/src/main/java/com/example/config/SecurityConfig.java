package com.example.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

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

        http.authorizeHttpRequests(auth -> auth
                // 1️⃣ 인증 없이 접근 가능한 페이지 (로그인, 회원가입 관련)
                .requestMatchers("/login", 
                    "/signup_step1", "/signup_step2", 
                    "/member/signup",       // 👈 [수정] 최종 회원가입 처리 (POST) 허용
                    "/member/checkId",      // 👈 [수정] 아이디 중복 확인 (AJAX) 허용
                    "/sns/link", // SNS 연동 페이지 접근 허용
                    "/css/**", "/js/**", "/images/**", "/error",
                    "/default/**" // 기본 대시보드 접근 허용 (권한 없을 시 대비)
                ).permitAll()
                
                // ====================================================================
                // 2️⃣ 권한별로 접근 URL 제한
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/professor/**").hasRole("PROFESSOR")
                .requestMatchers("/student/**").hasRole("STUDENT")
                
                // 3️⃣ 나머지 모든 페이지는 인증 필요 (위에서 지정한 ROLE을 가진 사용자만 접근 가능)
                .anyRequest().authenticated()
                // ====================================================================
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
                .successHandler(localAuthSuccessHandler) // LocalAuthSuccessHandler 사용
                .failureUrl("/login?error")
                .permitAll()
        );

        // 4️⃣ 로그아웃 설정
        http.logout(logout -> logout
                .logoutUrl("/logout")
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