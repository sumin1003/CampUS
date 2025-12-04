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
	
	//학과 전공 선택 List 종류 가져오기 
	@RequestMapping("/timetable")
	public void timetable(Model m, HttpSession session) {
		List<HashMap> mList = timetableService.selectMajor();
		m.addAttribute("major", mList);
	}
	
	@GetMapping("/selectCourseList")
	@ResponseBody
	public List<HashMap> selectCourseList (String searchType, String searchMajor, String searchKey) {
		HashMap hm = new HashMap();
		List<HashMap> cList = null;
		
		//키워드 검색 시 해당 되는 List 가져오기
		if (searchType != null && searchMajor != null && searchKey != null) {
			log.info(searchType+"  " + "  "+searchMajor+"  " + searchKey);
		}
		
		//강의 추가 모달에서 뒤쪽 option의 특정 전공 선택했을 때 해당되는 강의 List 가져오기
		if (searchType != null && searchMajor != null && searchKey == null) {
			//학과 전체 선택 새
			if (searchMajor.equals("default")) {
				hm.put("searchType", "전공");
				cList = timetableService.selectCourseList(hm);
				//log.info(""+cList.toString());
			} else {
				hm.put("majorID", searchMajor);
				cList = timetableService.selectCourseList(hm);
				//log.info(""+cList.toString());
			}
		}
		
		//강의 추가 모달에서 앞쪽 option (전체/전공/교양) select 바뀌었을 때
		if (searchType != null && searchMajor == null && searchKey == null) {
			//전체
			if (searchType.equals("default")) {
				cList = timetableService.selectCourseList();
			} 
			//교양
			else if (searchType.equals("general")) {
				hm.put("searchType", "교양");
				cList = timetableService.selectCourseList(hm);
				//log.info("교양");
			} 
			//전공
			else if (searchType.equals("major")) {
				hm.put("searchType", "전공");
				cList = timetableService.selectCourseList(hm);
				//log.info("전공");
			}
		}
		
		return cList;
	}
}
