package com.example.hyeyoon.service;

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
	public List<MemberVO> getFriendsList(MemberVO vo) {
		return friendsRepo.getFriendsList(vo);
	}
	
}
