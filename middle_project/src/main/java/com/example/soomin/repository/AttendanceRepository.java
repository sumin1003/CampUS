package com.example.soomin.repository;

import java.util.List;

import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.domain.AttendanceVO;

public interface AttendanceRepository {
	
	public List<AttendanceVO> AttendanceList(Integer member_number);
	public List<AttendanceVO> AttendanceDetailList(Integer member_number);
	public Integer AttendanceTotalDays(Integer member_number);
	public Integer AttendanceTotal(Integer member_number);
	public void updateAttendanceAccept(AttendanceFileVO fvo);

}
