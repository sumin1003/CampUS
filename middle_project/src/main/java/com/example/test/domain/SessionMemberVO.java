package com.example.test.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SessionMemberVO {

	private Long member_number;
	private String member_role;
}
