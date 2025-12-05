package com.example.test.service;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.test.domain.TestMemberVO;
import com.example.test.domain.SnsVO;
import com.example.test.repository.MemberRepository;
import com.example.test.repository.SnsRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SnsLoginService {

    private final SnsRepository snsRepository;
    private final MemberRepository memberRepository;

    /**
     * SNS 테이블에 인증 정보를 저장 또는 갱신하고 Sns 객체 반환
     */
    @Transactional
    public SnsVO getOrCreateSns(String snsType, String snsUserId, String email,
                              String accessToken, String refreshToken) {

        SnsVO sns = snsRepository.findBySnsTypeAndSnsUserId(snsType, snsUserId);

        if (sns == null) {
            sns = new SnsVO();
            sns.setSns_type(snsType);
            sns.setSns_user_id(snsUserId);
            sns.setSns_email(email);
            sns.setAccess_token(accessToken);
            sns.setRefresh_token(refreshToken);
            sns.setToken_expiry(Timestamp.valueOf(LocalDateTime.now().plusHours(2)));

            snsRepository.save(sns);

        } else {
            sns.setAccess_token(accessToken);
            sns.setRefresh_token(refreshToken);
            sns.setToken_expiry(Timestamp.valueOf(LocalDateTime.now().plusHours(2)));

            snsRepository.updateToken(sns);
        }

        return sns;
    }

    /**
     * SNS ID로 회원 조회
     */
    public TestMemberVO getMemberBySnsId(Long snsId) {
        return memberRepository.findBySnsId(snsId);
    }

    /**
     * SNS 토큰 삭제 (로그아웃)
     */
    @Transactional
    public void logout(String snsType, String snsUserId) {
        snsRepository.deleteToken(snsType, snsUserId);
    }

    /**
     * 회원 탈퇴 (SNS 계정 및 회원 삭제)
     */
    @Transactional
    public void withdrawMember(Long memberNumber) {

        TestMemberVO member = memberRepository.findByMemberNumber(memberNumber);

        if (member != null && member.getSns_id() != null) {

            SnsVO sns = snsRepository.findById(member.getSns_id());

            if (sns != null) {
                snsRepository.delete(sns.getSns_type(), sns.getSns_user_id());
            }
        }

        memberRepository.delete(memberNumber);
    }

    /**
     * SNS 정보 조회
     */
    public SnsVO getSnsByTypeAndUserId(String snsType, String snsUserId) {
        return snsRepository.findBySnsTypeAndSnsUserId(snsType, snsUserId);
    }
}
