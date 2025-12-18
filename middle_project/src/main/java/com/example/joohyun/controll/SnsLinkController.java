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

/**
 * SNS 연동 컨트롤러
 * ✅ 수정: member_id 대신 member_number로 계정 인증
 */
@Controller
@RequestMapping("/sns")
public class SnsLinkController {

    @Autowired
    private SnsLinkService snsLinkService;

    /**
     * SNS 연동 페이지 뷰 (GET /sns/link)
     * ⭐ 수정 사항: 이미 인증된 사용자는 바로 대시보드로 리다이렉트
     */
    @GetMapping("/link")
    public String snsLinkPage(HttpSession session) {
        
        // 1. 세션에서 현재 로그인된 Member 정보 확인
        Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
        
        // 2. 이미 Member 정보가 세션에 있으면 연동 페이지를 건너뛰고 바로 대시보드로 이동
        if (memberNumber != null) {
            System.out.println("✅ SNS 인증은 완료되었으며, 이미 연동된 계정입니다. 대시보드로 즉시 리다이렉트.");
            String memberRole = (String) session.getAttribute("MEMBER_ROLE");
            return getRedirectPageByRole(memberRole);
        }

        // 3. 임시 SNS 정보만 있고 Member 정보가 없다면, 연동 페이지(/sns/link.jsp) 표시
        System.out.println("⚠️ SNS 인증 완료, 기존 계정과의 연동 필요. 연동 페이지 표시.");
        return "sns_link";
    }

    /**
     * SNS 연동 건너뛰고 회원가입 진행 (GET /sns/skip)
     */
    @GetMapping("/skip")
    public String skipSnsLink(HttpSession session) {
        session.removeAttribute("tempSnsType");
        session.removeAttribute("tempSnsUserId");
        session.removeAttribute("tempSnsId");
        
        System.out.println("↩ SNS 연동 건너뛰기. 회원가입 1단계로 이동");
        return "redirect:/signup_step1";
    }

    /**
     * ✅ 수정: 기존 계정에 SNS 정보 연결 및 로그인 처리 (POST /sns/link)
     * - member_number/비밀번호로 본인 인증 후, SNS 정보를 기존 계정에 연결하고 즉시 로그인 처리합니다.
     * 
     * @param memberNumber 회원 번호 (학번/교수코드/관리자코드) - 기존 member_id 대신 사용
     * @param password 비밀번호 (본인 확인용)
     */
    @PostMapping("/link")
    public String linkSnsAccount(HttpSession session,
                                 @RequestParam Integer memberNumber,  // ✅ String → Integer, 파라미터명 변경
                                 @RequestParam String password) {

        String tempSnsType = (String) session.getAttribute("tempSnsType");
        String tempSnsUserId = (String) session.getAttribute("tempSnsUserId");
        Integer tempSnsId = (Integer) session.getAttribute("tempSnsId");

        // 1. 세션에 임시 SNS 정보가 없으면 에러 (재로그인 요청)
        if (tempSnsType == null || tempSnsUserId == null || tempSnsId == null) {
            System.out.println("❌ 세션 정보 없음. 연동 재시도 필요.");
            return "redirect:/login?error=sessionExpired";
        }
        
        System.out.println("=== SNS 계정 연동 처리 ===");
        System.out.printf("=== 기존 계정에 SNS 연동 시작 (Member Number: %d, SNS_ID: %d) ===\n", memberNumber, tempSnsId);
        
        // 2. SNS 연동 처리 (member_number, 비밀번호 검증 및 DB 업데이트 포함)
        boolean linkSuccess = snsLinkService.linkSnsToExistingAccount(memberNumber, password, tempSnsId);

        if (!linkSuccess) {
            System.out.println("❌ SNS 연동 실패: 회원번호/비밀번호 불일치 또는 이미 연동된 계정");
            return "redirect:/sns/link?error=authFailed"; 
        }

        System.out.println("✅ 연동 완료");
        
        // 3. 갱신된 회원 정보 조회
        MemberVO member = snsLinkService.findMemberByMemberNumber(memberNumber);
        
        if (member == null) {
            System.out.println("❌ 연동 후 MEMBER 객체를 찾을 수 없습니다.");
            return "redirect:/login?error=memberNotFoundAfterLink";
        }
        
        System.out.println("=== Member Number로 회원 정보 조회 완료 ===");
        
        // 4. 세션 초기화 및 회원 정보 저장
        session.setAttribute("MEMBER_NUMBER", member.getMember_number());
        session.setAttribute("MEMBER_ROLE", member.getMember_role());
        session.setAttribute("SNS_TYPE", tempSnsType);
        session.setAttribute("SNS_USER_ID", tempSnsUserId);
        
        session.removeAttribute("tempSnsType");
        session.removeAttribute("tempSnsUserId");
        session.removeAttribute("tempSnsId");
        
        // 5. [403 Forbidden 해결을 위한 핵심 로직] 
        // Spring Security Context에 사용자 Role(권한) 부여 및 Session에 저장
        String roleName = member.getMember_role().toUpperCase();
        String principalId = String.valueOf(member.getMember_number());

        Authentication authentication = new UsernamePasswordAuthenticationToken(
            principalId,
            null,
            Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + roleName))
        );
        
        SecurityContextHolder.getContext().setAuthentication(authentication);
        session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());
        
        System.out.println("✅ Spring Security Context 업데이트 및 세션 저장 완료 (ROLE: ROLE_" + roleName + ")");

        // 6. 권한별 페이지로 이동
        System.out.println("✅ SNS 연동 및 로그인 완료");
        return getRedirectPageByRole(member.getMember_role());
    }

    /**
     * 사용자 역할에 따라 리다이렉트할 경로를 반환합니다.
     * ✅ 수정: 권한별 컨트롤러 경로로 변경
     */
    private String getRedirectPageByRole(String role) {
        if (role == null) {
            System.out.println("❌ 사용자 역할(Role)이 설정되지 않았습니다. 기본 페이지로 이동.");
            return "redirect:/login";
        }
        
        return switch (role.toUpperCase()) {
            case "ADMIN" -> "redirect:/admin_dashboard";      // AdminDashboardController
            case "PROFESSOR" -> "redirect:/professor_dashboard";  // ProfessorDashboardController
            case "STUDENT" -> "redirect:/student_dashboard";      // StudentDashboardController
            default -> "redirect:/login";
        };
    }
}