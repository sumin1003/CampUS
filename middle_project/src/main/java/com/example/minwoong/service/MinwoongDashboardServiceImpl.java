package com.example.minwoong.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.minwoong.repository.MinwoongCoursesRepository;
import com.example.minwoong.repository.MinwoongDashboardRepository;
import com.example.minwoong.repository.MinwoongGraduationRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MinwoongDashboardServiceImpl implements MinwoongDashboardService {

	@Autowired
	private MinwoongDashboardRepository dashboardRepo;

	@Autowired
	private MinwoongGraduationRepository graduationRepo;

	@Override
	public List<HashMap> selectEnrollment(HashMap hm) {
		LocalDate today = LocalDate.now();
		DayOfWeek dow = today.getDayOfWeek();
		List<HashMap> eList = dashboardRepo.selectEnrollment(hm);
		List<HashMap> todayClass = new ArrayList();
		
		//학생의 이번학기 수강 List
		for (HashMap enroll : eList) {
			//각 수강 별 수업 시간 가져오기
			String enrollWeek = (String) enroll.get("OPEN_TIME");
			//시간이 주 2회 이상일 때 (월 09:00~12:00/화 12:00~13:00)
			String[] enrollPerDay = enrollWeek.split("/");
			//주 몇 회인지에 따라 for 문 돌리기
			for (int i = 0; i < enrollPerDay.length; i++) {
				//수업 요일 가져오기
				String enrollDate = enrollPerDay[i].split(" ")[0];
				//수업 요일의 system의 요일이랑 일치하는지 확인
				DayOfWeek classDayOfWeek = convertDayOfWeek(enrollDate);
				//수업 시간 09:00~12:00 ~사이 공백 추가
				String classTime = enrollPerDay[i].split(" ")[1];
				String [] classTimeParts = classTime.split("~");
				classTime = classTimeParts[0] + " ~ " + classTimeParts[1];
				//만약에 일치하면 todayClass List에 해당 Enroll 추가
				if (classDayOfWeek == dow) {
					enroll.put("CLASS_TIME", classTime);
					todayClass.add(enroll);
				}
			}
		}
		
		//CLASS_TIME 수업시작 시간 순으로 정렬 (stackOverflow에서 참고)
		//링크 : https://stackoverflow.com/questions/2373009/how-to-sort-list-of-hashmaps
		Collections.sort(todayClass, new Comparator<HashMap>() {
			@Override
			public int compare(HashMap one, HashMap two) {
				String compareOne = one.get("CLASS_TIME").toString();
				String compareTwo = two.get("CLASS_TIME").toString();
				int result = compareOne.compareTo(compareTwo);
				return result;
			}
		});

		return todayClass;
	}

	@Override
	public List<HashMap> selectMostViewedPost() {
		return dashboardRepo.selectMostViewedPost();
	}

	@Override
	public HashMap getStudentMajorCredit(Integer memberNumber) {
		List<HashMap> eList = graduationRepo.getStudentCredit(memberNumber);
		HashMap creditMajorGeneral = new HashMap();
		Integer majorCredit = 0;
		Integer generalCredit = 0;
		
		//학생의 수강 List를 교양/전공 분류 후 학점 추가 
		for (HashMap hm : eList) {
			String majorOrGeneral = hm.get("MAJOR_CORE").toString();
			int creditPerEnroll = Integer.valueOf(hm.get("COURSE_CREDIT").toString());
			if ( "전공".equals(majorOrGeneral) ) {
				majorCredit += creditPerEnroll;
			} else if ( "교양".equals(majorOrGeneral)) {
				generalCredit += creditPerEnroll;
			}
		}

		//ProgressBar CSS의 width %
		Integer generalProgressBar = generalCredit*100/30;
		Integer majorProgressBar = majorCredit*100/100;
		
		//퍼센트가 100%프로 이상일 때 100으로 고정
		if(majorCredit >= 100) {
			majorProgressBar = 100;
		}
		if(generalCredit >= 30) {
			generalProgressBar = 100;
		}
		
		creditMajorGeneral.put("majorCredit", majorCredit);
		creditMajorGeneral.put("generalCredit", generalCredit);
		creditMajorGeneral.put("majorProgressBar", majorCredit);
		creditMajorGeneral.put("generalProgressBar", generalCredit*100/30);

		return creditMajorGeneral;
	}

	private DayOfWeek convertDayOfWeek(String dayOfWeek) {
		switch (dayOfWeek) {
		case "월":
			return DayOfWeek.MONDAY;
		case "화":
			return DayOfWeek.TUESDAY;
		case "수":
			return DayOfWeek.WEDNESDAY;
		case "목":
			return DayOfWeek.THURSDAY;
		case "금":
			return DayOfWeek.FRIDAY;
		case "토":
			return DayOfWeek.SATURDAY;
		case "일":
			return DayOfWeek.SUNDAY;
		default:
			throw new IllegalArgumentException("잘못된 요일 값: " + dayOfWeek);
		}
	}

}
