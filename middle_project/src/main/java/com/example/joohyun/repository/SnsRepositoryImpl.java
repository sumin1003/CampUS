package com.example.joohyun.repository;

import java.util.HashMap;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.joohyun.domain.SnsVO;

@Repository
public class SnsRepositoryImpl implements SnsRepository {

    @Autowired
    private SqlSessionTemplate sess;

    @Override
    public SnsVO findBySnsTypeAndSnsUserId(String snsType, String snsUserId) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("snsType", snsType);
        param.put("snsUserId", snsUserId);
        return sess.selectOne("mappers.joohyunMapper.SnsMapper.findBySnsTypeAndSnsUserId", param);
    }

    @Override
    public SnsVO findById(Integer snsId) {
        return sess.selectOne("mappers.joohyunMapper.SnsMapper.findById", snsId);
    }

    @Override
    public void save(SnsVO sns) {
        sess.insert("mappers.joohyunMapper.SnsMapper.save", sns);
    }

    @Override
    public void updateToken(SnsVO sns) {
        sess.update("mappers.joohyunMapper.SnsMapper.updateToken", sns);
    }

    @Override
    public void deleteToken(String snsType, String snsUserId) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("snsType", snsType);
        param.put("snsUserId", snsUserId);
        sess.delete("mappers.joohyunMapper.SnsMapper.deleteToken", param);
    }

    @Override
    public void delete(String snsType, String snsUserId) {
        HashMap<String, Object> param = new HashMap<>();
        param.put("snsType", snsType);
        param.put("snsUserId", snsUserId);
        sess.delete("mappers.joohyunMapper.SnsMapper.delete", param);
    }
}
