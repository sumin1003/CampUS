package com.example.test.repository;

import java.util.HashMap;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.test.domain.SnsVO;

@Repository
public class SnsRepositoryImpl implements SnsRepository {

    @Autowired
    private SqlSessionTemplate sess;

    @Override
    public SnsVO findBySnsTypeAndSnsUserId(String snsType, String snsUserId) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("snsType", snsType);
        param.put("snsUserId", snsUserId);
        return sess.selectOne("mappers.testMapper.SnsMapper.findBySnsTypeAndSnsUserId", param);
    }

    @Override
    public SnsVO findById(Long snsId) {
        return sess.selectOne("mappers.testMapper.SnsMapper.findById", snsId);
    }

    @Override
    public void save(SnsVO sns) {
        sess.insert("mappers.testMapper.SnsMapper.save", sns);
    }

    @Override
    public void updateToken(SnsVO sns) {
        sess.update("mappers.testMapper.SnsMapper.updateToken", sns);
    }

    @Override
    public void deleteToken(String snsType, String snsUserId) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("snsType", snsType);
        param.put("snsUserId", snsUserId);
        sess.delete("mappers.testMapper.SnsMapper.deleteToken", param);
    }

    @Override
    public void delete(String snsType, String snsUserId) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("snsType", snsType);
        param.put("snsUserId", snsUserId);
        sess.delete("mappers.testMapper.SnsMapper.delete", param);
    }
}
