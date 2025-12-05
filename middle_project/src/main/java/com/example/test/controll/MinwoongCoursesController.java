package com.example.test.controll;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.test.domain.TestMemberVO;
import com.example.test.domain.SessionMemberVO;
import com.example.test.service.LoginService;
import com.example.test.service.MinwoongCoursesService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j

public class MinwoongCoursesController {
	@Autowired
	private MinwoongCoursesService service;
	
	@Autowired
	private LoginService loginService;

	@RequestMapping("/courses")
	public String courses(HttpSession session, Model m) {
		
		//헤더 이름가져오기
		SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");		
		m.addAttribute("SESSION_MEMBER", sessionMember);
		TestMemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
		m.addAttribute("member_name", member.getMember_name());
		
				
		List<HashMap> cList = service.getCoursesList();
		int pageNum = cList.size() / 12 + 1;

		m.addAttribute("coursesList", cList);
		m.addAttribute("pageNum", pageNum);
		m.addAttribute("category", "none");
		return "/courses";
	}

	@GetMapping("/selectCoursesByKeyword")
	@ResponseBody
	public List<HashMap> searchCoursesByKeyword(
			@RequestParam(required = false) String searchType,
			@RequestParam(required = false) String searchKey,
			@RequestParam(required = false) Integer pageNum
			) {
		//첫 강의조회 페이지에서 null 값이 아닌 공백으로 넘어와서 null 값으로 전환
		if (searchType.equals("")) {
			searchType = null;
		}
		if (searchKey.equals("")) {
			searchKey = null;
		}
		
		List<HashMap> cList = null;
		
		//키워드 검색 + 페이지 선택 시 
		if (pageNum != null & searchType != null & searchKey != null) {
			
			//선택한 페이지에서 필요한 게시물 번호 EX) 2번 페이지 선택 시 13~24번 
			int startRowNum = (pageNum - 1) * 12 + 1;;
			int endRowNum = (pageNum) * 12;
	
			HashMap hm = new HashMap();
			hm.put(searchType, searchKey);
			cList = service.getCoursesList(startRowNum, endRowNum, hm);
			//log.info("[[[{키워드 + 페이징 : " +cList.toString());
			//log.info("[[[{키워드 + 페이징 : " +cList.size());
		} 
		
		//강의조회 전체보기 + 페이지 선택 시 
		else if (pageNum != null) {
			int startRowNum = (pageNum - 1) * 12 + 1;;
			int endRowNum = (pageNum) * 12;
			cList = service.getCoursesList(startRowNum, endRowNum);
		}
		
		//키워드 검색 시
		else if (searchType != null & searchKey != null) {
			HashMap hm = new HashMap();
			hm.put(searchType, searchKey);
			cList = service.getCoursesList(hm);
		}
		
		return cList;
	}
}
