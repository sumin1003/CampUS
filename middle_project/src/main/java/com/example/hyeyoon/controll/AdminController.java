package com.example.hyeyoon.controll;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.hyeyoon.domain.MajorVO;
import com.example.hyeyoon.domain.MemberVO;
import com.example.hyeyoon.service.AdminServiceImpl;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Controller
public class AdminController {
	
	
	@Autowired
	private AdminServiceImpl adminService;
	
	
	// 로그인 리퀘스트
//	@PostMapping("admin_dashboard")
//	@ResponseBody
//	public int adminLogin(AdminVO vo, Model m) {
//		
//		int result = adminService.adminLogin(vo);
//		
//		return result;
//		
//	}
	
	@RequestMapping("admin_dashboard")
	public void setDashboard(Model m) {
		
		// 관리자 통계 대시보드 - 학과별 학생 총 수
		int totalStudent = adminService.getTotalStudent();
		m.addAttribute("totalStudent", totalStudent);
		
		
		// 관리자 통계 대시보드 - 대기 중인 승인 수
		int totalAllow = adminService.getAllowAttendanceList().size();
		m.addAttribute("totalAllow", totalAllow);
		
		
		// 관리자 통계 대시보드 - 개설 강의 수
		// 해당학기 값 가져오기 xxxx-x
		LocalDate today = LocalDate.now(); // 현재 날짜
		int year = today.getYear();
		int sem  = (today.getMonthValue() < 9)? 1: 2; // 9월보다 작으면 1, 아니면 2
		
		String semester = year + "-" + sem;
		int totalCourse = adminService.getTotalCourse(semester);
		m.addAttribute("totalCourse", totalCourse);
		
		
	}
	
	
	@GetMapping("getAllowAttendanceList")
	@ResponseBody
	public List<HashMap> getAllowAttendanceList() {
		
		// 관리자 승인관리 대시보드 - 출석 인정 승인 대기 목록 조회
		List<HashMap> result = adminService.getAllowAttendanceList();
		
		//System.out.println(result.toString());
		
		return result;
	}
	
	@GetMapping("updateAttendanceY")
	@ResponseBody
	public int updateAttendanceY(int member_number, String attend_date) {
		
		// 관리자 승인관리 대시보드 - 학생 출결 승인 처리
		int result = adminService.updateAttendanceY(member_number, attend_date);
		
		return result;
		
	}
	
	@GetMapping("updateAttendanceR")
	@ResponseBody
	public int updateAttendanceR(int member_number, String attend_date) {
		
		// 관리자 승인관리 대시보드 - 학생 출결 승인 처리
		int result = adminService.updateAttendanceR(member_number, attend_date);
		
		return result;
		
	}
	
	
	@GetMapping("searchStudentInfo")
	@ResponseBody
	public MemberVO searchStudentInfo(String searchStdNum) {
		
		// int 학번으로 변경
		int stdNum = Integer.parseInt(searchStdNum);
		
		// 관리자 학생정보 수정 대시보드 - 학번으로 조회
		MemberVO result = adminService.searchStudentInfo(stdNum);
		
		//System.out.println(result.toString());
		
		return result;
	}
	
	
	@GetMapping("updateStudentInfo")
	@ResponseBody
	public int updateStudentInfo(MemberVO vo) {
		
		// 관리자 학생정보 수정 대시보드 - 정보 수정
		int result = adminService.updateStudentInfo(vo);
		
		return result;
		
	}
	
	@GetMapping("getMajorList")
	@ResponseBody
	public List<MajorVO> getMajorList() {
		// 관리자 통계 대시보드 - 전체 학과 조회
		List<MajorVO> result = adminService.getMajorList();
		
		System.out.println(result.toString());
		
		return result;
	}
	
	
	
	@GetMapping("getDepartmentStatisticsBar")
	@ResponseBody
	public List<HashMap> getDepartmentStatisticsBar() {
		
		// 관리자 통계 대시보드 - 학과별 학생 총 수
		List<HashMap> result = adminService.getMajorTotalStudent();

		return result;
		
	}
	
	@GetMapping("getSemesterStaticsBar")
	@ResponseBody
	public List<HashMap> getSemesterStaticsBar() {
		
		// 관리자 통계 대시보드 - 학과별 학생 총 수
		List<HashMap> result = adminService.getSemestarTotalCourse();
		
		if(result == null) {
			return result = new ArrayList<HashMap>();
		}
		
		return result;
		
	}
	
	
	@GetMapping("getMajorGradeScoreAvg")
	@ResponseBody
	public List<HashMap> getMajorGradeScoreAvg() {
		
		// 관리자 통계 대시보드 - 전공별 학생 평균 성적
		List<HashMap> result = adminService.getMajorGradeScoreAvg();
		
		return result;
		
	}
	
	
}
