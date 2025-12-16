package com.example.soomin.controll;

<<<<<<< HEAD
=======
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;

>>>>>>> chattingTest2
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

<<<<<<< HEAD
import com.example.soomin.domain.MemberVO;
import com.example.soomin.service.AttendanceService;
import com.example.soomin.service.LoginService;
=======
import com.example.joohyun.service.LoginService;
import com.example.minwoong.service.MinwoongDashboardService;
import com.example.soomin.domain.MemberVO;
import com.example.soomin.service.AttendanceService;
>>>>>>> chattingTest2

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
<<<<<<< HEAD
=======
	
	@Autowired
	private MinwoongDashboardService service;
>>>>>>> chattingTest2

	@GetMapping("/student_dashboard")
	public String studentdashboard (HttpSession session, Model m) {
		log.info("[AttendanceController-studentdashboard] 요청" + session);

		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
	
		if (memberNumber == null) {
			return "redirect:/login";
		}
	
<<<<<<< HEAD
		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
=======
		com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
>>>>>>> chattingTest2
		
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
		
<<<<<<< HEAD
=======
		LocalDate today = LocalDate.now();
		int year = today.getYear();
		int sem = (today.getMonthValue() < 9)? 1:2;
		String semester = year + "-" + sem;
		
		HashMap hm = new HashMap();
		hm.put("member_number", memberNumber);
		hm.put("semester", semester);
		List<HashMap> todayClass = service.selectEnrollment(hm);
		m.addAttribute("todayClass", todayClass);
		
		List<HashMap> pList = service.selectMostViewedPost();
		m.addAttribute("mostViewedPost", pList);
>>>>>>> chattingTest2
		return "student_dashboard";
		}
}
