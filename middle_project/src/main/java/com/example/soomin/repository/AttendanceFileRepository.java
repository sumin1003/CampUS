package com.example.soomin.repository;

import java.util.Map;

import com.example.soomin.domain.AttendanceFileVO;

public interface AttendanceFileRepository {
	
	//출석 증빙서류제출 저장
	public void insertFile(AttendanceFileVO fvo);
	
	//출석 증빙서류파일 교수,학사팀 화면 미리보기
	public AttendanceFileVO getAttendFile(Integer attendId);
}
