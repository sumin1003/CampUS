package com.example.soomin.service;

import java.util.List;

import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.domain.AttendanceVO;

public interface AttendanceService {

	public List<AttendanceVO> AttendanceList(long member_number);
	public List<AttendanceVO> AttendanceDetailList(long member_number);
	public Integer AttendanceTotalDays(long member_number);
	public Integer AttendanceTotal(long member_number);
	public void insertAttendaceReason(AttendanceVO vo, AttendanceFileVO fvo);
}
