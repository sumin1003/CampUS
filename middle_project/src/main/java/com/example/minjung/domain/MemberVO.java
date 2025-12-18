package com.example.minjung.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberVO {
	
		private Integer member_number;
		private Integer sns_id; 
		private String  member_id; 
		private String  member_email; 
		private String  member_phone; 
		private String  member_password; 
		private String  major_id; 
		private String  member_condition; 
		private String  member_ay; 
		private Integer member_credit;
		private String  member_mentor;
		private String  member_role;
	
}
