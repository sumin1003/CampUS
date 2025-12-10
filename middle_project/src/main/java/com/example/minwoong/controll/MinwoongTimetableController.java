package com.example.minwoong.controll;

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

import com.example.minwoong.service.MinwoongGraduationService;
import com.example.minwoong.service.MinwoongTimetableService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class MinwoongTimetableController {
	@Autowired
	private MinwoongTimetableService timetableService;

	// 학과 전공 선택 List 종류 가져오기
	@RequestMapping("/timetable")
	public void timetable(Model m, HttpSession session) {
		List<HashMap> mList = timetableService.selectMajor();
		m.addAttribute("major", mList);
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
		
		//전체 선택 시 null 값으로 변환
		if ("default".equals(searchMajor)) {
		    searchMajor = null;
		}
		
		//공백이나 띄어쓰기 검색 시 null 값으로 변환
		if (searchKey != null && searchKey.trim().isEmpty()) {
			searchKey = null;
		}
		
		//log.info(searchType+":"+searchMajor+":" + searchKey);
		hm.put("searchType", searchType);
		hm.put("searchMajor", searchMajor);
		hm.put("searchKey", searchKey);
		
		List<HashMap> cList = timetableService.selectCourseList(hm);
		
		return cList;

	}
}
