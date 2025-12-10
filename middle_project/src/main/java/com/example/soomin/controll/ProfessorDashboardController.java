package com.example.soomin.controll;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.soomin.domain.MemberVO;
import com.example.soomin.domain.ProfAttendCheckListWrapper;
import com.example.soomin.domain.ProfessorDashboardVO;
import com.example.soomin.service.LoginService;
import com.example.soomin.service.ProfessorDashboardService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class ProfessorDashboardController {

	@Autowired
	private ProfessorDashboardService professorDashboardService;
	
	
	//(메뉴)
	@Autowired
	private LoginService loginService;
	
	//뷰페이지
	@GetMapping("/professor_dashboard")
	public String professorDashboard(HttpSession session, Model m) {

	log.info("[ProfessorDashboardController+professorDashboard]"+session);
	// (메뉴)
	// ✅ 1. 세션에서 MEMBER_NUMBER (Integer 타입)를 가져옵니다.
	Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

	if (memberNumber == null) {
		return "redirect:/login";
	}

	// 2. 세션에서 가져온 회원 번호로 DB에서 MemberVO 객체를 조회합니다.
	MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

	if (member == null) {
		return "redirect:/login";
	}

	m.addAttribute("MEMBER_NUMBER", member.getMember_number());
    m.addAttribute("MEMBER_ROLE", member.getMember_role());
	m.addAttribute("member_name", member.getMember_name());
	m.addAttribute("major_id", member.getMajor_id());
	m.addAttribute("ProfDashboardList",professorDashboardService.ProfDashboardList(memberNumber));

	//담당강의 탭
	m.addAttribute("AssignedCoursesList",professorDashboardService.AssignedCoursesList(memberNumber));
	log.info("[ProfessorDashboardController] 조회된 대시보드 목록 수: {}", professorDashboardService.ProfDashboardList(memberNumber).size());
	log.info("[ProfessorDashboardController] 조회된 담당 강의 목록 수: {}", professorDashboardService.AssignedCoursesList(memberNumber).size());
	
	//출석관리 탭 조회
	m.addAttribute("attendStudentList",professorDashboardService.attendStudentList(memberNumber));

	return "professor_dashboard";
	}

	
	//담당강의 탭 출석체크하기 학생리스트
	@ResponseBody
	@GetMapping("/studentsList") 
	public List<ProfessorDashboardVO> studentsList(@RequestParam("openId") Integer openId, Model m) {
		log.info("[Controller] studentsList 요청 - openId: {}", openId);
		List<ProfessorDashboardVO> students = professorDashboardService.studentsList(openId);
		m.addAttribute("students",students);
		return students;
	}
	
	//출석체크하기 날짜
	@ResponseBody
	@GetMapping("/classDates") //Ajax로 호출해야 하는 URL
	public List<String> classDates(@RequestParam("openDate") String openDate) {
		log.info("[ProfessorDashboardController+classDates]"+openDate);
		//날짜 계산
		return professorDashboardService.getOpenDate(openDate);
	}
	
	//출석체크한 학생 리스트 저장
	@ResponseBody
	@PostMapping("saveAttendance")
	public String saveAttendance (ProfAttendCheckListWrapper wrapper) {
		log.info("[ProfessorDashboardController+saveAttendance]"+wrapper);
		professorDashboardService.saveAttendance(wrapper.getAttendanceDataList());
		return "ok";
	}
	
	//성적관리 탭 성적등록
	@PostMapping("/saveScore")
	public String saveScore(ProfAttendCheckListWrapper wrapper) {
		log.info("[ProfessorDashboardController+saveScore]"+wrapper);
		professorDashboardService.saveScore(wrapper.getScoreList());
		return "redirect:professor_dashboard";
	}	
}
