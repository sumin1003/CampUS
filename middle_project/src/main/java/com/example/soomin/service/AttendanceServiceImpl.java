package com.example.soomin.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
<<<<<<< HEAD
=======
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
>>>>>>> chattingTest2

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.domain.AttendanceVO;
import com.example.soomin.repository.AttendanceFileRepository;
import com.example.soomin.repository.AttendanceRepository;

import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AttendanceServiceImpl implements AttendanceService{

	@Autowired
	private AttendanceRepository attendanceRepository;
	
	@Autowired
	private AttendanceFileRepository attendanceFileRepository;
	
	//SSE 관련 추가 / 교수별 SseEmitter 저장(professorId -> List<SseEmitter>)
	// Map<교수ID, SSE연결 리스트>  =교수별로 SSE 연결들을 저장하는 창고
	private final Map<Integer, CopyOnWriteArrayList<SseEmitter>> emittersByProfessor 
    = new ConcurrentHashMap<>();
	
<<<<<<< HEAD
	// 클래스 맨 위에 학사팀용 맵 추가
	private final Map<Integer, CopyOnWriteArrayList<SseEmitter>> emittersByAdmin 
    = new ConcurrentHashMap<>();
	
	// shutdown() 메소드 수정 (기존 메소드에 추가)
	@PreDestroy  //서버 종료 시 자동 실행
	public void shutdown() {
	    log.info("=== SSE 서비스 종료 시작 ===");
	    
	    // 교수 연결 종료 (기존)
	    emittersByProfessor.forEach((professorNumber, emitters) -> {
	        emitters.forEach(emitter -> {
	            try {
	                emitter.send(SseEmitter.event()
	                    .name("serverShutdown")
	                    .data("서버 종료"));
	                emitter.complete();
	            } catch (Exception e) {
	                log.debug("교수 종료 처리 실패", e);
	            }
	        });
	        emitters.clear();
	    });
	    
	    // ⭐ 학사팀 연결 종료 추가
	    emittersByAdmin.forEach((adminNumber, emitters) -> {
	        emitters.forEach(emitter -> {
	            try {
	                emitter.send(SseEmitter.event()
	                    .name("serverShutdown")
	                    .data("서버 종료"));
	                emitter.complete();
	            } catch (Exception e) {
	                log.debug("학사팀 종료 처리 실패", e);
	            }
	        });
	        emitters.clear();
	    });
	    
	    emittersByProfessor.clear();
	    emittersByAdmin.clear();
=======
	//SSE . 서버 종료 시 자동 실행
	@PreDestroy
	public void shutdown() {
	    log.info("=== SSE 서비스 종료 시작 ===");
	    log.info("현재 연결된 교수 수: {}", emittersByProfessor.size());
	    
	    // 모든 emitter에게 즉시 종료 신호 전송 및 complete 처리
	    emittersByProfessor.forEach((professorNumber, emitters) -> {
	        log.info("교수 번호 {} - {} 개 연결 종료 중", professorNumber, emitters.size());
	        
	        // CopyOnWriteArrayList이므로 안전하게 순회 가능
	        emitters.forEach(emitter -> {
	            try {
	                // 종료 이벤트 전송 (선택사항)
	                emitter.send(SseEmitter.event()
	                    .name("serverShutdown")
	                    .data("서버 종료"));
	            } catch (Exception e) {
	                log.debug("종료 이벤트 전송 실패 (무시): {}", e.getMessage());
	            }
	            
	            try {
	                emitter.complete();
	            } catch (Exception e) {
	                log.debug("Emitter complete 실패 (무시): {}", e.getMessage());
	            }
	        });
	        
	        emitters.clear();
	    });
	    
	    // 맵 전체 클리어
	    emittersByProfessor.clear();
>>>>>>> chattingTest2
	    
	    log.info("=== SSE 서비스 종료 완료 ===");
	}
	
	//학생 출석관리 전체 조회
	public List<AttendanceVO> AttendanceList(Integer memberNumber){
		return attendanceRepository.AttendanceList(memberNumber);
	}
	
	//학생 출석관리 과목별 조회
	public List<AttendanceVO> AttendanceDetailList(Integer memberNumber) {
		return attendanceRepository.AttendanceDetailList(memberNumber);
	}
	
	//개설강의 별 총 수업 일수 
	public Integer AttendanceTotalDays(Integer memberNumber) {
		return attendanceRepository.AttendanceTotalDays(memberNumber);
	}
	
	//과목별 지각,결석 합산(사용안함)
	public Integer AttendanceTotal(Integer memberNumber) {
		return attendanceRepository.AttendanceTotal(memberNumber);
	}
	
	//증빙서류제출에 따른 파일 저장 및 ATTEND_ACCEPT 'WP'로 변경하여 교수에게 전달
	@Transactional
	public void insertAttendaceReason(AttendanceFileVO fvo) {
		log.info("▶️ Service 시작: insertAttendaceReason. AttendId: {}", fvo.getAttendId()); // 1. 시작 로그
		//attend_accept 상태 WP변경
		attendanceRepository.updateAttendanceAccept(fvo);
		log.info("✅ WP 상태 업데이트 완료."); // 2. 업데이트 성공 로그
		//지각/결석 추가
		//attendanceRepository.insertAttendaceReason(vo);
		
		if(fvo.getAttendFileMD5() != null) { //파일이 들어오면
			//fvo.setAttendFileId(vo.getAttendId());
			//먼저 출석 사유의 ID(vo.getAttendId())를 파일 정보에 넣어 연결
			attendanceFileRepository.insertFile(fvo);
			log.info("✅ 파일 INSERT 완료."); // 3. 파일 INSERT 성공 로그
			//연결된 파일 정보를 파일 테이블에 저장
		}
		// SSE 알림 전송 로직
	    // =========================================================
	    try {
	    	log.info("📢 SSE 알림 전송 시도."); // 4. SSE 시작 로그
	        // A. 담당 교수 ID 조회
	        //    (예: attendId를 통해 해당 강의를 담당하는 교수 member_number를 찾음)
	        Integer professorMemberNumber = attendanceRepository.findProfessorByAttendId(fvo.getAttendId());

	        // B. 알림에 사용할 AttendanceVO 정보 조회
	        //    (예: 출석 날짜, 학생 이름, 강의명 등 알림창에 띄울 정보를 조회)
	        AttendanceVO notificationData = attendanceRepository.getAttendanceDetailsForNotification(fvo.getAttendId());
	        
	        // C. 알림 전송 실행
	        if (professorMemberNumber != null && notificationData != null) {
	            notifyNewDocumentToProfessor(professorMemberNumber, notificationData);
	            log.info("📢 출석 사유 제출 알림이 교수({})에게 전송되었습니다.", professorMemberNumber);
	        } else {
	            log.warn("알림 전송 실패: 교수 ID({}) 또는 알림 데이터가 없습니다.", professorMemberNumber);
	        }
	        
	    } catch (Exception e) {
	        // 알림 전송은 비즈니스 핵심이 아니므로, 실패해도 트랜잭션 롤백은 하지 않도록 처리할 수 있습니다.
	        log.error("SSE 알림 전송 중 오류 발생", e);
	    }
	    log.info("▶️ Service 종료: insertAttendaceReason 완료."); // 5. 종료 로그
	}
	
	//교수용 SSE 연결 생성
	public SseEmitter createEmitterForProfessor(Integer memberNumber) {
<<<<<<< HEAD
		SseEmitter emitter = new SseEmitter(60_000L); // 1분
=======
		SseEmitter emitter = new SseEmitter(30_000L); // 5초
>>>>>>> chattingTest2
        
        // 교수 학번별 emitter 리스트 가져오기
        emittersByProfessor.putIfAbsent(memberNumber, new CopyOnWriteArrayList<>());
        CopyOnWriteArrayList<SseEmitter> emitters = emittersByProfessor.get(memberNumber);
        emitters.add(emitter);
        /***단계별:**
        1. putIfAbsent: 해당 교수의 리스트가 없으면 새로 만들기
        2. get: 해당 교수의 리스트 가져오기
        3. add: 새 연결을 리스트에 추가*/
        
        // 연결 종료 처리
        emitter.onCompletion(() -> {  //연결이 정상 종료되면 실행
            emitters.remove(emitter); //종료된 연결을 리스트에서 제거
            log.info("SSE 연결 종료: {}", memberNumber);
        });
        
        emitter.onTimeout(() -> { //30분 지나서 자동 종료되면 실행
        	emitter.complete(); //모든 SSE 연결 닫기
            emitters.remove(emitter);
            log.info("SSE 타임아웃: {}", memberNumber);
        });
        
        emitter.onError(e -> { //네트워크 오류 등 에러 발생 시 실행
        	emitter.complete(); //모든 SSE 연결 닫기
            emitters.remove(emitter);
            log.error("SSE 에러: {}", memberNumber, e);
        });
        
        // 연결 성공 메시지 전송
        try {
            emitter.send(SseEmitter.event()  //send: 교수 브라우저로 데이터 전송 //event().name("connected"): 이벤트 이름 지정
                .name("connected")
                .data("SSE 연결 성공")); //data("SSE 연결 성공"): 전송할 데이터
            log.info("✅ SSE 연결 성공: {}", memberNumber);
        } catch (IOException e) {
            emitters.remove(emitter);
            log.error("SSE 초기 메시지 전송 실패", e);
        }
        
        return emitter; //생성한 연결을 Controller로 반환 - Controller가 이걸 클라이언트에게 전달
    }

	// 서류 제출 시 교수에게 알림을 보내는 핵심 로직
	public void sendAttendanceAlert(Integer professorMemberNumber, String studentName) {
	    
	    // 1. 해당 교수의 Emitter 리스트를 가져옵니다.
	    CopyOnWriteArrayList<SseEmitter> emitters = emittersByProfessor.get(professorMemberNumber);
	    
	    // 리스트가 없다면(교수가 로그인 중이 아니라면) 알림을 보낼 필요 없음
	    if (emitters == null || emitters.isEmpty()) {
	        log.warn("교수 {}는 현재 SSE 연결 상태가 아닙니다.", professorMemberNumber);
	        return;
	    }
	    
	    // 2. 알림 메시지 생성
	    String message = studentName + " 학생이 출석 증빙 서류를 제출했습니다.";
	    
	    // 3. 알림 전송 및 연결 종료 처리
	    // CopyOnWriteArrayList를 순회하며 안전하게 처리
	    for (SseEmitter emitter : emitters) {
	        try {
	            // 알림 데이터 전송
	            emitter.send(SseEmitter.event()
	                .name("newAttendanceRequest")
	                .data(message));
	                
	            log.info("✅ 교수 {}에게 알림 전송 성공: {}", professorMemberNumber, message);
	            
	            // 🌟🌟 핵심 수정: 알림 전송에 성공하면 연결을 즉시 종료합니다.
	            emitter.complete(); 
	            
	        } catch (IOException e) {
	            // 전송 실패 (네트워크 끊김 등) 시 에러 처리
	            log.error("교수 {}에게 알림 전송 실패", professorMemberNumber, e);
	            emitter.completeWithError(e);
	            
	        } finally {
	            // 🌟🌟 핵심 수정: Map에서 해당 Emitter를 즉시 제거합니다.
	            // onCompletion 핸들러가 자동으로 제거하겠지만, 명시적으로 처리하는 것이 더 안전합니다.
	            emitters.remove(emitter);
	        }
	    }
	}
	//특정 교수에게 새 증빙서류 알림 전송
	public void notifyNewDocumentToProfessor(Integer memberNumber, AttendanceVO vo) {
		// Map에서 해당 교수(member_number)의 연결 리스트를 가져옴
		CopyOnWriteArrayList<SseEmitter> emitters = emittersByProfessor.get(memberNumber);
        
		//해당 교수가 **접속 안 했거나** 연결이 **없으면** 종료 (나중에 교수가 로그인하면 DB에서 조회)
        if (emitters == null || emitters.isEmpty()) {
            log.warn("연결된 교수 없음: {}", memberNumber);
            return;
        }
        //전송 실패한 연결들을 담을 빈 리스트 생성(전송 시도하다가 실패한 것들을 여기 담아서 나중에 한꺼번에 제거)
        CopyOnWriteArrayList<SseEmitter> deadEmitters = new CopyOnWriteArrayList<>();
        
        //모든 연결에 알림 전송(해당 교수의 모든 연결을 하나씩 순회)
        for (SseEmitter emitter : emitters) {
            try {
            	//데이터 전송
                emitter.send(SseEmitter.event()
                    .name("newDocument") // 이벤트 이름
                    .data(vo)); // AttendanceVO 객체 전송
                log.info("📄 알림 전송 성공: {}", memberNumber);
            } catch (Exception e) {
                deadEmitters.add(emitter);
                log.error("알림 전송 실패", e);
            }
        }
        
        // 죽은 emitter 제거 , 전송 실패한 연결들을 리스트에서 일괄 제거
        emitters.removeAll(deadEmitters);
    }
	
<<<<<<< HEAD
	// ========================================
	// 학사팀 SSE 연결 생성 메소드 추가
	// ========================================
	public SseEmitter createEmitterForAdmin(Integer memberNumber) {
	    SseEmitter emitter = new SseEmitter(30_000L);
	    
	    emittersByAdmin.putIfAbsent(memberNumber, new CopyOnWriteArrayList<>());
	    CopyOnWriteArrayList<SseEmitter> emitters = emittersByAdmin.get(memberNumber);
	    emitters.add(emitter);
	    
	    emitter.onCompletion(() -> {
	        emitters.remove(emitter);
	        log.info("학사팀 SSE 연결 종료: {}", memberNumber);
	    });
	    
	    emitter.onTimeout(() -> {
	        emitter.complete();
	        emitters.remove(emitter);
	    });
	    
	    emitter.onError(e -> {
	        emitter.complete();
	        emitters.remove(emitter);
	    });
	    
	    try {
	        emitter.send(SseEmitter.event()
	            .name("connected")
	            .data("학사팀 SSE 연결 성공"));
	        log.info("✅ 학사팀 SSE 연결 성공: {}", memberNumber);
	    } catch (IOException e) {
	        emitters.remove(emitter);
	    }
	    
	    return emitter;
	}

	// ========================================
	// 학사팀 알림 전송 메소드 추가
	// ========================================
	public void notifyAttendanceApprovalToAdmin(AttendanceVO vo) {
	    log.info("📢 학사팀 알림 전송 시작");
	    
	    // 모든 학사팀 직원에게 알림
	    emittersByAdmin.forEach((adminNumber, emitters) -> {
	        if (emitters == null || emitters.isEmpty()) {
	            log.warn("학사팀 {} 연결 없음", adminNumber);
	            return;
	        }
	        
	        CopyOnWriteArrayList<SseEmitter> deadEmitters = new CopyOnWriteArrayList<>();
	        
	        for (SseEmitter emitter : emitters) {
	            try {
	                emitter.send(SseEmitter.event()
	                    .name("attendanceApproved")
	                    .data(vo));
	                log.info("✅ 학사팀 {}에게 알림 전송 성공", adminNumber);
	            } catch (Exception e) {
	                deadEmitters.add(emitter);
	                log.error("학사팀 알림 전송 실패", e);
	            }
	        }
	        
	        emitters.removeAll(deadEmitters);
	    });
	}
	// 알림용 데이터 조회 메소드
	public AttendanceVO getAttendanceDetailsForNotification(Integer attendId) {
	    return attendanceRepository.getAttendanceDetailsForNotification(attendId);
	}
	
=======
>>>>>>> chattingTest2
	//출석 증빙서류파일 교수,학사팀 화면 미리보기
	//DB에서 savedFileName (서버 저장 이름)과 originalFileName (원본 이름) 두 가지를 조회하여 Map<String, String> 형태로 반환
	public AttendanceFileVO getAttendFile(Integer attendId) {
        log.info("getAttendFile - attendId {}", attendId);
		return attendanceFileRepository.getAttendFile(attendId);
	}
}
