package com.example.joohyun.controll;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.MemberService;
import com.example.joohyun.service.SignupService;

import jakarta.servlet.http.HttpSession;

@Controller
public class SignupController {

	@Autowired
    private SignupService signupService;
	
	@Autowired
    private MemberService memberService;

    public SignupController(SignupService signupService, MemberService memberService) {
        this.signupService = signupService;
        this.memberService = memberService;
    }

    // ===============================
    // Step 1: 회원가입 페이지 (약관동의 등)
    // ===============================
    @GetMapping("/signup_step1")
    public String signupStep1() {
        System.out.println("✅ 회원가입 Step1 페이지 진입");
        return "signup_step1"; 
    }

    // ===============================
    // Step 2: 회원 정보 입력 및 학생 인증
    // ===============================
    @GetMapping("/signup_step2")
    public String signupStep2() {
        System.out.println("✅ 회원가입 Step2 페이지 진입");
        return "signup_step2"; 
    }

    // ===============================
    // 최종 회원가입 처리
    // ===============================
    @PostMapping("/member/signup")
    public String completeSignup(
            @RequestParam Integer member_number,
            @RequestParam String member_name,
            @RequestParam String member_id,
            @RequestParam String member_password,
            @RequestParam String member_phone,
            @RequestParam String member_email,
            @RequestParam String isAuthenticated,
            HttpSession session
    ) {
        System.out.println("=== 회원가입 처리 시작 ===");
        System.out.println("학번: " + member_number + ", 이름: " + member_name);
        System.out.println("로그인ID: " + member_id + ", 이메일: " + member_email);
        System.out.println("학적 인증 상태: " + isAuthenticated);

        // 1. 학적 인증이 완료되지 않았다면 가입 불가
        if (!"true".equals(isAuthenticated)) {
            System.out.println("❌ 학적 인증이 완료되지 않았습니다");
            return "redirect:/signup_step2?error=authRequired";
        }

        // 2. 학번과 이름이 학적 DB에 존재하는지 확인
        if (!signupService.verifyStudentExists(member_number, member_name)) {
            System.out.println("❌ 학번/이름이 학적 DB와 일치하지 않습니다");
            return "redirect:/signup_step2?error=notMatched";
        }

        // 3. 이미 가입된 학번인지 확인
        if (signupService.isAlreadyRegistered(member_number)) {
            System.out.println("❌ 이미 가입된 학번입니다: " + member_number);
            return "redirect:/signup_step2?error=alreadyMember";
        }

        // 4. 아이디 중복 체크 (추가 보안)
        if (signupService.isIdDuplicate(member_id)) {
            System.out.println("❌ 이미 사용 중인 아이디: " + member_id);
            return "redirect:/signup_step2?error=duplicateId";
        }

        // 5. 이메일 중복 체크
        if (signupService.isEmailDuplicate(member_email)) {
            System.out.println("❌ 이미 사용 중인 이메일: " + member_email);
            return "redirect:/signup_step2?error=duplicateEmail";
        }

        // 6. Member 객체 생성 및 정보 설정
        MemberVO member = new MemberVO();
        member.setMember_number(member_number);       // 학번 (PK, 변경 안함)
        member.setMember_name(member_name);           // 이름 (변경 안함)
        member.setMember_id(member_id);               // 로그인 아이디
        member.setMember_password(member_password);   // 비밀번호
        member.setMember_email(member_email);         // 이메일
        member.setMember_phone(member_phone);         // 전화번호
        member.setMember_role("STUDENT");             // 회원 역할

        // 7. 회원가입 처리
        try {
            signupService.registerNewMember(member);
            System.out.println("✅ 회원가입 완료");
        } catch (Exception e) {
            System.err.println("❌ 회원가입 실패: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/signup_step2?error=failed";
        }

        // 8. 자동 로그인 처리
        MemberVO registeredMember = signupService.getMemberByMemberNumber(member_number);
        session.setAttribute("MEMBER_NUMBER", registeredMember.getMember_number());

        // 9. 권한별 페이지 리다이렉트
        return getRedirectPageByRole(registeredMember.getMember_role());
    }

    // ===============================
    // AJAX: 아이디 중복 확인
    // ===============================
    @GetMapping("/member/checkId")
    @ResponseBody
    public Map<String, Boolean> checkId(@RequestParam String memberId) {
        System.out.println("=== 아이디 중복 확인 요청 ===");
        System.out.println("입력된 아이디: " + memberId);

        Map<String, Boolean> response = new HashMap<>();
        try {
            boolean isAvailable = memberService.isMemberIdAvailable(memberId);
            System.out.println("중복 확인 결과: " + (isAvailable ? "사용 가능" : "이미 존재"));
            response.put("isAvailable", isAvailable);
        } catch (Exception e) {
            System.err.println("❌ 아이디 중복 확인 중 오류: " + e.getMessage());
            e.printStackTrace();
            response.put("isAvailable", false);
        }
        return response;
    }

    // ===============================
    // AJAX: 학생 학적 인증
    // ===============================
    @PostMapping("/member/authenticateStudent")
    @ResponseBody
    public Map<String, Boolean> authenticateStudent(@RequestBody Map<String, Object> payload) {
        System.out.println("=== 학적 인증 요청 ===");
        System.out.println("받은 페이로드: " + payload);

        Map<String, Boolean> result = new HashMap<>();

        try {
            // 1️⃣ payload에서 학번과 이름 가져오기
        	Integer memberNumber = null;
            String memberName = null;

            Object numObj = payload.get("member_number");
            if (numObj != null) {
                try {
                    // String이나 Integer로 올 수 있으므로 안전하게 처리
                    memberNumber = Integer.parseInt(numObj.toString());
                } catch (NumberFormatException e) {
                    System.err.println("❌ 학번 변환 실패: " + e.getMessage());
                    result.put("isVerified", false);
                    return result;
                }
            } else {
                System.err.println("❌ 학번 정보가 없습니다");
                result.put("isVerified", false);
                return result;
            }

            Object nameObj = payload.get("member_name");
            if (nameObj != null) {
                memberName = nameObj.toString().trim();
            } else {
                System.err.println("❌ 이름 정보가 없습니다");
                result.put("isVerified", false);
                return result;
            }

            System.out.println("학번: " + memberNumber + ", 이름: " + memberName);

            // 2️⃣ 학적 인증 서비스 호출
            boolean isVerified = signupService.verifyStudentExists(memberNumber, memberName);
            System.out.println("인증 결과: " + (isVerified ? "성공" : "실패"));
            result.put("isVerified", isVerified);

        } catch (Exception e) {
            System.err.println("❌ 학적 인증 중 예외 발생: " + e.getMessage());
            e.printStackTrace();
            result.put("isVerified", false);
        }

        return result;
    }

    // ===============================
    // 권한별 리다이렉트 페이지 결정
    // ===============================
    private String getRedirectPageByRole(String role) {
        if (role == null) return "redirect:/login";

        switch (role.toUpperCase()) {
            case "ADMIN":
                return "redirect:/admin_dashboard";
            case "PROFESSOR":
                return "redirect:/professor_dashboard";
            case "STUDENT":
                return "redirect:/student_dashboard";
            default:
                return "redirect:/login";
        }
    }
}