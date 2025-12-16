package com.example.minwoong.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.minwoong.repository.MinwoongCoursesRepository;
import com.example.minwoong.repository.MinwoongDashboardRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MinwoongDashboardServiceImpl implements MinwoongDashboardService {

	@Autowired
	private MinwoongDashboardRepository repo;

	@Override
	public List<HashMap> selectEnrollment(HashMap hm) {
		LocalDate today = LocalDate.now();
		DayOfWeek dow = today.getDayOfWeek();
		List<HashMap> eList = repo.selectEnrollment(hm);
		List<HashMap> todayClass = new ArrayList();
		for (HashMap enroll : eList) {
			//log.info((String) enroll.get("COURSE_NAME"));
			String enrollWeek = (String) enroll.get("OPEN_TIME");
			String[] enrollPerDay = enrollWeek.split("/");
			for (int i = 0; i < enrollPerDay.length; i++) {
				String enrollDate = enrollPerDay[i].split(" ")[0];
				DayOfWeek classDayOfWeek = convertDayOfWeek(enrollDate);
				String classTime = enrollPerDay[i].split(" ")[1];
				if (classDayOfWeek == dow) {
					enroll.put("CLASS_TIME", classTime);
					todayClass.add(enroll);
				}
			}
		}
		
		return todayClass;
	}
	
	@Override
	public List<HashMap> selectMostViewedPost() {
		return repo.selectMostViewedPost();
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
