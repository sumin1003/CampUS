package com.example.soomin.controll;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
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
		//로그인정보
		m.addAttribute("MEMBER_NUMBER", member.getMember_number());
	    m.addAttribute("MEMBER_ROLE", member.getMember_role());
		m.addAttribute("member_name", member.getMember_name());
		
		//학생 출석관리 전체 조회
		m.addAttribute("AttendanceSummaryList", attendanceService.AttendanceList(member.getMember_number()));
		//학생 출석관리 과목별 조회
		m.addAttribute("AttendanceDetailList", attendanceService.AttendanceDetailList(member.getMember_number()));
		//개설강의 별 총 수업 일수 
		m.addAttribute("TotalDays", attendanceService.AttendanceTotalDays(member.getMember_number()));
		//과목별 지각,결석 합산(사용안함)
		m.addAttribute("AttendanceTotal", attendanceService.AttendanceTotal(member.getMember_number()));// 사용안하고 있음...
		return "attendance";
	}

	// 증빙서류 제출(버튼)
	@PostMapping("saveAttendReason")
	public String insertAttendanceReason(@RequestParam("file") MultipartFile files,
			@RequestParam("courseName") String courseName, @RequestParam("attendDate") Date attendDate,
			@RequestParam("attendId") Integer attendId, @RequestParam("attendFileReason") String attendFileReason,
			RedirectAttributes redirectAttributes, Model m) {

		log.info("[AttendanceController-insertAttendanceReason] 요청" + attendId);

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
				//파일 정보와 사유서를 DB에 저장 (Service 호출)
				attendanceService.insertAttendaceReason(fileVO);

			} else {
				attendanceService.insertAttendaceReason(null);
			}

		} catch (Exception e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}

		return "redirect:attendance";

	}
	
	//SSE Controller의 두 가지 핵심 기능
	//Controller는 외부 요청을 받아 Service 계층과 연결해주는 창구
	//SSE 시스템에서 Controller는 크게 알림을 받는 교수의 연결과 알림을 발생시키는 학생의 제출이라는 두 가지 독립적인 역할을 수행
	@GetMapping(value = "/attendance/professor/connect/{memberNumber}",  // "/기본 경로(Base Path)/사용자 역할(교수(Professor) 역할의 사용자를 위한 것임을 명시)/행위(Action나(교수)는 실시간 알림을 받을 준비가 되었으니, 연결(Connection)을 설정해 달라)
            produces = MediaType.TEXT_EVENT_STREAM_VALUE) //가장 중요: SSE 미디어 타입 ,스트림 데이터(지속적인 이벤트)임을 클라이언트(브라우저)에게 알려줌
	@ResponseBody
	public SseEmitter connectForProfessor(@PathVariable("memberNumber") Integer memberNumber) {
	    log.info("교수 SSE 연결 요청: {}", memberNumber);
	    
	    // Service에서 SseEmitter 객체를 생성하고, 교수별 Map에 저장
	    return attendanceService.createEmitterForProfessor(memberNumber);
	}
	
	//증빙서류 파일 경로
	private static final String FileStorageRoot="D:\\springweb\\projectTest6\\src\\main\\resources\\static\\soomin_files\\attendance";
	
	//증빙서류제출 후 교수,학사팀에서 화면 미리보기
	//파일 데이터처리 <byte[]> 기본형 바이트 배열 사용
	@GetMapping("/previewAttendFile")
	public ResponseEntity<byte[]> previewAttendFile(@RequestParam(value = "attendId", required = false) Integer attendId) throws IOException {
		 // 디버깅: attendId 값 확인
	    System.out.println("받은 attendId: " + attendId);
	    
	    if (attendId == null || attendId == 0) {
	        System.out.println("❌ attendId가 null이거나 0입니다!");
	        return ResponseEntity.badRequest().build();
	    }
		AttendanceFileVO fileInfo = attendanceService.getAttendFile(attendId);
		//attendId를 사용하여 DB에서 파일 정보를 조회 (파일 이름만 가정)
		String attendFileSavepath = fileInfo.getAttendFileSavepath(); // Map의 키 이름
		String attendFileOrigin = fileInfo.getAttendFileOrigin(); //Map의 키 이름
		//파일 저장 경로와 파일 이름을 합쳐 최종 파일의 Path를 생성
		Path filePath = Paths.get(attendFileSavepath);
		//파일 존재 여부 체크 및 데이터 읽기
		if(!Files.exists(filePath)) {
			// 파일을 찾을 수 없을 때 404 응답
			return ResponseEntity.notFound().build();
		}
		
		byte[] fileData = Files.readAllBytes(filePath);
		
		//파일 확장자를 기반으로 Content-Type (MIME 타입) 결정=파일의 종류(유형)가 무엇인지를 알아내기 위해 사용하는 함수
		String mimeType = getMimeType(attendFileSavepath);
		
		return ResponseEntity.ok()  // HTTP 상태 200 (성공) 응답 시작
                .contentType(MediaType.parseMediaType(mimeType)) // 응답 내용이 '무엇'(PDF, JPG 등)인지 MIME 타입으로 지정
                .header(HttpHeaders.CONTENT_DISPOSITION, 
                        "inline; filename*=UTF-8''" + attendFileOrigin)
                		// 파일 처리 방법 지정: 'inline'은 다운로드 대신 브라우저에 미리보기 하도록 지시
                .body(fileData); // 응답 본문에 파일의 실제 데이터(byte[])를 담아 전송
		
	}	

	//파일 확장자에 따라 적절한 MIME 타입을 반환하는 도우미 메서드
	//Controller 내부에 private 메서드로 정의
    private String getMimeType(String fileName) {
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        
        switch (extension) {
            case "pdf":
                return "application/pdf";
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            // 허용된 확장자 외에는 처리하지 않거나 예외 처리 필요
            default:
                // 지원하지 않는 파일 형식일 경우 예외를 발생시키거나 기본값을 반환할 수 있음
                // 여기서는 Unsupported Media Type (415)을 유도하기 위해 null이나 예외를 던짐
                throw new IllegalArgumentException("지원하지 않는 파일 형식입니다: " + extension);
        }
    }
}
