package com.example.hyeyoon.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.hyeyoon.domain.ChatMessageVO;

public interface ChatMessageRepository extends MongoRepository<ChatMessageVO, String>{

	List<ChatMessageVO> findByRoomIdOrderByCreatedAtAsc(String roomId);
	
	void deleteByRoomId(String roomId);
	
}
