package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * PasswordEncoder를 별도의 Configuration으로 분리하여 
 * SecurityConfig와의 순환 참조를 방지합니다.
 */
@Configuration
public class PasswordEncoderConfig {
    
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new PasswordEncoder() {
	        private final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

	        @Override
	        public String encode(CharSequence rawPassword) {
	        	return "{bcrypt}" + bcrypt.encode(rawPassword);
	        }

	        @Override
	        public boolean matches(CharSequence rawPassword, String encodedPassword) {
	            // BCrypt 비밀번호인지 확인
	            if (encodedPassword.startsWith("{bcrypt}")) {
	                return bcrypt.matches(rawPassword, encodedPassword.substring(8));
	            }
	            // 평문 비교
	            return rawPassword.toString().equals(encodedPassword);
	        }
	    };
	}

}