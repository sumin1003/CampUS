package com.example.soomin.controll;

<<<<<<< HEAD
=======
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.log;
>>>>>>> chattingTest2

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
<<<<<<< HEAD
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
=======

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
>>>>>>> chattingTest2
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
<<<<<<< HEAD
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.config.OAuth2LogoutHandler;
=======
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.config.OAuth2LogoutHandler;
import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;
>>>>>>> chattingTest2
import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.service.AttendanceService;
import com.example.soomin.util.MD5Generator;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class AttendanceController {

    private final OAuth2LogoutHandler OAuth2LogoutHandler;

	@Autowired
	private AttendanceService attendanceService;

	// (메뉴)
	@Autowired
	private LoginService loginService;

    AttendanceController(OAuth2LogoutHandler OAuth2LogoutHandler) {
        this.OAuth2LogoutHandler = OAuth2LogoutHandler;
    }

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
	//증명서류제출 파일 저장
	@PostMapping("saveAttendReason")
	public String insertAttendanceReason(@RequestParam("file") MultipartFile files,
	        @RequestParam("courseName") String courseName, @RequestParam("attendDate") Date attendDate,
	        @RequestParam("attendId") Integer attendId, @RequestParam("attendFileReason") String attendFileReason,
	        RedirectAttributes redirectAttributes, Model m) {

	    log.info("[AttendanceController-insertAttendanceReason] 요청" + attendId);
<<<<<<< HEAD
	    
	    //파일 정보를 담을 VO 객체 생성 및 기본 정보 설정
	    AttendanceFileVO fileVO = new AttendanceFileVO();
	    fileVO.setAttendId(attendId);	// 출석 ID 설정
	    fileVO.setAttendFileReason(attendFileReason);	// 사유 내용 설정

	    try {
	    	//파일이 업로드 되었는지 확인
	        if (files != null && !files.isEmpty()) {
	        	//원본 파일명 추출
	            String originFilename = files.getOriginalFilename();
	            log.info("원본파일명:" + originFilename);

	            //파일명을 MD5로 암호화
	            String filename = new MD5Generator(originFilename).toString();
	            //파일 확장자 추출
	            String ext = originFilename.substring(originFilename.lastIndexOf("."));
	            //최종 파일명 = 암호화된 이름 + 확장자
	            String filename1 = filename + ext;
	            log.info("변경파일명:" + filename1);

	            // 실제 파일을 저장할 서버 경로 생성
	            String savepath = UPLOAD_ROOT_DIR + File.separator + "attendance"; 
	            // 폴더가 없으면 생성 (중간 폴더도 모두 생성)
	            new File(savepath).mkdirs();
	            
	            //전체 파일 경로 조합
	            String filepath = savepath + File.separator + filename1;
	            //파일을 실제 서버 디스크에 저장 // transferTo(): MultipartFile의 내용을 지정된 경로에 저장
	            files.transferTo(new File(filepath));
	            log.info(filepath + " 저장 됨");

	            // DB에 저장할 경로 생성 (상대 경로)
	            String dbPath = "\\soomin_files\\attendance\\" + filename1;
	            
	            //VO 객체에 파일 정보 설정
	            fileVO.setAttendFileOrigin(originFilename);	// 원본 파일명
	            fileVO.setAttendFileMD5(filename1);	 // 암호화된 파일명
	            fileVO.setAttendFileSavepath(dbPath); // DB 저장용 경로

	            // 파일 정보와 사유서를 DB에 저장
	            attendanceService.insertAttendaceReason(fileVO);
	            
	            redirectAttributes.addFlashAttribute("message","증빙서류 제출이 완료되었습니다.");
	            
	            
	        } else {
	        	redirectAttributes.addFlashAttribute("message","파일이 없습니다.");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        redirectAttributes.addFlashAttribute("message", "저장 중 오류가 발생했습니다.");

=======

	    AttendanceFileVO fileVO = new AttendanceFileVO();
	    fileVO.setAttendId(attendId);
	    fileVO.setAttendFileReason(attendFileReason);

	    try {
	        if (files != null && !files.isEmpty()) {
	            String originFilename = files.getOriginalFilename();
	            log.info("원본파일명:" + originFilename);

	            String filename = new MD5Generator(originFilename).toString();
	            String ext = originFilename.substring(originFilename.lastIndexOf("."));
	            String filename1 = filename + ext;
	            log.info("변경파일명:" + filename1);

	            // 1️⃣ 실제 서버에 저장할 경로
	            String savepath = UPLOAD_ROOT_DIR + File.separator + "attendance";  
	            new File(savepath).mkdirs();

	            String filepath = savepath + File.separator + filename1;
	            files.transferTo(new File(filepath));
	            log.info(filepath + " 저장 됨");

	            // 2️⃣ DB에 저장할 값 (상대 경로 포함)
	            String dbPath = "\\soomin_files\\attendance\\" + filename1;

	            fileVO.setAttendFileOrigin(originFilename);
	            fileVO.setAttendFileMD5(filename1);
	            fileVO.setAttendFileSavepath(dbPath); // DB에는 경로 포함

	            // 파일 정보와 사유서를 DB에 저장
	            attendanceService.insertAttendaceReason(fileVO);

	        } else {
	            attendanceService.insertAttendaceReason(null);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
>>>>>>> chattingTest2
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
<<<<<<< HEAD
	// 학사팀 SSE 연결 엔드포인트 추가
	// ========================================
	@GetMapping("/admin/connect/{memberNumber}")
	public SseEmitter connectAdmin(@PathVariable Integer memberNumber) {
	    log.info("학사팀 SSE 연결 요청: {}", memberNumber);
	    return attendanceService.createEmitterForAdmin(memberNumber);
	}
	
	//클래스 로딩 시 딱 1번 생성,모든 메소드에서 공유해서 사용	//현재 프로젝트의 실행 경로를 가져옴		//프로젝트 경로 뒤에 폴더 경로를 붙임
	private static String UPLOAD_ROOT_DIR = System.getProperty("user.dir") + "\\src\\main\\resources\\static\\soomin_files";
	// 이 블록은 클래스가 처음 로딩될 때 딱 1번 자동 실행됨    // 생성자보다도 먼저 실행됨
	static {
	    // 폴더 자동 생성 //업로드 폴더 경로 생성
	    File uploadDir = new File(UPLOAD_ROOT_DIR + "\\attendance"); //이 경로를 가리키는 File 객체 생성 //아직 실제 폴더를 만든 건 아님! (경로만 지정한 상태)
	    //폴더가 없으면 생성
	    if (!uploadDir.exists()) { //해당 폴더가 실제로 존재하는지 확인 //폴더가 없으면 true
	        uploadDir.mkdirs(); //폴더를 생성함 (중간에 없는 폴더도 모두 생성)
	        System.out.println("✅ 폴더 생성: " + uploadDir.getAbsolutePath()); //절대 경로를 문자열로 반환
	    }
	    System.out.println("✅ 파일 저장 경로: " + UPLOAD_ROOT_DIR);
	}
	// ============================================
	// 📌 왜 이렇게 만들었을까?
	// ============================================
	/*
	 * 1. 파일 업로드 기능을 사용하려면 폴더가 필요
	 * 2. 매번 폴더 존재 확인하면 비효율적
	 * 3. 서버 시작할 때 딱 1번만 폴더를 만들어두면 편함
	 * 4. static 블록은 이런 "초기 설정"을 할 때 사용
	 */
=======
	
	//증빙서류 파일 경로
	//private static final String FileStorageRoot="\\soomin_files\\attendance";
//	private static final String UPLOAD_ROOT_DIR_LOCAL = "D:\\springweb_DATA\\attendance_files";
	private static final String UPLOAD_ROOT_DIR_LOCAL = System.getProperty("user.dir")+"\\src\\main\\resources\\static\\soomin_files\\attendance";
//	private static final String UPLOAD_ROOT_DIR_PRODUCTION = "C:\\SERVER_DATA\\attendance_files";
	private static final String UPLOAD_ROOT_DIR_PRODUCTION = System.getProperty("user.dir")+"\\src\\main\\resources\\static\\soomin_files\\attendance";
	
	//private static String UPLOAD_ROOT_DIR = "D:\\springweb\\projectTest6";
	private static String UPLOAD_ROOT_DIR = System.getProperty("user.dir")+"\\src\\main\\resources\\static\\soomin_files\\attendance";
    static {
        // 로컬 PC의 사용자 이름이 'ict'이거나, 로컬 경로가 실제로 존재하면 로컬 경로 사용
        if (System.getProperty("user.name").equals("ict") || new File(UPLOAD_ROOT_DIR_LOCAL).exists()) { 
            UPLOAD_ROOT_DIR = UPLOAD_ROOT_DIR_LOCAL;
            System.out.println("✅ 파일 루트 경로 (로컬 PC): " + UPLOAD_ROOT_DIR);
        } else {
            // 그 외의 경우 (Git 배포된 서버 등)에는 운영 경로 사용
            UPLOAD_ROOT_DIR = UPLOAD_ROOT_DIR_PRODUCTION;
            System.out.println("✅ 파일 루트 경로 (운영 서버): " + UPLOAD_ROOT_DIR);
        }
    }
>>>>>>> chattingTest2

	/*
	 * 원래 스프링의 기본
	 *   -> 리턴형으로 뷰페이지를 지정
	 *   void
	 *   string
	 *   
	 *  값만 보내기 ( 비동기 통신 -> ajax )
	 *  	@RestController
	 *     return 데이타
	 *     
	 *  나를 호출한 화면에서 서버가 주는 데이타르 받아서 처리
	 *  
	 */
<<<<<<< HEAD
	//증빙서류제출 후 교수에서 화면 미리보기
	//파일 데이터처리 <byte[]> 기본형 바이트 배열 사용
    @GetMapping("/previewAttendFile")
    public ResponseEntity<byte[]> previewAttendFile(@RequestParam("attendId") Integer attendId) throws IOException {
    	
    	// 1️. DB에서 출석 파일 정보 조회 // - 파일 저장 경로 // - 원본 파일명
        AttendanceFileVO fileInfo = attendanceService.getAttendFile(attendId);
        
        // DB에 저장된 파일 경로// 예: "\soomin_files\attendance\파일.png"
        String dbPath = fileInfo.getAttendFileSavepath(); 
        
        // 사용자가 업로드한 원래 파일 이름 // 예: "출석표.png"
        String attendFileOrigin = fileInfo.getAttendFileOrigin();

        // 2️. DB 경로에서 공통 prefix 제거	// "\soomin_files\attendance\" 부분을 제거해서	// 실제 파일 이름만 추출	// 결과: "파일.png"
        // DB 경로에서 "\soomin_files\attendance\" 제거 → 실제 서버 경로와 결합
        String filename = dbPath.replaceFirst("^\\\\soomin_files\\\\attendance\\\\", "");
        
        // 3️. 실제 서버 디스크 경로 조합
        // 예: UPLOAD_ROOT_DIR = "D:/springweb_DATA" // 최종 경로 = D:/springweb_DATA/attendance/파일.png
        Path filePath = Paths.get(UPLOAD_ROOT_DIR, "attendance", filename);

        // 4️. 파일이 실제로 존재하는지 체크
=======
	//증빙서류제출 후 교수,학사팀에서 화면 미리보기
	//파일 데이터처리 <byte[]> 기본형 바이트 배열 사용
    @GetMapping("/previewAttendFile")
    public ResponseEntity<byte[]> previewAttendFile(@RequestParam("attendId") Integer attendId) throws IOException {

        AttendanceFileVO fileInfo = attendanceService.getAttendFile(attendId);
        String dbPath = fileInfo.getAttendFileSavepath(); // "\soomin_files\attendance\파일.png"
        String attendFileOrigin = fileInfo.getAttendFileOrigin();

        // DB 경로에서 "\soomin_files\attendance\" 제거 → 실제 서버 경로와 결합
        String filename = dbPath.replaceFirst("^\\\\soomin_files\\\\attendance\\\\", "");
        Path filePath = Paths.get(UPLOAD_ROOT_DIR, "attendance", filename);

>>>>>>> chattingTest2
        if (!Files.exists(filePath)) {
            System.out.println("❌ 파일이 존재하지 않습니다: " + filePath);
            return ResponseEntity.notFound().build();
        }

<<<<<<< HEAD
        // 5️. 파일을 byte 배열로 읽기		// (이미지, PDF 등 어떤 파일이든 처리 가능)
        byte[] fileData = Files.readAllBytes(filePath);
        
        // 6️. 파일 확장자 기준으로 MIME 타입 결정	// 예: image/png, application/pdf
        String mimeType = getMimeType(filename);

        // 7️. HTTP 응답 생성 (브라우저에 파일 전달)
        return ResponseEntity.ok()
                // 브라우저에게 파일 타입 알려줌 (미리보기 핵심)
                .contentType(MediaType.parseMediaType(mimeType))
                
                // inline → 브라우저에서 바로 열기	// attachment → 다운로드 강제	// filename*=UTF-8 → 한글 파일명 깨짐 방지
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename*=UTF-8''" + attendFileOrigin)
                
                // 실제 파일 데이터 전송
=======
        byte[] fileData = Files.readAllBytes(filePath);
        String mimeType = getMimeType(filename);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(mimeType))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename*=UTF-8''" + attendFileOrigin)
>>>>>>> chattingTest2
                .body(fileData);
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
