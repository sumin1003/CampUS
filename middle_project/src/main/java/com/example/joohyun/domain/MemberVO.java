package com.example.joohyun.domain;

import lombok.Data;

@Data
public class MemberVO {
	private Integer member_number;	// 학번,교수코드,관리자코드
	private Integer sns_id;
	private String member_id;	// 로그인시 사용할 학생의 회원번호
	private String member_email;
	private String member_phone;
	private String member_password;
	private String major_id;
	private String member_condition;
	private String member_ay;
	private Integer member_credit;
	private String member_mentor;
	private String member_role;
	private String member_name;
}
