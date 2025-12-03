package com.example.hyeyoon.repository;

import java.util.HashMap;
import java.util.List;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.hyeyoon.domain.MemberVO;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Repository
public class FriendsRepository {

	@Autowired
	private SqlSessionTemplate sess;
	
	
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
	
}
