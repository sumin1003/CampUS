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

import com.example.hyeyoon.domain.CourseOpenCourseVO;
import com.example.hyeyoon.domain.CourseVO;
import com.example.hyeyoon.domain.MajorVO;
import com.example.hyeyoon.domain.MemberVO;
import com.example.hyeyoon.domain.Open_courseVO;
import com.example.hyeyoon.service.AdminServiceImpl;
import com.example.joohyun.service.LoginService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Controller
public class AdminController {
	
	@Autowired
	private AdminServiceImpl adminService;

    @Autowired
    private LoginService loginService;
    
    
    ///////////////////////////////////////////////////////////
    
    // 페이지 (관리자 대시보드 - 개설강의 페이징)
    private int totalRecCount;		// 전체 레코드 수
    private int pageTotalCount;		// 전체 페이지 수
    private int countPerPage = 10;  // 한 페이지당 레코드 수
    private int blockSize = 10;		// 화면 한 번에 보여줄 페이지 쪽수
    
    
    ///////////////////////////////////////////////////////////
    
	
	@RequestMapping("admin_dashboard")
	public void setDashboard(HttpSession session, Model m) {
		
		////////////////////////////////////////////////////////////
		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
        if (memberNumber == null) {
            // 세션 없으면 로그인 페이지로
            return;
        }

        // 세션 memberNumber로 DB 조회
        com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
        if (member == null) {
            return;
        }

        m.addAttribute("MEMBER_NUMBER", member.getMember_number());
        m.addAttribute("MEMBER_ROLE", member.getMember_role());
        m.addAttribute("member_name", member.getMember_name());
		////////////////////////////////////////////////////////////
		
		// 현재 학기 구하기 (개설강의 관리 탭에 사용)
		LocalDate nowDate = LocalDate.now();
		
		String currSemester = (nowDate.getMonthValue() < 9)
							  ? nowDate.getYear()+"-1"
							  : nowDate.getYear()+"-2";
		m.addAttribute("currSemester", currSemester);
		
		String nextSemester = (nowDate.getMonthValue() < 9) 
							  ? (nowDate.getYear()+1)+"-2"
							  : (nowDate.getYear()+1)+"-1";
		m.addAttribute("nextSemester", nextSemester);
		
		
		// 관리자 개설강의 관리 - 학기 선택지 조회 (개설~현재 학기까지)
		List<HashMap> semesterOption = adminService.getSemesterOption();
		m.addAttribute("semesterOption", semesterOption);
		
		
		// 관리자 개설강의 관리 - 전체, 교양, 전공 총 수 조회 기본
		HashMap totalCourseBySemester = adminService.getTotalCourseBySemester(currSemester);
		
		m.addAttribute("totalCourse", totalCourseBySemester.get("TOTAL_COURSE"));
		m.addAttribute("totalMajor", totalCourseBySemester.get("MAJOR"));
		m.addAttribute("totalGeneral", totalCourseBySemester.get("GENERAL"));
		
		
		// 관리자 개설강의 관리 - 학기별 개설강의 전체 조회
		HashMap<String, Object> defualtCourseList = new HashMap<>();
		defualtCourseList.put("semester", currSemester);
		defualtCourseList.put("start", 1);
		defualtCourseList.put("end", countPerPage);
		
		List<HashMap> courseListBySemester = adminService.getCourseListBySemesterPaging(defualtCourseList);
		log.info("courseListBySemester: "+courseListBySemester.toString());
		//m.addAttribute("courseListBySemester", courseListBySemester);
		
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
	
	
	// 개설강의 관리 - 개설강의 개수(전체, 전공, 교양) 조회
	@GetMapping("getTotalCourseBySemester")
	@ResponseBody
	public HashMap getTotalCourseBySemester(String semester, int page) {
		
		HashMap result = adminService.getTotalCourseBySemester(semester);
		
		return result;
	}
	
	
	// 개설강의 관리 - 검색 + 전체 강의 조회
	@GetMapping("getCourseListBySemesterPaging")
	@ResponseBody
	public HashMap<String, Object> getCourseListBySemesterPaging(String semester, int page,
																 String major_id, String major_core, String searchDetail) {
		
		int start = (page - 1) * countPerPage + 1;
		int end = page * countPerPage;
		
		HashMap<String, Object> searchParams = new HashMap<>();
		searchParams.put("semester", semester);
		searchParams.put("start", start);
		searchParams.put("end", end);
		searchParams.put("major_id", major_id);
		searchParams.put("major_core", major_core);
		//searchParams.put("member_ay", member_ay);
		searchParams.put("searchDetail", searchDetail);
		
		
		// 목록 조회
		List<HashMap> cList = adminService.getCourseListBySemesterPaging(searchParams);
		
		
		// 전체 개수 가져오기 (검색 조건 포함)
		totalRecCount = adminService.getCourseListCount(searchParams);
		
		// 전체 페이지 수 계산
		pageTotalCount = (int) Math.ceil((double) totalRecCount / countPerPage);
		
		// 플록 페이징 계산
		int currentBlock = (int)Math.ceil((double)page / blockSize);
		int startBlock = (currentBlock - 1) * blockSize + 1;
		int endBlock = Math.min(currentBlock * blockSize, pageTotalCount);
		
		
		// 리턴할 데이터 구성
		HashMap<String, Object> result = new HashMap<>();
		result.put("list", cList);
		result.put("pageTotalCount", pageTotalCount);
		result.put("totalRecCount", totalRecCount);
		result.put("currentPage", page);
		
		
		// 블록 페이징용 데이터 전달
		result.put("startPage", startBlock);
		result.put("endPage", endBlock);
		result.put("hasPrev", startBlock > 1);  // 이전 블록이 있는지
		result.put("hasNext", endBlock < pageTotalCount);  // 다음 블록이 있는지
		
		System.out.println(cList.toString());
		
		return result;
		
	}
	
	
	// 관리자 개설강의 대시보드 - 학과 코드로 교수 선택지 조회
	@GetMapping("searchProfByMajorId")
	@ResponseBody
	public List<MemberVO> searchProfByMajorId(String major_id) {
		
		List<MemberVO> result = adminService.searchProfByMajorId(major_id);
		
		if(result == null) {
			result = new ArrayList<>();
		}
		
		return result;
		
	}
	
	// 강의코드 course 에 존재하는지 확인
	@GetMapping("checkCourseId")
	@ResponseBody
	public int checkCourseId(CourseVO vo) {
		
		//System.out.println(vo.toString());
		
		CourseVO result = adminService.checkCourseId(vo);
		//System.out.println(result.toString());
		
		if(result == null) {
			return 3;
		}
		else if(result.getCourse_name().equals(vo.getCourse_name()) && 
				result.getCourse_credit() == vo.getCourse_credit() &&
				result.getMajor_id().equals(vo.getMajor_id()) &&
				result.getMajor_core().equals(vo.getMajor_core())) {
			return 1;
		}
		else {
			return 2;
		}
		
	}
	
	// 강의코드 course 에 존재하는지 확인 후 CourseVO get
	@GetMapping("checkCourseIdAndGetCourseVO")
	@ResponseBody
	public CourseVO checkCourseIdAndGetCourseVO(CourseVO vo) {
		CourseVO result = adminService.checkCourseId(vo);
		
		return result;
	}
	
	// 강의코드 존재할 경우 open_course 테이블에만 insert
	@GetMapping("insertOpenCourse")
	@ResponseBody
	public int insertOpenCourse(Open_courseVO vo) {
		int result = adminService.insertOpenCourse(vo);
		
		return result;
	}
	
	// 강의코드 존재하지 않을 경우 course, open_course 테이블 모두에 insert
	@GetMapping("insertCourseAndOpenCourse")
	@ResponseBody
	public int insertCourseAndOpenCourse(CourseOpenCourseVO cocVO) {
		
		System.out.println("cocVO: "+cocVO.toString());
		
		CourseVO cVO = cocVO.getCourseVO();
		Open_courseVO opVO = cocVO.getOpen_courseVO();
		
		System.out.println("cVO: "+cVO.toString());
		System.out.println("opVO: "+opVO.toString());
		
		int cResult = adminService.insertCourse(cVO);
		System.out.println("cResult 완료: "+cResult);
		int opResult = adminService.insertOpenCourse(opVO);
		System.out.println("opResult 완료: "+opResult);
		
		return cResult+opResult;
	}
	
	

	// 관리자 통계 대시보드 - 전체 학과 조회
	@GetMapping("getMajorList")
	@ResponseBody
	public List<MajorVO> getMajorList() {
		List<MajorVO> result = adminService.getMajorList();
		
		System.out.println(result.toString());
		
		return result;
	}
	
	

	// 관리자 통계 대시보드 - 학과별 학생 총 수
	@GetMapping("getDepartmentStatisticsBar")
	@ResponseBody
	public List<HashMap> getDepartmentStatisticsBar() {
		
		List<HashMap> result = adminService.getMajorTotalStudent();

		return result;
		
	}

	// 관리자 통계 대시보드 - 학과별 학생 총 수
	@GetMapping("getSemesterStaticsBar")
	@ResponseBody
	public List<HashMap> getSemesterStaticsBar() {
		
		List<HashMap> result = adminService.getSemestarTotalCourse();
		
		if(result == null) {
			return result = new ArrayList<HashMap>();
		}
		
		return result;
		
	}
	

	// 관리자 통계 대시보드 - 전공별 학생 평균 성적
	@GetMapping("getMajorGradeScoreAvg")
	@ResponseBody
	public List<HashMap> getMajorGradeScoreAvg() {
		
		List<HashMap> result = adminService.getMajorGradeScoreAvg();
		
		return result;
		
	}
	
	
}
