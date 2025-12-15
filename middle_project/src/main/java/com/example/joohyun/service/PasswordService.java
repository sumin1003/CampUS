package com.example.joohyun.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // 트랜잭션 관리를 위해 추가

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.repository.MemberRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;

/**
 * 비밀번호 찾기 서비스
 * * 주요 기능:
 * 1. 인증번호 생성 및 이메일 발송 (네이버 SMTP 이용)
 * 2. 인증번호 검증
 */
@Slf4j
@Service
public class PasswordService {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private JavaMailSender mailSender; // NaverMailConfig 또는 기본 설정을 통해 생성된 JavaMailSender Bean 주입

    @Value("${spring.mail.username}")
    private String fromEmail; // 발신자 이메일 (예: ajrqhddl@naver.com)

    /**
     * 인증번호 생성 및 이메일 발송
     * * 처리 흐름:
     * 1. 아이디 + 이메일이 일치하는 회원 확인
     * 2. 6자리 랜덤 인증번호 생성
     * 3. 기존 인증번호 삭제 (중복 방지)
     * 4. 새 인증번호 DB 저장 (유효시간 10분)
     * 5. 네이버 SMTP를 통해 이메일 발송
     * * @param memberId 사용자 아이디
     * @param email 사용자 이메일
     * @return 성공 시 true, 실패 시 false
     * @throws MessagingException 이메일 발송 실패 시
     */
    @Transactional // DB 쓰기 작업 (delete/insert)에 트랜잭션 적용
    public boolean sendAuthCode(String memberId, String email) throws MessagingException {
        log.info("인증번호 발송 프로세스 시작 - 아이디: {}, 이메일: {}", memberId, email);
        
        try {
            // 1. 회원 존재 여부 확인 (아이디 + 이메일 모두 일치해야 함)
            MemberVO member = memberRepository.findByIdAndEmail(memberId, email);
            
            if (member == null) {
                log.warn("회원 정보를 찾을 수 없음 - 아이디: {}, 이메일: {}", memberId, email);
                return false;
            }
            
            log.info("회원 확인 완료 - 회원번호: {}", member.getMember_number());

            // 2. 6자리 랜덤 인증번호 생성 (100000 ~ 999999)
            String code = String.valueOf((int) (Math.random() * 900000) + 100000);
            log.info("인증번호 생성 완료: {}", code);

            // 3. 기존 인증번호 삭제 (이전에 발송된 인증번호가 있을 경우 삭제)
            memberRepository.deleteOld(memberId);
            log.info("기존 인증번호 삭제 완료");

            // 4. 새 인증번호 DB 저장 (유효시간: SYSDATE + 10분)
            memberRepository.insertCode(memberId, code);
            log.info("새 인증번호 DB 저장 완료");

            // 5. 이메일 발송
            sendEmail(email, code);
            log.info("인증번호 이메일 발송 완료 - 수신자: {}", email);

            return true;
            
        } catch (MessagingException e) {
            log.error("이메일 발송 실패: {}", e.getMessage(), e);
            // 트랜잭션 관리의 일관성을 위해 런타임 예외로 감싸서 던지거나, 트랜잭션이 롤백되도록 설정해야 함
            throw e; 
        } catch (Exception e) {
            log.error("인증번호 발송 중 예상치 못한 오류: {}", e.getMessage(), e);
            return false;
        }
    }

    /**
     * 네이버 SMTP를 통한 이메일 발송
     * * MimeMessage를 사용하여 HTML 형식의 이메일 발송
     * 네이버 앱 비밀번호를 사용한 인증이 JavaMailSender에 자동으로 적용됨
     * * @param toEmail 수신자 이메일
     * @param code 인증번호
     * @throws MessagingException 이메일 발송 실패 시
     */
    private void sendEmail(String toEmail, String code) throws MessagingException {
        log.info("이메일 작성 시작 - 수신자: {}", toEmail);
        
        // MimeMessage 생성
        MimeMessage message = mailSender.createMimeMessage();
        
        // MimeMessageHelper: 멀티파트, HTML 콘텐츠 등을 쉽게 설정
        // 파라미터: (message, multipart여부, 인코딩)
        MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");

        // 이메일 기본 정보 설정
        helper.setTo(toEmail);              // 수신자
        helper.setFrom("CampUS <" + fromEmail + ">");         // 발신자 (fromEmail은 application.properties의 spring.mail.username 값)
        helper.setSubject("[CampUS] 비밀번호 재설정 인증번호"); // 제목

        // 이메일 본문 (HTML 형식)
        String htmlContent = buildEmailContent(code);
        helper.setText(htmlContent, true); // true: HTML 형식으로 전송

        // 이메일 발송
        // 네이버 앱 비밀번호(App Password)를 사용한 인증이 적용됨
        mailSender.send(message);
        
        log.info("이메일 발송 완료");
    }

