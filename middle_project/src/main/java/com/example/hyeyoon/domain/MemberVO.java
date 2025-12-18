package com.example.hyeyoon.domain;

import lombok.Data;


@Data
public class MemberVO {
	
	private int member_number;			// 회원 id (교수번호, 학번, 관리자id)
	private int sns_id;					// sns 연동 로그인 id
	private String member_id;			// 회원 id (교수번호, 학번, 관리자id)
	private String member_email;		// 회원 email
	private String member_phone;		// 회원 전번
	private String member_password;		// 회원 비번
	private String major_id;			// 학과 (학생, 교수)
	private String member_condition;	// 재학상태 (학생)
	private String member_ay;			// 입학년도 (학생)
	private int member_credit;			// 이수학점 (학생)
	private String member_mentor;		// 담당교수 (학생)
	private String member_role;			// 권한 (학생, 교수, 관리자)
	private String member_name;			// 회원 이름
	
}
