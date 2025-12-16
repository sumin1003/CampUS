package com.example.soomin.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.soomin.domain.ProfessorDashboardVO;
import com.example.soomin.repository.ProfessorDashboardRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProfessorDashboardServiceImpl implements ProfessorDashboardService{
	
	

	@Autowired
	private ProfessorDashboardRepository professorDashboardRepository;
	
	//교수대시보드 헤더
	public List<ProfessorDashboardVO> ProfDashboardList(Integer memberNumber) {
		return professorDashboardRepository.ProfDashboardList(memberNumber);
	}
	
	//담당강의
	public List<ProfessorDashboardVO> AssignedCoursesList(Integer memberNumber){
		List<ProfessorDashboardVO> result = professorDashboardRepository.AssignedCoursesList(memberNumber);
		return result; 
	}
	
	//출석체크학생리스트
	public List<ProfessorDashboardVO> studentsList(Integer openId){
	    log.info("[Service - studentsList={} 호출] ", openId);
	    //학생리스트
	    List<ProfessorDashboardVO> result = professorDashboardRepository.studentsList(openId);
	    
	    //강좌정보
	   // ProfessorDashboardVO courseName = professorDashboardRepository.get
	    
	    
	    log.info("불러온 studentsList "+result.toString());
		return result;
		
	}
	
	//db에서 가져온 opendate를 계산, 즉 출석체크 select태그에 표시할 날짜를 계산해 controller에 반환(날짜계산만 담당)
	public List<String> getOpenDate(String openDateString) {
		// 포맷터 패턴 수정: 'yyyy.MM.dd' 형식 변경
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy.MM.dd");
		
		//LocalDate 객체를 담아 정렬해야 함
		List<LocalDate> dates = new ArrayList<>();
		if(openDateString == null || openDateString.isEmpty()) {
			return Collections.emptyList(); // 빈 리스트 반환
		}
		
		// '/'구분으로 날짜 분리
		String [] parts = openDateString.split("/");
		log.info("받은 openDateString 분리:{}",Arrays.toString(parts));
		for ( String part : parts ) {
			String dateStr = part.trim().split(" ")[0];//시간제거
			log.info("처리할 날짜 문자열:{}",dateStr);
			
			LocalDate StartDate;
			try {
				//dateStr 문자열을 1번 포맷터(규칙)에 따라 LocalDate 객체로 변환
				StartDate = LocalDate.parse(dateStr,formatter);
			} catch (Exception e) {
				log.info("날짜 가져오기 실패: "+dateStr,e);
				continue;
			}
			
			
			
			
			
			// 첫 시작일부터 16주 동안 매주 수업일 계산
			LocalDate date = StartDate;
			for (int i=0; i<16;i++) { //16주로 계산
				dates.add(date);
				date=date.plusWeeks(1); //다음주 날짜
			}
		}
		// 계산된 모든 날짜를 날짜 순으로 정렬 (LocalDate 객체 정렬)
		Collections.sort(dates);
		
		// 최종 문자열 결과를 담을 리스트 (변수명 updateDates 그대로 유지)
		List<String> updateDates = new ArrayList<>();
		for(LocalDate date : dates){
			//변수명 updateDate를 사용. 이미 List 이름이 updateDates이므로 충돌 방지
			String updateDate = date.format(formatter);
			// 최종 리스트에 포맷된 문자열 추가
			updateDates.add(updateDate);
		}
		return updateDates; // 최종 리스트 반환
	}
	
	// 출석체크한 학생 리스트 저장
	@Transactional
	public Integer saveAttendance (List<ProfessorDashboardVO> attendanceList) {
		// Controller나 Service 레이어의 메서드 내부
		// attendanceList가 null이거나(참조하는 객체가 없거나)
		if (attendanceList == null || attendanceList.isEmpty()) {
            return 0; // 데이터가 없는 경우(조회된 출석 목록이 없는 경우), 0 또는 오류 코드를 반환하여 추가 로직 실행을 막음
        }
		// 다수의 출석 데이터를 일괄 저장 repo의 일괄 삽입 메서드 호출
		return professorDashboardRepository.saveAttendance(attendanceList);
	}
	
	// 성적관리 탭 학생 성적리스트 저장
	@Transactional
	public Integer saveScore(List<ProfessorDashboardVO> scoreList) {
		log.info("저장할 데이터 건수: {}", scoreList.size());
		int count=0;
		for(ProfessorDashboardVO vo : scoreList) {
			// 총점 계산 (null 체크 포함)
	        int midTest = (vo.getMidTest() != null) ? vo.getMidTest() : 0;
	        int finalTest = (vo.getFinalTest() != null) ? vo.getFinalTest() : 0;
	        int task = (vo.getTask() != null) ? vo.getTask() : 0;
	        
	        int total = midTest + finalTest + task;
	        vo.setTotalScore(total);
	        
	        //학점 기본값 'N'
	        String grade = "N";
	        
	        boolean isAllScoresPresent = 
	                vo.getMidTest() != null && 
	                vo.getFinalTest() != null && 
	                vo.getTask() != null;
	        
	        if (isAllScoresPresent) {
	             // 3개 모두 입력 시에만 계산
	             grade = calculateGrade(total);
	        } else {
	        	// 3개 입력이 아닐 시
	        	grade = "N";
	        }
	        
	        vo.setEnrollGrade(grade);
	        count+=professorDashboardRepository.saveScoreList(vo);
			}
		
		return count;
	}

	//3개 점수가 입력된 grade를 받아서 학점으로 변경
	private String calculateGrade(int score) {
		if (score >= 285 ) return "A+";
		else if (score >= 270 ) return "A0";
		else if (score >= 255 ) return "B+";
		else if (score >= 240 ) return "B0";
		else if (score >= 225 ) return "C+";
		else if (score >= 210 ) return "C0";
		else if (score >= 195 ) return "D+";
		else if (score >= 180 ) return "D0";
		else return "F";
		
	}
	
	//출석관리 탭 'WP' 내역 가져오기
	public List<ProfessorDashboardVO> attendStudentList(Integer memberNumber) {
		List<ProfessorDashboardVO> result = professorDashboardRepository.attendStudentList(memberNumber);
		return result; 
	}
	
	//출석관리 출석 증빙서류 처리(출석처리 및 반려)
	public String attendAccept(Integer attendId, String attendAccept) {
		String result =professorDashboardRepository.attendAccept(attendId,attendAccept);
		return result;
	}
	
	//지도학생 목록 리스트
	public List<ProfessorDashboardVO> mentorStuList(Integer memberNumber) {
		List<ProfessorDashboardVO> result = professorDashboardRepository.mentorStuList(memberNumber);
		return result;
	}
	
	//지도학생 목록 총점리스트
	public List<ProfessorDashboardVO> enrollGradeList(Integer memberNumber) {
		List<ProfessorDashboardVO> result = professorDashboardRepository.enrollGradeList(memberNumber);
		return result;
	}
	


}