    /**
     * 이메일 HTML 콘텐츠 생성
     * * 깔끔하고 가독성 좋은 HTML 이메일 템플릿
     * * @param code 인증번호
     * @return HTML 형식의 이메일 본문
     */
    private String buildEmailContent(String code) {
        return String.format(
            "<div style='font-family: Arial, sans-serif; max-width: 600px; margin: 0 auto; padding: 20px;'>" +
            "  <div style='background: linear-gradient(135deg, #5b7cfa 0%%, #7c9aff 100%%); padding: 30px; border-radius: 10px; text-align: center;'>" +
            "    <h1 style='color: white; margin: 0;'>CampUS</h1>" +
            "    <p style='color: white; margin: 10px 0 0 0;'>비밀번호 재설정</p>" +
            "  </div>" +
            "  <div style='background: #f9fafb; padding: 30px; border-radius: 10px; margin-top: 20px;'>" +
            "    <h2 style='color: #1f2937; margin-top: 0;'>인증번호 안내</h2>" +
            "    <p style='color: #6b7280; line-height: 1.6;'>안녕하세요,</p>" +
            "    <p style='color: #6b7280; line-height: 1.6;'>비밀번호 재설정을 위한 인증번호를 안내드립니다.</p>" +
            "    <div style='background: white; padding: 20px; border-radius: 8px; text-align: center; margin: 20px 0;'>" +
            "      <p style='color: #6b7280; margin: 0 0 10px 0; font-size: 14px;'>인증번호</p>" +
            "      <p style='font-size: 32px; font-weight: bold; color: #5b7cfa; margin: 0; letter-spacing: 5px;'>%s</p>" +
            "    </div>" +
            "    <p style='color: #6b7280; line-height: 1.6;'>위 인증번호를 비밀번호 찾기 페이지에 입력해주세요.</p>" +
            "    <p style='color: #ef4444; font-size: 14px; line-height: 1.6;'>⚠️ 이 인증번호는 <strong>10분간 유효</strong>합니다.</p>" +
            "    <p style='color: #6b7280; font-size: 14px; line-height: 1.6;'>본인이 요청하지 않은 경우, 이 이메일을 무시하셔도 됩니다.</p>" +
            "  </div>" +
            "  <div style='text-align: center; margin-top: 20px; color: #9ca3af; font-size: 12px;'>" +
            "    <p>© 2025 CampUS. All rights reserved.</p>" +
            "  </div>" +
            "</div>",
            code
        );
    }

    /**
     * 인증번호 검증
     * * DB에서 아이디 + 인증번호 + 유효시간을 확인
     * * @param memberId 사용자 아이디
     * @param code 사용자가 입력한 인증번호
     * @return 유효한 인증번호면 true, 아니면 false
     */
    public boolean verifyCode(String memberId, String code) {
        log.info("인증번호 검증 시작 - 아이디: {}, 코드: {}", memberId, code);
        
        try {
            // DB에서 인증번호 확인
            // SELECT COUNT(*) FROM PASSWORD_RESET
            // WHERE MEMBER_ID = ? AND AUTH_CODE = ? AND EXPIRE_TIME > SYSDATE
            Integer count = memberRepository.checkCode(memberId, code);
            
            boolean isValid = count != null && count > 0;
            
            if (isValid) {
                log.info("인증번호 검증 성공 - 아이디: {}", memberId);
            } else {
                log.warn("인증번호 검증 실패 - 아이디: {}, 코드: {}", memberId, code);
            }
            
            return isValid;
            
        } catch (Exception e) {
            log.error("인증번호 검증 중 오류 발생: {}", e.getMessage(), e);
            return false;
        }
    }
}