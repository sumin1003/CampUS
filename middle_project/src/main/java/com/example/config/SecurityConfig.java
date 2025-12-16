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
 * 
 * 📌 주요 설정 내용:
 * 1. URL별 접근 권한 제어 (permitAll, authenticated, hasRole)
 * 2. 폼 로그인 및 OAuth2 로그인 설정
 * 3. 로그아웃 처리
 * 4. 동시 세션 제어 (중복 로그인 방지)
 * 5. 인증 실패 시 처리
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private OAuth2SuccessHandler oauth2SuccessHandler;
    private OAuth2LogoutHandler oAuth2LogoutHandler;
    private LocalAuthSuccessHandler localAuthSuccessHandler;
    
    // ===================================================
    // SessionRegistry 및 EventPublisher Bean 등록
    // - SessionRegistry: 세션 정보를 추적하고 관리
    // - HttpSessionEventPublisher: Spring Security가 세션 이벤트를 감지
    // ===================================================
    @Bean
    public SessionRegistry sessionRegistry() {
        return new SessionRegistryImpl(); 
    }

    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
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

        // ===================================================
        // 1. CSRF 비활성화
        // 개발 환경에서는 편의를 위해 비활성화
        // ⚠️ 운영 환경에서는 CSRF 보호를 활성화하는 것을 권장
        // ===================================================
        http.csrf(csrf -> csrf.disable());

        // ===================================================
        // 2. URL별 접근 권한 설정
        // 📌 순서가 중요: 위에서부터 순차적으로 매칭됨
        // ===================================================
        http.authorizeHttpRequests(auth -> auth
                // -----------------------------------------------
                // 2-1. 인증 없이 접근 가능한 페이지 (permitAll)
                // - 로그인, 회원가입, SNS 연동 등
                // - 정적 리소스 (CSS, JS, 이미지)
                // -----------------------------------------------
                .requestMatchers(
                    "/",                      // ✅ 루트 경로 추가 (MainController에서 /login으로 리다이렉트)
                    "/find_password",		  // 비밀번호 찾기 페이지 12/16
                    "/password/**",			  // 비밀번호 찾기 처리 12/16
                    "/login",                 // 로그인 페이지
                    "/perform_login",         // 로그인 처리 (Spring Security가 가로챔)
                    "/signup_step1",          // 회원가입 1단계
                    "/signup_step2",          // 회원가입 2단계
                    "/member/signup",         // 회원가입 처리
                    "/member/checkId",        // 아이디 중복 체크
                    "/member/authenticateStudent", // 학생 인증
                    "/sns/link",              // SNS 연동 페이지
                    "/sns/skip",              // SNS 연동 건너뛰기
                    "/oauth2/**",             // ✅ OAuth2 관련 경로 (카카오, 네이버, 구글 로그인)
                    "/css/**",                // CSS 파일
                    "/js/**",                 // JavaScript 파일
                    "/images/**",             // 이미지 파일
                    "/error"                  // 에러 페이지
                ).permitAll()
                
                // -----------------------------------------------
                // 2-2. 권한별 대시보드 접근 제어
                // ⚠️ 수정: hasRole 제거하고 authenticated만 사용
                // 이유: SuccessHandler에서 이미 권한별로 리다이렉트 처리하므로
                //      여기서 중복 제어하면 충돌 가능
                // -----------------------------------------------
                .requestMatchers(
                    "/student_dashboard",
                    "/professor_dashboard",
                    "/admin_dashboard"
                ).authenticated()  // 인증만 필요 (권한은 SuccessHandler에서 처리)
                
                // -----------------------------------------------
                // 2-3. 공통 기능 페이지 (인증만 필요, 권한 무관)
                // -----------------------------------------------
                .requestMatchers(
                    "/mypage",           // 마이페이지
                    //"/mypage/**",        // 마이페이지 하위 경로 (정보 수정, 비밀번호 변경 등) // 권한별 페이지시 필요 지금은 필요없음
                    "/attendance",       // 출석관리
                    "/courses",          // 강의조회
                    "/timetable",        // 시간표
                    "/graduation",       // 졸업관리
                    "/community",        // 커뮤니티
                    "/chat"              // 채팅
                ).authenticated()
                
                // -----------------------------------------------
                // 2-4. 나머지 모든 요청은 인증 필요 (로그인 성공 시 인증완료이므로 로그인 이후에 모든 페이지 접근 가능)
                // -----------------------------------------------
                .anyRequest().authenticated()
        );

        // ===================================================
        // 3. OAuth2 로그인 설정 (카카오, 네이버, 구글 등)
        // ===================================================
        http.oauth2Login(oauth -> oauth
                .loginPage("/login")  // OAuth2 로그인 시작 페이지
                .successHandler(oauth2SuccessHandler)  // 로그인 성공 시 처리
        );
        
        // ===================================================
        // 4. 폼 기반 로그인 설정 (일반 ID/PW 로그인)
        // ===================================================
        http.formLogin(form -> form
                .loginPage("/login")                    // 로그인 페이지 경로
                .loginProcessingUrl("/perform_login")   // 로그인 처리 URL (form action)
                .usernameParameter("memberId")          // 로그인 폼의 ID 파라미터명
                .passwordParameter("password")          // 로그인 폼의 PW 파라미터명
                .successHandler(localAuthSuccessHandler) // 로그인 성공 시 핸들러
                .failureUrl("/login?error")             // 로그인 실패 시 리다이렉트 (쿼리 파라미터)${param.error}
                .permitAll()
        );

        // ===================================================
        // 5. 로그아웃 설정
        // ===================================================
        http.logout(logout -> logout
                .logoutUrl("/logout")                    // 로그아웃 URL
                .addLogoutHandler(oAuth2LogoutHandler)   // 커스텀 로그아웃 핸들러 (SNS 토큰 삭제 등)
                .logoutSuccessUrl("/login?logout")       // 로그아웃 성공 시 리다이렉트
                .invalidateHttpSession(true)             // 세션 무효화
                .deleteCookies("JSESSIONID")             // 쿠키 삭제
                .permitAll()
        );
        
        // ===================================================
        // 6. 세션 관리 설정 (동시 로그인 차단)
        // 📌 한 계정당 최대 1개의 세션만 허용
        // ===================================================
        http.sessionManagement(session -> session
                .maximumSessions(1)                     // 최대 동시 세션 개수
                .maxSessionsPreventsLogin(true)         // 기존 세션 유지, 새 로그인 차단
                .sessionRegistry(sessionRegistry())     // 세션 레지스트리 사용
        );
        
        // ===================================================
        // 7. 인증 실패 시 처리 (AuthenticationEntryPoint)
        // 📌 인증되지 않은 사용자가 보호된 페이지 접근 시 로그인 페이지로 리다이렉트
        // ===================================================
        http.exceptionHandling(exception -> exception
                .authenticationEntryPoint((request, response, authException) -> {
                    // 원래 요청한 URL을 파라미터로 전달
                    String requestUri = request.getRequestURI();
                    response.sendRedirect("/login?redirect=" + requestUri);
                })
        );

        return http.build();
    }
}