package com.example.soomin.controll;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.soomin.domain.AttendanceVO;
import com.example.soomin.domain.MemberVO;
import com.example.soomin.domain.ProfAttendCheckListWrapper;
import com.example.soomin.domain.ProfessorDashboardVO;
import com.example.soomin.service.AttendanceService;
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
	
	@Autowired //SSE 위해 AttendanceService주입
	private AttendanceService attendanceService;
	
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
	String majorName = loginService.getMajorNameByMemberNumber(memberNumber);//추가

	if (member == null) {
		return "redirect:/login";
	}
	//로그인 정보
	m.addAttribute("MEMBER_NUMBER", member.getMember_number());
    m.addAttribute("MEMBER_ROLE", member.getMember_role());
	m.addAttribute("member_name", member.getMember_name());
	m.addAttribute("major_name", majorName);//추가
	
	//교수대쉬보드 조회(담당강의,수강학생,지도학생)
	m.addAttribute("ProfDashboardList",professorDashboardService.ProfDashboardList(memberNumber));

	//담당강의 탭
	m.addAttribute("AssignedCoursesList",professorDashboardService.AssignedCoursesList(memberNumber));
	log.info("[ProfessorDashboardController] 조회된 대시보드 목록 수: {}", professorDashboardService.ProfDashboardList(memberNumber).size());
	log.info("[ProfessorDashboardController] 조회된 담당 강의 목록 수: {}", professorDashboardService.AssignedCoursesList(memberNumber).size());
	
	//출석관리 탭 조회
	List<ProfessorDashboardVO> attendStudentList = professorDashboardService.attendStudentList(memberNumber);
	
	// ===== 디버깅 코드 추가 (임시) =====
	System.out.println("========================================");
	System.out.println("출석 학생 목록 크기: " + attendStudentList.size());
	for (int i = 0; i < attendStudentList.size(); i++) {
		ProfessorDashboardVO vo = attendStudentList.get(i);
		System.out.println("[" + i + "] attendId: " + vo.getAttendId());
		System.out.println("[" + i + "] memberName: " + vo.getMemberName());
		System.out.println("[" + i + "] courseName: " + vo.getCourseName());
		System.out.println("---");
	}
	System.out.println("========================================");
	m.addAttribute("attendStudentList",attendStudentList);

	// ===== 디버깅 코드 끝 =====
	// 지도학생 목록
	List<ProfessorDashboardVO> adviseeList = professorDashboardService.mentorStuList(memberNumber);

	// null 체크 필수
	if (adviseeList == null) {
	    adviseeList = new ArrayList<>();
	}

	// 학과별로 그룹화
	Map<String, List<ProfessorDashboardVO>> adviseeByMajor = adviseeList.stream()
	        .filter(Objects::nonNull)
	        .collect(Collectors.groupingBy(ProfessorDashboardVO::getMajorName));

	m.addAttribute("adviseeByMajor", adviseeByMajor);

	// 이번 학기 과목/성적 목록
	List<ProfessorDashboardVO> enrollGradeList = professorDashboardService.enrollGradeList(memberNumber);
	if (enrollGradeList == null) {
	    enrollGradeList = new ArrayList<>();
	}
	m.addAttribute("enrollGradeList", enrollGradeList);
//	//지도학생 목록 리스트
//	List<ProfessorDashboardVO> adviseeList = professorDashboardService.mentorStuList(memberNumber);
//
//	Map<String, List<ProfessorDashboardVO>> adviseeByMajor = adviseeList.stream()
//		    .collect(Collectors.groupingBy(ProfessorDashboardVO::getMajorName));	
//	m.addAttribute("adviseeList", adviseeList);
//	//지도학생 목록 총점리스트
//	List<ProfessorDashboardVO> enrollGradeList = professorDashboardService.enrollGradeList(memberNumber);
//	m.addAttribute("enrollGradeList", enrollGradeList);
	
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
	
	//출석관리 출석 증빙서류 처리(출석처리 및 반려)
	@ResponseBody
	@PostMapping("/updateAttendanceAccept")
	public String  attendAccept(@RequestParam("attendId") Integer attendId, @RequestParam("attendAccept") String attendAccept) {
		log.info("[ProfessorDashboardController+attendAccept]"+attendId+attendAccept);

		try {
			String result = professorDashboardService.attendAccept(attendId,attendAccept);
			
			// ⭐ 학사팀 알림 추가
            if ("WH".equals(attendAccept)) {
                try {
                    AttendanceVO vo = attendanceService.getAttendanceDetailsForNotification(attendId);
                    if (vo != null) {
                        attendanceService.notifyAttendanceApprovalToAdmin(vo);
                        log.info("📢 학사팀에게 출석 처리 알림 전송 완료");
                    }
                } catch (Exception e) {
                    log.error("학사팀 알림 전송 실패", e);
                }
            }
			//성공시 응답
			return "SUCCESS";
		} catch(Exception e) {
			log.error("출석 처리 중 오류 발생: attendId={}", attendId, e);
	        // 실패 시 오류 코드 또는 메시지 응답
	        return "ERROR";
		}
		
	}
}
