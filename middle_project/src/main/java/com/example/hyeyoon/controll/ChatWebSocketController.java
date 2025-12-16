package com.example.hyeyoon.controll;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.example.hyeyoon.domain.ChatMessageVO;
import com.example.hyeyoon.service.ChatMessageService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequiredArgsConstructor
public class ChatWebSocketController {
	
	private final SimpMessagingTemplate template;
	private final ChatMessageService chatMessageService;
	
	
	@MessageMapping("/chat/send")
	public void sendMessage(ChatMessageVO message) {
		
		// 1) DB 저장
		ChatMessageVO saved = chatMessageService.save(message);
		
		// log.info("1) DB 저장");
		
		// 2) roomId 기준으로 broadcast
		template.convertAndSend(
				"/topic/chat/" + saved.getRoomId(),
				saved
		);
		
		/*
			template.convertAndSendToUser(
				receiverId,
				"/queue/chat", 
				saved
			)
		*/
		
	}
	
}
