package com.example.test.repository;

import com.example.test.domain.SnsVO;

public interface SnsRepository {

    SnsVO findBySnsTypeAndSnsUserId(String snsType, String snsUserId);

    SnsVO findById(Long snsId);

    void save(SnsVO sns);

    void updateToken(SnsVO sns);

    void deleteToken(String snsType, String snsUserId);

    void delete(String snsType, String snsUserId);
}
