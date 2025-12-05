package com.example.test.service;

import java.util.List;

import com.example.test.domain.AttendanceFileVO;
import com.example.test.domain.AttendanceVO;

public interface AttendanceService {

	public List<AttendanceVO> AttendanceList(long member_number);
	public List<AttendanceVO> AttendanceDetailList(long member_number);
	public Integer AttendanceTotalDays(long member_number);
	public Integer AttendanceTotal(long member_number);
	public void insertAttendaceReason(AttendanceFileVO fvo);
}
