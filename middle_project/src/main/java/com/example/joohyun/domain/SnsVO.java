package com.example.joohyun.domain;

import java.sql.Timestamp;

import lombok.Data;

@Data
public class SnsVO {
    private Integer sns_id;              // SNS ID (시퀀스)
    private String sns_type;          // SNS 타입 (KAKAO/NAVER/GOOGLE)
    private String sns_user_id;        // SNS 고유 ID
    private String sns_email;         // 이메일
    private String access_token;      // 액세스 토큰
    private String refresh_token;     // 리프레시 토큰
    private Timestamp token_expiry;   // 토큰 만료시간
    private Timestamp created_at;     // 생성일시
    private Timestamp updated_at;     // 수정일시 
}
