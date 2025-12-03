package com.example.hyeyoon.service;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hyeyoon.domain.MemberVO;
import com.example.hyeyoon.repository.FriendsRepository;

import lombok.extern.slf4j.Slf4j;



@Slf4j
@Service
public class FriendsService {
	
	@Autowired
	private FriendsRepository friendsRepo;
	
	
	// 회원 친구목록 가져오기
	public List<HashMap> getFriendsList(int mNum) {
		log.info("FriendsSercice : getFriendsList() 호출");
		return friendsRepo.getFriendsList(mNum);
	}
	
	// 친구 검색
	public HashMap searchFriends(int mNum) {
		log.info("FriendsService : searchFriends() 호출");
		return friendsRepo.searchFriends(mNum);
	}
	
}
