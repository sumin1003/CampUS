package com.example.hyeyoon.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.hyeyoon.domain.ChatMessageVO;
import com.example.hyeyoon.repository.ChatMessageRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatMessageService {
	
	private final ChatMessageRepository chatMessageRepo;
	
	public ChatMessageVO save(ChatMessageVO msg) {
		//msg.setCreatedAt(java.time.LocalDateTime.now());  // 시간 추가
		msg.setCreatedAt(new java.util.Date());  // 시간 추가
		
		return chatMessageRepo.save(msg);
	}
	
	public List<ChatMessageVO> getChatMessagesByRoomId(@RequestParam String roomId) {
		return chatMessageRepo.findByRoomIdOrderByCreatedAtAsc(roomId);
	}
	
	public void deleteMessagesByRoomId(@RequestParam String roomId) {
		chatMessageRepo.deleteByRoomId(roomId);
	}
}
