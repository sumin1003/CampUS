package com.example.hyeyoon.domain;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Document(collection="chat_messages")
@Data
@NoArgsConstructor
@AllArgsConstructor  // 생성자 (@Data 에 포함 안됨)
@Builder   // 최근에 많이 씀 (Factory 패턴도 있음) 이미 생성자를 넘김
public class ChatMessageVO {
	
	@Id
	private String id;
	
	private String roomId;
	private String senderId;
	private String receiverId;
	private String content;
	
	private LocalDateTime createdAt;
	
}
