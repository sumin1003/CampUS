package com.example.minwoong.controll;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;
import com.example.minwoong.service.MinwoongGraduationService;
import com.example.minwoong.service.MinwoongTimetableService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class MinwoongTimetableController {
	@Autowired
	private MinwoongTimetableService timetableService;

	@Autowired
	private LoginService loginService;

	// 학과 전공 선택 List 종류 가져오기
	@RequestMapping("/timetable")
	public String timetable(Model m, HttpSession session) {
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

		List<HashMap> mList = timetableService.selectMajor();
		m.addAttribute("major", mList);

		return "timetable";
	}

	@GetMapping("/selectCourseList")
	@ResponseBody
	public List<HashMap> selectCourseList(String searchType, String searchMajor, String searchKey) {
		HashMap hm = new HashMap();

		// 앞쪽 select의 option (전체/교양/전공) DB에서 추출 가능한 값으로 변환
		if ("default".equals(searchType)) {
			searchType = null;
		} else if ("general".equals(searchType)) {
			searchType = "교양";
		} else if ("major".equals(searchType)) {
			searchType = "전공";
		}

		// 전체 선택 시 null 값으로 변환
		if ("default".equals(searchMajor)) {
			searchMajor = null;
		}

		// 공백이나 띄어쓰기 검색 시 null 값으로 변환
		if (searchKey != null && searchKey.trim().isEmpty()) {
			searchKey = null;
		}
		
		//윈도우 시간 기준 (9~2월) = 1학기 / (3~8월) = 2학기
		LocalDate today = LocalDate.now();
		today = today.plusMonths(0);
		int year = today.getYear();
		int sem = (today.getMonthValue() < 9) ? 1: 2;
		
		String semester = year + "-" + sem;

		hm.put("searchType", searchType);
		hm.put("searchMajor", searchMajor);
		hm.put("searchKey", searchKey);
		hm.put("semester", semester);
		
		List<HashMap> cList = timetableService.selectCourseList(hm);

		return cList;

	}
}
