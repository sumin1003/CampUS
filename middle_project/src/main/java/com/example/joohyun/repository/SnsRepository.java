package com.example.joohyun.repository;

import com.example.joohyun.domain.SnsVO;

public interface SnsRepository {

    /**
     * SNS 타입과 SNS 고유 ID로 사용자 조회
     */

    SnsVO findBySnsTypeAndSnsUserId(String snsType, String snsUserId);
    /**
     * SNS ID로 조회
     */
    SnsVO findById(Integer snsId);

    /**
     * 새로운 SNS 사용자 등록
     */
    void save(SnsVO sns);

    /**
     * SNS 토큰 정보 업데이트
     */
    void updateToken(SnsVO sns);

    /**
     * 로그아웃 시 토큰 삭제
     */
    
    void deleteToken(String snsType, String snsUserId);

    /**
     * SNS 계정 삭제
     */
    
    void delete(String snsType, String snsUserId);
}