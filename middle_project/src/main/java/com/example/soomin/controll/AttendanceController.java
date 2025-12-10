package com.example.soomin.controll;

import java.io.File;
import java.sql.Date;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.domain.AttendanceVO;
import com.example.soomin.domain.MemberVO;
import com.example.soomin.service.AttendanceService;
import com.example.soomin.service.LoginService;
import com.example.util.MD5Generator;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class AttendanceController {

	@Autowired
	private AttendanceService attendanceService;

	// (메뉴)
	@Autowired
	private LoginService loginService;

	// attendance화면 표시
	@GetMapping("/attendance")
	public String AttendanceList(HttpSession session, Model m) {
		log.info("[AttendanceController-AttendanceList] 요청" + session);
		// (메뉴)
		// ✅ 1. 세션에서 MEMBER_NUMBER (Integer 타입)를 가져옵니다.
		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			return "redirect:/login";
		}

		MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
		
		if (member == null) {
			return "redirect:/login";
		}
		
		// (메뉴)
		m.addAttribute("member_name", member.getMember_name());
		m.addAttribute("AttendanceSummaryList", attendanceService.AttendanceList(member.getMember_number()));
		m.addAttribute("AttendanceDetailList", attendanceService.AttendanceDetailList(member.getMember_number()));
		m.addAttribute("TotalDays", attendanceService.AttendanceTotalDays(member.getMember_number()));
		m.addAttribute("AttendanceTotal", attendanceService.AttendanceTotal(member.getMember_number()));// 사용안하고 있음...
		return "attendance";
	}

	// 증빙서류 제출(버튼)
	@PostMapping("saveAttendReason")
	public String insertAttendanceReason(@RequestParam("file") MultipartFile files,
			@RequestParam("courseName") String courseName, @RequestParam("attendDate") Date attendDate,
			@RequestParam("attendId") Integer attendId, @RequestParam("attendFileReason") String attendFileReason,
			RedirectAttributes redirectAttributes, Model m) {
		// 리다이렉트(Redirect) 시 일회성 메시지 전달/Session에 잠시 저장 후 바로 삭제

//		 if( files == null || files.isEmpty()) {
//			 
//			 log.error("증빙 파일이 제출되지 않았습니다.");
//			 m.addAttribute("errorMessage","증빙 파일을 반드시 첨부해야 합니다.");
//			 
//			 
//			 
//			 //addFlashAttribute 데이터를 Session에 잠깐 저장했다가, 리다이렉션 이후 다음 요청에서 데이터를 꺼내 Model에 넣어주고 세션에서는 바로 삭제하는 기능
//			 return "redirect:attendance";
//		 }
		log.info("[AttendanceController-insertAttendanceReason] 요청" + courseName);

		AttendanceFileVO fileVO = new AttendanceFileVO();
		fileVO.setAttendId(attendId);
		fileVO.setAttendFileReason(attendFileReason);

		try {
			// 파일이 존재하는지 확인
			if (files != null && !files.isEmpty()) {
				String originFilename = files.getOriginalFilename();
				log.info("원본파일명:" + originFilename);

				String filename = new MD5Generator(originFilename).toString();
				String ext = originFilename.substring(originFilename.lastIndexOf("."));
				String filename1 = filename + ext;
				log.info("변경파일명:" + filename1);

				String savepath = System.getProperty("user.dir")
						+ "\\src\\main\\resources\\static\\soomin_files\\attendance";// 파일 저장경로
				log.info("저장경로:" + savepath);

				if (!new File(savepath).exists()) {// 경로 확인
					new File(savepath).mkdirs();// 경로확인하기
				}

				// file 저장하기
				String filepath = savepath + "\\" + filename1;
				files.transferTo(new File(filepath));
				log.info(filepath + "저장 됨");

				fileVO.setAttendFileOrigin(originFilename);
				fileVO.setAttendFileMD5(filename1);
				fileVO.setAttendFileSavepath(filepath);
				attendanceService.insertAttendaceReason(fileVO);

			} else {
				attendanceService.insertAttendaceReason(null);
			}

		} catch (Exception e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}

		return "redirect:attendance";

	}
}
