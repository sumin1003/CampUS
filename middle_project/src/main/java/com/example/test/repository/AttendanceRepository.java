package com.example.test.repository;

import java.util.List;

import com.example.test.domain.AttendanceFileVO;
import com.example.test.domain.AttendanceVO;

public interface AttendanceRepository {
	
	public List<AttendanceVO> AttendanceList(long member_number);
	public List<AttendanceVO> AttendanceDetailList(long member_number);
	public Integer AttendanceTotalDays(long member_number);
	public Integer AttendanceTotal(long member_number);
	public void updateAttendanceAccept(AttendanceFileVO fvo) ;

}
