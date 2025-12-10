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
	
	
	// 채팅방 목록 모두 가져오기
	public List<HashMap> getChattingRoomList(int mNum) {
		return friendsRepo.getChattingRoomList(mNum);
	}
	
	
	// 채팅방 있는지 확인
	public String checkFriendsIsExist(int mNum, int fNum) {
		return friendsRepo.checkFriendsIsExist(mNum, fNum);
	}
	
	// 새 채팅방 만들기 (Friends 테이블 is_exist 'Y' 로 수정)
	public int updateFriendsIsExist(int mNum, int fNum) {
		return friendsRepo.updateFriendsIsExist(mNum, fNum);
	}
	
	// 회원 친구목록 가져오기
	public List<HashMap> getFriendsList(int mNum) {
		//log.info("FriendsSercice : getFriendsList() 호출");
		return friendsRepo.getFriendsList(mNum);
	}
	
	// 친구 검색
	public HashMap searchFriends(int mNum) {
		//log.info("FriendsService : searchFriends() 호출");
		return friendsRepo.searchFriends(mNum);
	}
	
	// 친구 관계인지 확인
	public int checkFriend(int mNum, int fNum) {
		//log.info("FriendsService : checkFriend() 호출");
		return friendsRepo.checkFriend(mNum, fNum);
	}
	
	// 친구 추가
	public int addFriend(int mNum, int fNum) {
		//log.info("FriendsService : addFriend() 호출");
		return friendsRepo.addFriend(mNum, fNum);
	}
	
	// 친구 삭제
	public int deleteFriend(int mNum, int fNum) {
		log.info("FriendsService : deleteFriend() 호출");
		return friendsRepo.deleteFriend(mNum, fNum);
	}
	
}
