package com.example.soomin.controll;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.joohyun.service.LoginService;
import com.example.minwoong.service.MinwoongDashboardService;
import com.example.minwoong.service.MinwoongGraduationService;
import com.example.soomin.domain.MemberVO;
import com.example.soomin.service.AttendanceService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class StudentDashboardController {

	@Autowired
	private AttendanceService attendanceService;

	// (메뉴)
	@Autowired
	private LoginService loginService;
	
	@Autowired
	private MinwoongDashboardService dashBoardService;
	
	@Autowired
	private MinwoongGraduationService graduationService;

	@GetMapping("/student_dashboard")
	public String studentdashboard (HttpSession session, Model m) {
		log.info("[AttendanceController-studentdashboard] 요청" + session);

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
	
		if (memberNumber == null) {
			return "redirect:/login";
		}
	
		com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
		
		if (member == null) {
			return "redirect:/login";
		}
		//로그인정보
		m.addAttribute("MEMBER_NUMBER", member.getMember_number());
	    m.addAttribute("MEMBER_ROLE", member.getMember_role());
		m.addAttribute("member_name", member.getMember_name());
		
		//학생 출석관리 전체 조회
		m.addAttribute("AttendanceSummaryList", attendanceService.AttendanceList(member.getMember_number()));
		//개설강의 별 총 수업 일수 
		m.addAttribute("TotalDays", attendanceService.AttendanceTotalDays(member.getMember_number()));
		
		LocalDate today = LocalDate.now();
		int year = today.getYear();
		int sem = (today.getMonthValue() < 9)? 1:2;
		String semester = year + "-" + sem;
		
		HashMap todaySemester = new HashMap();
		todaySemester.put("member_number", memberNumber);
		todaySemester.put("semester", semester);
		
		//오늘의 일정 수강 List 가져오기
		List<HashMap> todayClass = dashBoardService.selectEnrollment(todaySemester);
		m.addAttribute("todayClass", todayClass);
		
		//조회수 TOP 5 게시물 가져오기
		List<HashMap> pList = dashBoardService.selectMostViewedPost();
		m.addAttribute("mostViewedPost", pList);
		
		//학생의 총 이수 학점 가져오기
		int studentCredit = graduationService.getStudentCredit(memberNumber);
		m.addAttribute("studentCredit", studentCredit);
		
		//학생의 전공,교양 학점이수 진행도 가져오기
		HashMap creditMajorGeneral = dashBoardService.getStudentMajorCredit(memberNumber);
		m.addAttribute("creditMajorGeneral", creditMajorGeneral);

		return "student_dashboard";
		}
}
