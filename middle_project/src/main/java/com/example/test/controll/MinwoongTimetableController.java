package com.example.test.controll;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.test.domain.TestMemberVO;
import com.example.test.domain.SessionMemberVO;
import com.example.test.service.LoginService;
import com.example.test.service.MinwoongTimetableService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class MinwoongTimetableController {
	@Autowired
	private MinwoongTimetableService timetableService;
	
	@Autowired
	private LoginService loginService;
	
	@RequestMapping("/timetable")
	public void graduation(Model m, HttpSession session) {
		
		//헤더 이름가져오기
		SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");			
		m.addAttribute("SESSION_MEMBER", sessionMember);
		TestMemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
		m.addAttribute("member_name", member.getMember_name());
		
	}
	
	@GetMapping("/selectCourseList")
	@ResponseBody
	public void selectCourseList (String searchType) {
		HashMap hm = new HashMap();
		List<HashMap> cList = null;
		if (searchType.equals("default")) {
			cList = timetableService.selectCourseList();
			
		} else if (searchType.equals("major")) {
			hm.put("searchType", "major");
			cList = timetableService.selectCourseList(hm);
		}
		
		
	}
}
