package com.example.hyeyoon.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;


@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer{

	// SockJS 지원 엔드포인트 등록(브라우저 호환성)
	@Override
	public void registerStompEndpoints(StompEndpointRegistry registry) {
		registry.addEndpoint("/ws")				// 클라이언트가 연결할 URL: /ws
				.setAllowedOriginPatterns("*")  // CORS 허용 (개발용). 운영 시엔 도메인 제한 권장
				.withSockJS();					// SockJS fallback 허용
	}

	// 클라이언트가 메시지를 보낼 때 앞에 붙일 prefix
	// 클라이언트 -> 서버 : /app/** 로 보낸다.
	@Override
	public void configureMessageBroker(MessageBrokerRegistry registry) {
		// 서버에서 클라이언트에게 메시지를 push 하는 경로
		registry.enableSimpleBroker("/topic");  			// 서버 -> 클라이언트 브로드태스트용 prefix
		registry.setApplicationDestinationPrefixes("/app"); // 클라이언트가 보낸 메시지를 handler에 매핑할 prefix
	}
	
}
