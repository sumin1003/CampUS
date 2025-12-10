package com.example.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.session.HttpSessionEventPublisher;

/**
 * Spring Security 설정
 * ✅ 수정: 권한별 컨트롤러 경로로 변경
 * - /student/dashboard (학생)
 * - /professor/dashboard (교수)
 * - /admin/dashboard (관리자)
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private OAuth2SuccessHandler oauth2SuccessHandler;
    private OAuth2LogoutHandler oAuth2LogoutHandler;
    private LocalAuthSuccessHandler localAuthSuccessHandler;
    
    // ===================================================
    // 2. [추가] SessionRegistry 및 EventPublisher Bean 등록
    // ===================================================
    @Bean
    public SessionRegistry sessionRegistry() {
        // 세션 정보를 추적하고 관리하는 핵심 객체
        return new SessionRegistryImpl(); 
    }

    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
        // Spring Security가 세션 이벤트를 감지하도록 돕는 역할
        return new HttpSessionEventPublisher();
    }
    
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
                // 1️⃣ 인증 없이 접근 가능한 페이지
                .requestMatchers(
                    "/login", 
                    "/signup_step1", 
                    "/signup_step2", 
                    "/member/signup",
                    "/member/checkId",
                    "/member/authenticateStudent",
                    "/sns/link",
                    "/sns/skip",
                    "/css/**", 
                    "/js/**", 
                    "/images/**", 
                    "/error"
                ).permitAll()
                
                // 2️⃣ ✅ 권한별 접근 제한 - 권한별 컨트롤러 경로로 변경
//                .requestMatchers("/student_dashboard").hasRole("STUDENT")
//                .requestMatchers("/professor_dashboard").hasRole("PROFESSOR")
//                .requestMatchers("/admin_dashboard").hasRole("ADMIN")
                .requestMatchers("/student_dashboard", "/professor_dashboard", "/admin_dashboard")
                .authenticated()

                
                // ✅ 공통 기능 페이지 (인증만 필요)
                .requestMatchers("/mypage").authenticated()
                .requestMatchers("/attendance").authenticated()
                .requestMatchers("/courses").authenticated()
                .requestMatchers("/timetable").authenticated()
                .requestMatchers("/graduation").authenticated()
                .requestMatchers("/community").authenticated()
                .requestMatchers("/chat").authenticated()
                
                // ✅ 레거시 경로 처리 (권한별 리다이렉트용)
                .requestMatchers("/login").authenticated()
                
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
                .addLogoutHandler(oAuth2LogoutHandler)
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
        );
        
        // 3. [추가] 세션 관리 설정 (동시 로그인 차단)
        http.sessionManagement(session -> session
            // 👈 이 부분에 추가합니다!
            // 최대 허용 동시 세션 개수를 1로 설정
            .maximumSessions(1) 
            
            // 동시 세션 초과 시, 기존 세션을 만료시키고 새 로그인만 허용
            .maxSessionsPreventsLogin(true) 
            
            // SessionRegistry를 사용하여 세션 추적 활성화
            .sessionRegistry(sessionRegistry()) 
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