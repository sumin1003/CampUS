package com.example.hyeyoon.repository;

import java.util.HashMap;
import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Repository
public class FriendsRepository {

	@Autowired
	private SqlSessionTemplate sess;
	
	
	// 채팅방 목록 전체 조회
	public List<HashMap> getChattingRoomList(int mNum) {
		List<HashMap> result = sess.selectList("mappers.hyeyoonMapper.FriendsMapper.getChattingRoomList", mNum);
		
		return result;
	}
	
	
	// 채팅방 있는지 확인
	public String checkFriendsIsExist(int mNum, int fNum) {
		HashMap users = new HashMap();
		users.put("mNum", mNum);
		users.put("fNum", fNum);
		
		String result = sess.selectOne("mappers.hyeyoonMapper.FriendsMapper.checkFriendsIsExist", users);
		
		return result;
	}
	
	// 채팅방 만들기 (Friends 테이블 is_exist 'Y' 로 수정)
	public int updateFriendsIsExist(int mNum, int fNum) {
		HashMap users = new HashMap();
		users.put("mNum", mNum);
		users.put("fNum", fNum);
		
		int result = sess.update("mappers.hyeyoonMapper.FriendsMapper.updateFriendsIsExist", users);
		
		return result;
	}
	
	// 회원의 친구 목록 불러오기
	public List<HashMap> getFriendsList(int mNum) {
		List<HashMap> result = sess.selectList("mappers.hyeyoonMapper.FriendsMapper.getFriendsList", mNum);
		
		//log.info(result.toString());
		
		return result;
	}
	
	// 친구 검색
	public HashMap searchFriends(int mNum) {
		HashMap result = sess.selectOne("mappers.hyeyoonMapper.FriendsMapper.searchFriends", mNum);
		
		//log.info(result.toString());
		
		return result;
	}
	
	
	// 친구 관계인지 확인
	public int checkFriend(int mNum, int fNum) {
		HashMap users = new HashMap();
		users.put("mNum", mNum);
		users.put("fNum", fNum);
		
		int result = sess.selectOne("mappers.hyeyoonMapper.FriendsMapper.checkFriend", users);
		
		return result;
	}

	// 친구 추가
	public int addFriend(int mNum, int fNum) {
		HashMap users = new HashMap();
		users.put("mNum", mNum);
		users.put("fNum", fNum);
		
		int result = sess.insert("mappers.hyeyoonMapper.FriendsMapper.addFriend", users);
		
		return result;
	}
	
	// 친구 삭제
	public int deleteFriend(int mNum, int fNum) {
		HashMap users = new HashMap();
		users.put("mNum", mNum);
		users.put("fNum", fNum);
		
		int result = sess.delete("mappers.hyeyoonMapper.FriendsMapper.deleteFriend", users);
		
		return result;
	}
	
	
	// 주현 코드 회원 탈퇴시 모든 친구 관계 비활성화
	public int deactivateAllFriendships(int memberNumber) {
		return sess.update("mappers.hyeyoonMapper.FriendsMapper.deactivateAllFriendships", memberNumber);
	}
	
	// 주현 코드 회원 탈퇴시 모든 친구 관계 삭제 (선택사항)
	public int deleteAllFriendships(int memberNumber) {
		return sess.delete("mappers.hyeyoonMapper.FriendsMapper.deleteAllFriendships", memberNumber);
	}
	
	// 주현 코드 특정 회원이 포함된 모든 roomId 조회
	public List<String> getAllRoomIdsByMember(int memberNumber) {
		return sess.selectList("mappers.hyeyoonMapper.FriendsMapper.getAllRoomIdsByMember", memberNumber);
	}
	
}
