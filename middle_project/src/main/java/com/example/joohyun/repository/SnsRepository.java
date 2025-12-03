package com.example.joohyun.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.joohyun.domain.SnsVO;

@Mapper
public interface SnsRepository {

    /**
     * SNS 타입과 SNS 고유 ID로 사용자 조회
     */
    SnsVO findBySnsTypeAndSnsUserId(@Param("snsType") String snsType, 
                                   @Param("snsUserId") String snsUserId);

    /**
     * SNS ID로 조회
     */
    SnsVO findById(Long snsId);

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
    void deleteToken(@Param("snsType") String snsType, 
                     @Param("snsUserId") String snsUserId);

    /**
     * SNS 계정 삭제
     */
    void delete(@Param("snsType") String snsType, 
                @Param("snsUserId") String snsUserId);
}