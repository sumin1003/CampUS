package com.example.hyeyoon.controll;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.hyeyoon.domain.MemberVO;
import com.example.hyeyoon.service.FriendsService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Controller
public class FriendsController {
	
	
	@Autowired
	private FriendsService friendsService;
	
	
	@RequestMapping("/")
	public void saveSession(HttpSession session) {
		//session.invalidate();
//		session.setAttribute("id", 20210028);
//		session.setAttribute("role", "STUDENT");
		System.out.println(session.getAttribute("id"));
		
	}
	
	@ResponseBody
	@PostMapping("getFriendsList")
	public List<MemberVO> getFriendsList(MemberVO vo) {
		
		List<MemberVO> result = friendsService.getFriendsList(vo);
		
		return result;
		
	}
}
