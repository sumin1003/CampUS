package com.example.test.controll;

import java.io.File;
import java.sql.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.test.domain.AttendanceFileVO;
import com.example.test.domain.TestMemberVO;
import com.example.test.domain.SessionMemberVO;
import com.example.test.service.AttendanceService;
import com.example.test.service.LoginService;
import com.example.test.util.MD5Generator;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class AttendanceController {

	@Autowired
	private AttendanceService attendanceService;

	@Autowired
	private LoginService loginService;

	// attendance화면 표시
	@GetMapping("/attendance")
	public String AttendanceList(HttpSession session, Model m) {
		log.info("[AttendanceController-AttendanceList] 요청");

		SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");

		m.addAttribute("SESSION_MEMBER", sessionMember);

		TestMemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());

		m.addAttribute("member_name", member.getMember_name());
		m.addAttribute("AttendanceSummaryList", attendanceService.AttendanceList(member.getMember_number()));
		m.addAttribute("AttendanceDetailList", attendanceService.AttendanceDetailList(member.getMember_number()));
		m.addAttribute("TotalDays", attendanceService.AttendanceTotalDays(member.getMember_number()));
		m.addAttribute("AttendanceTotal", attendanceService.AttendanceTotal(member.getMember_number()));// 사용안하고 있음...
		return "attendance";
	}

	// 증빙서류 제출(버튼)
	@PostMapping("/saveAttendReason")
	public String insertAttendanceReason(@RequestParam("file") MultipartFile files,
			@RequestParam("courseName") String courseName, @RequestParam("attendDate") Date attendDate,
			@RequestParam("attendId") Integer attendId, @RequestParam("attendFileReason") String attendFileReason) {
		log.info("[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[여기까지 오니?");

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
				fileVO.setAttendFileSavepath(savepath);

			}

			attendanceService.insertAttendaceReason(fileVO);

		} catch (Exception e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}

		return "redirect:/attendance";

	}
}
