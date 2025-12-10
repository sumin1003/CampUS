package com.example.config; // 적절한 패키지명으로 변경

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 애플리케이션 시작 시 기존 평문 비밀번호를 BCrypt 해시 값으로 변환하여 출력하는 유틸리티 클래스입니다.
 * * ⚠️ 이 코드를 실행하여 얻은 해시 값을 복사한 후, DB UPDATE 쿼리에 사용하여
 * 기존 교수/관리자 계정의 비밀번호를 안전하게 교체해야 합니다.
 */
//@Component
public class PasswordHashGenerator implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;

    // PasswordEncoder 빈이 자동으로 주입됩니다.
    public PasswordHashGenerator(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Spring Boot 애플리케이션 시작 후 run() 메서드가 자동 실행됩니다.
     */
    @Override
    public void run(String... args) throws Exception {
        System.out.println("==========================================================================");
        System.out.println("✅ 초기 계정 비밀번호 해시 값 생성 (DB 업데이트용)");
        System.out.println("==========================================================================");

        // 평문 비밀번호 목록 정의 (DB에 현재 저장되어 있는 평문 비밀번호)
        Map<String, String> initialPasswords = new HashMap<>();
        initialPasswords.put("10000001 (교수 1)", "prof1_pass");
        initialPasswords.put("10000002 (교수 2)", "prof2_pass");
        initialPasswords.put("10000003 (교수 3)", "prof3_pass");
        initialPasswords.put("10000004 (교수 4)", "prof4_pass");
        initialPasswords.put("10000005 (교수 5)", "prof5_pass");
        initialPasswords.put("ADMIN1 (관리자 1)", "admin1_pass");
        
        System.out.println("| 회원 ID/구분 | 평문 비밀번호 | 생성된 BCrypt 해시 값 (복사 대상) |");
        System.out.println("|--------------|---------------|----------------------------------|");

        initialPasswords.forEach((memberId, rawPass) -> {
            String encryptedHash = passwordEncoder.encode(rawPass);
            
            System.out.printf("| %-12s | %-13s | %s |\n", memberId, rawPass, encryptedHash);
            
            // 실제 UPDATE 구문에 바로 사용할 수 있도록 추가 출력 (옵션)
            // System.out.println("--- SQL UPDATE 구문 예시 (DB 툴에서 실행):");
            // System.out.println("UPDATE MEMBER SET MEMBER_PASSWORD = '" + encryptedHash + "' WHERE MEMBER_ID = '" + memberId.split(" ")[0] + "';");
        });

        System.out.println("==========================================================================");
        System.out.println("위의 '생성된 BCrypt 해시 값'을 복사하여 DB UPDATE 쿼리에 사용해야 합니다.");
        System.out.println("이 작업 후에는 이 클래스는 삭제하거나 @Component 주석 처리를 권장합니다.");
        System.out.println("==========================================================================");
    }
}