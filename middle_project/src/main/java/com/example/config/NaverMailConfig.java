package com.example.config;

import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

/**
 * 네이버 SMTP 설정 12/16
 */
@Configuration
public class NaverMailConfig {

    @Value("${spring.mail.username}")
    private String mailUsername; // 네이버 아이디

    @Value("${spring.mail.password}")
    private String mailPassword; // 네이버 비밀번호

    @Bean
    public JavaMailSender javaMailSender() throws MessagingException {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        
        mailSender.setHost("smtp.naver.com");
        mailSender.setPort(465); // SSL 포트
        mailSender.setUsername(mailUsername);
        mailSender.setPassword(mailPassword);
        mailSender.setProtocol("smtp");

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.enable", "true"); // SSL 활성화
        props.put("mail.smtp.ssl.trust", "smtp.naver.com");
        props.put("mail.debug", "false"); // 필요 시 true로 설정

        return mailSender;
    }
}
