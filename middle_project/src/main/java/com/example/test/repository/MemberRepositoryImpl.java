package com.example.test.repository;

import java.util.HashMap;
import java.util.Map;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.test.domain.TestMemberVO;

@Repository
public class MemberRepositoryImpl implements MemberRepository {

    private static final String NAMESPACE = "mappers.testMapper.MemberMapper.";

    @Autowired
    private SqlSessionTemplate sqlSession;

    @Override
    public TestMemberVO findByMemberId(String memberId) {
        return sqlSession.selectOne(NAMESPACE + "findByMemberId", memberId);
    }

    @Override
    public TestMemberVO findByMemberNumber(Long memberNumber) {
        return sqlSession.selectOne(NAMESPACE + "findByMemberNumber", memberNumber);
    }

    @Override
    public TestMemberVO findByMemberEmail(String memberEmail) {
        return sqlSession.selectOne(NAMESPACE + "findByMemberEmail", memberEmail);
    }

    @Override
    public TestMemberVO findBySnsId(Long snsId) {
        return sqlSession.selectOne(NAMESPACE + "findBySnsId", snsId);
    }

    @Override
    public void save(TestMemberVO member) {
        sqlSession.insert(NAMESPACE + "save", member);
    }

    @Override
    public void updateNewMemberInfo(TestMemberVO member) {
        sqlSession.update(NAMESPACE + "updateNewMemberInfo", member);
    }

    @Override
    public void updateLoginInfo(TestMemberVO member) {
        sqlSession.update(NAMESPACE + "updateLoginInfo", member);
    }

    @Override
    public void updateSnsInfo(TestMemberVO member) {
        sqlSession.update(NAMESPACE + "updateSnsInfo", member);
    }

    @Override
    public void updateSnsId(Long memberNumber, Long snsId) {
        Map<String, Object> param = new HashMap<>();
        param.put("memberNumber", memberNumber);
        param.put("snsId", snsId);
        sqlSession.update(NAMESPACE + "updateSnsId", param);
    }

    @Override
    public void update(TestMemberVO member) {
        sqlSession.update(NAMESPACE + "update", member);
    }

    @Override
    public void delete(Long memberNumber) {
        sqlSession.delete(NAMESPACE + "delete", memberNumber);
    }
}
