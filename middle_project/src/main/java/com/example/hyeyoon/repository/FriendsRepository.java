package com.example.hyeyoon.repository;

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
	public List<MemberVO> getFriendsList(MemberVO vo) {
		List<MemberVO> result = sess.selectList("mappers.hyeyoonMapper.FriendsMapper", vo);
		
		log.info(result.toString());
		
		return result;
	}
	
}
