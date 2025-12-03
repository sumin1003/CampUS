package com.example.hyeyoon.controll;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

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
//		session.invalidate();
		session.setAttribute("id", "20210028");
		session.setAttribute("role", "STUDENT");
		System.out.println(session.getAttribute("id"));
		
	}
	

	@GetMapping("getFriendsList")
	@ResponseBody
	public List<HashMap> getFriendsList(HttpSession session) {
		
		String member_id = (String) session.getAttribute("id");
		int member_number = Integer.parseInt(member_id);
		
		List<HashMap> result = friendsService.getFriendsList(member_number);
		//log.info("result: " + result.size());
		//m.addAttribute("friendsList", result);
		
		//return "chat";
		return result;
	}
	
	@GetMapping("searchFriends")
	@ResponseBody
	public HashMap searchFriends(String searchMemberId, HttpSession session) {
		
		int searchMemberNum = Integer.parseInt(searchMemberId);
		
		HashMap result = friendsService.searchFriends(searchMemberNum);
		//log.info(result.toString());
		
//		if(result == null) {
//			result = new HashMap();
//		}
		
		return result;
		
	}
}
