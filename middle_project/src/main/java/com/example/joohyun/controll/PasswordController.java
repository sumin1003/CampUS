package com.example.joohyun.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.joohyun.repository.MemberRepository;
import com.example.joohyun.service.PasswordService;

import lombok.extern.slf4j.Slf4j;

/**
 * 비밀번호 찾기 컨트롤러
 * 
 * 주요 기능:
 * 1. 비밀번호 찾기 페이지 표시
 * 2. 인증번호 이메일 발송
 * 3. 인증번호 검증 및 비밀번호 변경
 */
@Slf4j
@Controller
public class PasswordController {
    
    @Autowired
    private PasswordService passwordService;
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    /**
     * 비밀번호 찾기 페이지 표시
     * 
     * @return 비밀번호 찾기 페이지 (find_password.jsp)
     */
    @GetMapping("/find_password")
    public String findForm() {
        log.info("비밀번호 찾기 페이지 요청");
        return "/find_password";
    }
    
    /**
     * 인증번호 이메일 발송
     * 
     * 처리 흐름:
     * 1. 아이디 + 이메일이 일치하는 회원인지 확인
     * 2. 6자리 랜덤 인증번호 생성
     * 3. DB에 인증번호 저장 (10분 유효)
     * 4. Gmail API를 통해 이메일 발송
     * 
     * @param memberId 사용자가 입력한 아이디
     * @param email 사용자가 입력한 이메일
     * @param ra RedirectAttributes (메시지 전달용)
     * @return 비밀번호 찾기 페이지로 리다이렉트
     */
    @PostMapping("/password/sendCode")
    public String sendCode(
            @RequestParam String memberId,
            @RequestParam String email,
            RedirectAttributes ra
    ) {
        log.info("인증번호 발송 요청 - 아이디: {}, 이메일: {}", memberId, email);
        
        try {
            // PasswordService에서 회원 검증 및 인증번호 발송 처리
            boolean result = passwordService.sendAuthCode(memberId, email);

            if (!result) {
                // 아이디 또는 이메일이 일치하지 않는 경우
                log.warn("인증번호 발송 실패 - 회원 정보 불일치: {}", memberId);
                ra.addFlashAttribute("msg", "아이디 또는 이메일이 올바르지 않습니다.");
                return "redirect:/find_password";
            }

            // 인증번호 발송 성공
            log.info("인증번호 발송 성공 - 아이디: {}", memberId);
            ra.addFlashAttribute("msg", "인증번호가 이메일로 전송되었습니다. 10분 내에 입력해주세요.");
            
            // ⭐ STEP 2 폼을 활성화하기 위해 memberId를 전달
            ra.addFlashAttribute("memberId", memberId);
            ra.addFlashAttribute("email", email);
            
            return "redirect:/find_password";
            
        } catch (Exception e) {
            // 이메일 발송 중 오류 발생 (네트워크, Gmail API 오류 등)
            log.error("인증번호 발송 중 오류 발생: {}", e.getMessage(), e);
            ra.addFlashAttribute("msg", "인증번호 발송 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요.");
            return "redirect:/find_password";
        }
    }

    /**
     * 인증번호 검증 및 비밀번호 변경
     * 
     * 처리 흐름:
     * 1. 인증번호 유효성 검증 (DB 조회)
     * 2. 새 비밀번호 암호화 (BCrypt)
     * 3. DB에 비밀번호 업데이트
     * 4. 사용된 인증번호 삭제 (재사용 방지)
     * 
     * @param memberId 아이디 (히든 필드로 전달됨)
     * @param code 사용자가 입력한 인증번호
     * @param newPassword 사용자가 입력한 새 비밀번호
     * @param ra RedirectAttributes (메시지 전달용)
     * @return 성공 시 로그인 페이지로, 실패 시 비밀번호 찾기 페이지로 리다이렉트
     */
    @PostMapping("/password/reset")
    public String reset(
            @RequestParam String memberId,
            @RequestParam String code,
            @RequestParam String newPassword,
            RedirectAttributes ra
    ) {
        log.info("비밀번호 변경 요청 - 아이디: {}", memberId);
        
        try {
            // 1. 인증번호 검증 (DB에서 memberId + code + 유효시간 체크)
            if (!passwordService.verifyCode(memberId, code)) {
                log.warn("인증번호 검증 실패 - 아이디: {}, 코드: {}", memberId, code);
                ra.addFlashAttribute("msg", "인증번호가 올바르지 않거나 만료되었습니다.");
                ra.addFlashAttribute("memberId", memberId); // STEP 2 폼 유지
                return "redirect:/find_password";
            }

            // 2. 비밀번호 암호화 (BCrypt)
            String encodedPassword = passwordEncoder.encode(newPassword);
            log.info("비밀번호 암호화 완료");

            // 3. DB에 새 비밀번호 저장
            memberRepository.updatePasswordByMemberId(memberId, encodedPassword);
            log.info("비밀번호 업데이트 완료 - 아이디: {}", memberId);

            // 4. 사용된 인증번호 삭제 (재사용 방지)
            memberRepository.deleteOld(memberId);
            log.info("인증번호 삭제 완료 - 아이디: {}", memberId);

            // 5. 성공 메시지와 함께 로그인 페이지로 리다이렉트
            ra.addFlashAttribute("msg", "비밀번호가 성공적으로 변경되었습니다. 새 비밀번호로 로그인해주세요.");
            return "redirect:/login";
            
        } catch (Exception e) {
            // 비밀번호 변경 중 오류 발생
            log.error("비밀번호 변경 중 오류 발생: {}", e.getMessage(), e);
            ra.addFlashAttribute("msg", "비밀번호 변경 중 오류가 발생했습니다. 다시 시도해주세요.");
            ra.addFlashAttribute("memberId", memberId); // STEP 2 폼 유지
            return "redirect:/find_password";
        }
    }
}