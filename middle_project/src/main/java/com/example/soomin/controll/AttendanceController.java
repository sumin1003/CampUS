package com.example.soomin.controll;

import java.io.File;
import java.sql.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.domain.AttendanceVO;
import com.example.soomin.service.AttendanceService;
import com.example.soomin.util.MD5Generator;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class AttendanceController {

	@Autowired
	private AttendanceService attendanceService;

	// attendance화면 표시
	@GetMapping("/attendance")
	public String AttendanceList(HttpSession session,Model m) {
		log.info("[AttendanceController-AttendanceList] 요청");
		
		//테스트용 고정 사용자 번호
		long member_number=2001L;
		log.info("테스트 사용자id:",member_number);
		
		m.addAttribute("AttendanceSummaryList",attendanceService.AttendanceList(member_number));
		m.addAttribute("AttendanceDetailList",attendanceService.AttendanceDetailList(member_number));
		m.addAttribute("TotalDays",attendanceService.AttendanceTotalDays(member_number));
		m.addAttribute("AttendanceTotal",attendanceService.AttendanceTotal(member_number));
		return "attendance";
	}
	
	 //증빙서류 제출(버튼)
	 @PostMapping("saveAttendReason") 
	 public String insertAttendanceReason(
			 @RequestParam("file") MultipartFile files
			 , @RequestParam("courseName") String courseName
			 , @RequestParam("attendDate") Date attendDate
			 , @RequestParam("attendFileReason") String attendFileReason) {
	 	 
		 //테스트용 고정 사용자 번호

		 Integer attendId=7001;
		 
		 AttendanceVO vo = new AttendanceVO();
		 vo.setAttendId(attendId);
		 vo.setCourseName(courseName);
		 vo.setAttendDate(attendDate);
		 vo.setAttendFileReason(attendFileReason);
		 
		 try { 
			 //파일이 존재하는지 확인
			 if(files != null && !files.isEmpty()) {
				 String originFilename = files.getOriginalFilename();
				 log.info("원본파일명:"+originFilename);
			 
				 String filename = new MD5Generator(originFilename).toString(); 
				 String ext = originFilename.substring(originFilename.lastIndexOf(".")); 
				 String filename1 = filename + ext; log.info("변경파일명:"+filename1);
			  
				 String savepath = System.getProperty("user.dir")
						 + "\\src\\main\\resources\\static\\soomin_files\\attendance";//파일 저장경로
				 log.info("저장경로:"+savepath);
			 
				 if(! new File(savepath).exists()) {//
					 new File(savepath).mkdirs();//
				 }
				 
				 //file 저장하기 
				 String filepath = savepath + "\\" + filename1;
				 files.transferTo(new File(filepath)); 
				 log.info(filepath+"저장 됨");
				  
				 AttendanceFileVO fileVO = new AttendanceFileVO(); 
				 fileVO.setAttendId(vo.getAttendId());
				 fileVO.setAttendFileOrigin(originFilename);
				 fileVO.setAttendFileMD5(filename1);
				 fileVO.setAttendFileSavepath(savepath);
				 attendanceService.insertAttendaceReason(vo, fileVO);
			 
			 } 
			 else {
				 attendanceService.insertAttendaceReason(vo, null); 
			 }
		} catch (Exception e) { // TODO Auto-generated catch block
			 e.printStackTrace(); 
		}
		
		return "redirect:attendance"; 
		
	 }	 
}
