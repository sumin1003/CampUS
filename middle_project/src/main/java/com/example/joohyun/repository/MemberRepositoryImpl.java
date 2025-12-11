package com.example.joohyun.repository;

import java.util.HashMap;
import java.util.Map;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.joohyun.domain.MemberVO;

@Repository
public class MemberRepositoryImpl implements MemberRepository {

    private static final String NAMESPACE = "mappers.joohyunMapper.MemberMapper.";

    @Autowired
    private SqlSessionTemplate sqlSession;

    @Override
    public MemberVO findByMemberId(String memberId) {
        return sqlSession.selectOne(NAMESPACE + "findByMemberId", memberId);
    }

    @Override
    public MemberVO findByMemberNumber(Integer memberNumber) {
        return sqlSession.selectOne(NAMESPACE + "findByMemberNumber", memberNumber);
    }

    @Override
    public MemberVO findByMemberEmail(String memberEmail) {
        return sqlSession.selectOne(NAMESPACE + "findByMemberEmail", memberEmail);
    }

    @Override
    public MemberVO findBySnsId(Integer snsId) {
        return sqlSession.selectOne(NAMESPACE + "findBySnsId", snsId);
    }

    @Override
    public void save(MemberVO member) {
        sqlSession.insert(NAMESPACE + "save", member);
    }

    @Override
    public void updateNewMemberInfo(MemberVO member) {
        sqlSession.update(NAMESPACE + "updateNewMemberInfo", member);
    }

    @Override
    public void updateLoginInfo(MemberVO member) {
        sqlSession.update(NAMESPACE + "updateLoginInfo", member);
    }
    
    @Override
    public void updatePassword(MemberVO member) {
    	sqlSession.update(NAMESPACE + "updatePassword", member);
    }

    @Override
    public void updateSnsInfo(MemberVO member) {
        sqlSession.update(NAMESPACE + "updateSnsInfo", member);
    }

    @Override
    public void updateSnsId(Integer memberNumber, Integer snsId) {
        Map<String, Object> param = new HashMap<>();
        param.put("memberNumber", memberNumber);
        param.put("snsId", snsId);
        sqlSession.update(NAMESPACE + "updateSnsId", param);
    }

    @Override
    public void update(MemberVO member) {
        sqlSession.update(NAMESPACE + "update", member);
    }

    @Override
    public void delete(Integer memberNumber) {
        sqlSession.delete(NAMESPACE + "delete", memberNumber);
    }
    
    // ⭐ 회원 탈퇴 (소프트 삭제)
    @Override
    public void withdrawMember(Integer memberNumber) {
        sqlSession.update(NAMESPACE + "withdrawMember", memberNumber);
    }
    
    // ⭐ 멘토-멘티 관계 해제
    @Override
    public void clearMentorRelations(Integer memberNumber) {
        sqlSession.update(NAMESPACE + "clearMentorRelations", memberNumber);
    }
    
    // 회원 탈퇴시 작성한 모든 게시글 삭제 
    public void deletePostsByMemberNumber(Integer memberNumber) {
    	sqlSession.delete(NAMESPACE + "deletePostsByMemberNumber", memberNumber);
    }
    // 회원 탈퇴시 작성한 모든 댓글 삭제
    public void deleteCommentsByMemberNumber(Integer memberNumber) {
    	sqlSession.delete(NAMESPACE + "deleteCommentsByMemberNumber", memberNumber);
    }
}