package com.example.joohyun.repository;

import java.util.HashMap;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.joohyun.domain.SnsVO;

@Repository
public class SnsRepositoryImpl implements SnsRepository {
	
	private static final String NAMESPACE = "mappers.joohyunMapper.SnsMapper.";

    @Autowired
    private SqlSessionTemplate sess;

    @Override
    public SnsVO findBySnsTypeAndSnsUserId(String snsType, String snsUserId) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("snsType", snsType);
        param.put("snsUserId", snsUserId);
        return sess.selectOne(NAMESPACE + "findBySnsTypeAndSnsUserId", param);
    }

    @Override
    public SnsVO findById(Integer snsId) {
        return sess.selectOne(NAMESPACE + "findById", snsId);
    }

    @Override
    public void save(SnsVO sns) {
        sess.insert(NAMESPACE + "save", sns);
    }

    @Override
    public void updateToken(SnsVO sns) {
        sess.update(NAMESPACE + "updateToken", sns);
    }

    @Override
    public void deleteToken(String snsType, String snsUserId) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("snsType", snsType);
        param.put("snsUserId", snsUserId);
        sess.delete(NAMESPACE + "deleteToken", param);
    }

    @Override
    public void delete(String snsType, String snsUserId) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("snsType", snsType);
        param.put("snsUserId", snsUserId);
        sess.delete(NAMESPACE + "delete", param);
    }
}
