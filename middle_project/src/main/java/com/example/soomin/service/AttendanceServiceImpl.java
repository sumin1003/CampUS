package com.example.soomin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.soomin.domain.AttendanceFileVO;
import com.example.soomin.domain.AttendanceVO;
import com.example.soomin.repository.AttendanceFileRepository;
import com.example.soomin.repository.AttendanceRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AttendanceServiceImpl implements AttendanceService{

	@Autowired
	private AttendanceRepository attendanceRepository;
	
	@Autowired
	private AttendanceFileRepository attendanceFileRepository;
	
	public List<AttendanceVO> AttendanceList(Integer member_number){
		return attendanceRepository.AttendanceList(member_number);
	}
	
	public List<AttendanceVO> AttendanceDetailList(Integer member_number) {
		return attendanceRepository.AttendanceDetailList(member_number);
	}
	
	public Integer AttendanceTotalDays(Integer member_number) {
		return attendanceRepository.AttendanceTotalDays(member_number);
	}
	public Integer AttendanceTotal(Integer member_number) {
		return attendanceRepository.AttendanceTotal(member_number);
	}
	
	@Transactional
	public void insertAttendaceReason(AttendanceFileVO fvo) {
		//attend_accept 상태 w변경
		attendanceRepository.updateAttendanceAccept(fvo);
		//지각/결석 추가
		//attendanceRepository.insertAttendaceReason(vo);
		
		if(fvo.getAttendFileMD5() != null) { //파일이 들어오면
			//fvo.setAttendFileId(vo.getAttendId());
			//먼저 출석 사유의 ID(vo.getAttendId())를 파일 정보에 넣어 연결
			attendanceFileRepository.insertFile(fvo);
			//연결된 파일 정보를 파일 테이블에 저장
		}
		
	}
}
