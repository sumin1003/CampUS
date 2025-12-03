package com.example.joohyun.controll;

import java.util.Collections;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.SnsLinkService;

@Controller
@RequestMapping("/sns")
public class SnsLinkController {

    @Autowired
    private SnsLinkService snsLinkService;

    // SNS 연동 페이지 뷰 (GET /sns/link)
    // ⭐ 수정 사항: 이미 인증된 사용자는 바로 대시보드로 리다이렉트
    @GetMapping("/link")
    public String snsLinkPage(HttpSession session) {
        
        // 1. 세션에서 현재 로그인된 Member 정보 확인 (SNS 인증 성공 후 SuccessHandler가 저장했을 가능성)
        MemberVO member = (MemberVO) session.getAttribute("MEMBER");
        
        // 2. 이미 Member 객체가 세션에 있고 유효하다면, 연동 페이지를 건너뛰고 바로 대시보드로 이동
        if (member != null) {
            System.out.println("✅ SNS 인증은 완료되었으며, 이미 연동된 계정입니다. 대시보드로 즉시 리다이렉트.");
            return getRedirectPageByRole(member.getMember_role());
        }

        // 3. 임시 SNS 정보만 있고 Member 정보가 없다면, 연동 페이지(/sns/link.jsp) 표시
        System.out.println("⚠️ SNS 인증 완료, 기존 계정과의 연동 필요. 연동 페이지 표시.");
        return "sns_link"; // src/main/webapp/WEB-INF/views/sns_link.jsp
    }

    // SNS 연동 건너뛰고 회원가입 진행 (GET /sns/skip)
    @GetMapping("/skip")
    public String skipSnsLink(HttpSession session) {
        // 임시 SNS 정보 세션을 비우고 회원가입으로 이동
        session.removeAttribute("tempSnsType");
        session.removeAttribute("tempSnsUserId");
        session.removeAttribute("tempSnsId");
        
        System.out.println("⏩ SNS 연동 건너뛰기. 회원가입 1단계로 이동");
        return "redirect:/signup_step1";
    }

    /**
     * 기존 계정에 SNS 정보 연결 및 로그인 처리 (POST /sns/link)
     * - 학번/비밀번호로 본인 인증 후, SNS 정보를 기존 계정에 연결하고 즉시 로그인 처리합니다.
     */
    @PostMapping("/link")
    public String linkSnsAccount(HttpSession session,
                                 @RequestParam String memberNumber, 
                                 @RequestParam String password) {

        String tempSnsType = (String) session.getAttribute("tempSnsType");
        String tempSnsUserId = (String) session.getAttribute("tempSnsUserId");
        Long tempSnsId = (Long) session.getAttribute("tempSnsId");

        // 1. 세션에 임시 SNS 정보가 없으면 에러 (재로그인 요청)
        if (tempSnsType == null || tempSnsUserId == null || tempSnsId == null) {
            System.out.println("❌ 세션 정보 없음. 연동 재시도 필요.");
            return "redirect:/login?error=sessionExpired";
        }
        
        System.out.println("=== SNS 계정 연동 처리 ===");
        System.out.printf("=== 기존 계정에 SNS 연동 시작 (ID: %s, SNS_ID: %d) ===\n", memberNumber, tempSnsId);
        
        // 2. SNS 연동 처리 (학번, 비밀번호 검증 및 DB 업데이트 포함)
        // snsLinkService.linkSnsToExistingAccount(memberNumber, password, tempSnsId) 메서드가
        // MemberNumber를 Long 타입으로 받지 않고 String으로 받는다고 가정하고 그대로 사용합니다.
        boolean linkSuccess = snsLinkService.linkSnsToExistingAccount(memberNumber, password, tempSnsId);

        if (!linkSuccess) {
            System.out.println("❌ SNS 연동 실패: 학번/비밀번호 불일치 또는 이미 연동된 계정");
            // 연동 실패 시 에러 파라미터와 함께 연동 페이지로 돌아가기
            return "redirect:/sns/link?error=authFailed"; 
        }

        System.out.println("✅ 연동 완료");
        
        // 3. 갱신된 회원 정보 조회
        // memberNumber가 String으로 들어오므로 Long으로 변환해야 함.
        Long memberNum = Long.parseLong(memberNumber);
        MemberVO member = snsLinkService.findMemberByMemberNumber(String.valueOf(memberNum));
        
        if (member == null) {
            System.out.println("❌ 연동 후 MEMBER 객체를 찾을 수 없습니다.");
            return "redirect:/login?error=memberNotFoundAfterLink";
        }
        
        System.out.println("=== Login ID로 회원 정보 조회 완료 ===");
        
        // 4. 세션 초기화 및 MEMBER 객체 저장
        session.setAttribute("MEMBER", member); // 사용자 세션 정보 저장
        session.removeAttribute("tempSnsType");
        session.removeAttribute("tempSnsUserId");
        session.removeAttribute("tempSnsId");
        
        // ==========================================================
        // 5. [403 Forbidden 해결을 위한 핵심 로직] 
        // Spring Security Context에 사용자 Role(권한) 부여 및 Session에 저장
        String roleName = member.getMember_role().toUpperCase(); // 예: "STUDENT"
        
        String principalId = String.valueOf(member.getMember_number()); // memberNumber 대신 member_number (Long) 사용

        // 5-1. Authentication 객체 생성
        Authentication authentication = new UsernamePasswordAuthenticationToken(
            principalId, // Principal: 사용자 식별 정보 (학번/교수코드)
            null, // Credentials: 인증 성공 후에는 null로 두는 것이 일반적
            Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + roleName))
        );
        
        // 5-2. SecurityContextHolder에 인증 정보를 설정
        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        // 5-3. Security Context를 HTTP Session에 명시적으로 저장 (리다이렉트 후 권한 유지)
        session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());
        
        System.out.println("✅ Spring Security Context 업데이트 및 세션 저장 완료 (ROLE: ROLE_" + roleName + ")");
        // ==========================================================

        // 6. 권한별 페이지로 이동
        System.out.println("✅ SNS 연동 및 로그인 완료");
        return getRedirectPageByRole(member.getMember_role());
    }

    /**
     * 사용자 역할에 따라 리다이렉트할 경로를 반환합니다.
     */
    private String getRedirectPageByRole(String role) {
        if (role == null) {
            System.out.println("❌ 사용자 역할(Role)이 설정되지 않았습니다. 기본 페이지로 이동.");
            return "redirect:/default/home";
        }
        
        return switch (role.toUpperCase()) {
            case "ADMIN" -> "redirect:/admin/admin_dashboard";
            case "PROFESSOR" -> "redirect:/professor/professor_dashboard";
            case "STUDENT" -> "redirect:/student/dashboard";
            default -> "redirect:/default/home";
        };
    }
}