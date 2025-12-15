package com.example.minwoong.controll;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;
import com.example.minwoong.service.MinwoongCoursesService;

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
	public String courses(Model m, HttpSession session) {
		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			return "redirect:/login";
		}

		// 2. 세션에서 가져온 회원 번호로 DB에서 MemberVO 객체를 조회합니다.
		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

		if (member == null) {
			return "redirect:/login";
		}

		// 3. 공통 정보 모델에 추가
		m.addAttribute("MEMBER_NUMBER", member.getMember_number());
		m.addAttribute("member_name", member.getMember_name());
		m.addAttribute("member_phone", member.getMember_phone());
		m.addAttribute("member_email", member.getMember_email());
		m.addAttribute("member_password", member.getMember_password());
		m.addAttribute("major_id", member.getMajor_id());
		m.addAttribute("member_ay", member.getMember_ay());
		
		TreeMap<String,String> tm = service.selectSemesters();
		m.addAttribute("semesterMap", tm);
		return "/courses";
	}

	@GetMapping("/selectCourses")
	@ResponseBody
	public List<HashMap> selectCourses(String searchType, String searchKey, Integer pageNum, String semester) {
		if (pageNum == null) {
			pageNum = 1;
		}
		if ("default".equals(searchType)) {
			searchType = null;
		}
		if ("default".equals(searchKey)) {
			searchKey = null;
		}
		if ("default".equals(semester)) {
			semester = null;
		}
		//log.info(searchKey);
		//log.info(searchType);
		//log.info(""+pageNum);
		HashMap hm = new HashMap();
		hm.put(searchType, searchKey);
		hm.put("pageNum", pageNum);
		hm.put("semester", semester);
		
		List<HashMap> cList = service.selectCourses(hm);
		

		return cList;
	}
	
	@GetMapping("/paging")
	@ResponseBody
	public Integer paging (String searchType, String searchKey, String semester) {
		HashMap hm = new HashMap();
		if ("default".equals(semester)) {
			semester = null;
		}
		hm.put(searchType, searchKey);
		hm.put("semester", semester);
		Integer pageNum = service.paging(hm);
		return pageNum;
		
	}
}
