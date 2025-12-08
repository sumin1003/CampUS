package com.example.joohyun.service;

import java.util.Map;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SnsVO;

public interface SignupService {
	
	boolean isIdDuplicate(String memberId);

    /**
     * 학번과 이름으로 학생 정보가 학적 DB에 존재하는지 확인
     * @param memberNumber 학번 (member_number)
     * @param memberName 이름 (member_name)
     * @return 일치 여부
     */
    boolean verifyStudentExists(Integer memberNumber, String memberName);

    /**
     * 회원번호(학번/교수코드)가 DB에 존재하며 이미 회원가입이 완료(로그인 정보 설정)되었는지 확인
     * @param memberNumber 학번/교수코드
     * @return 비밀번호가 설정되어 있으면 true
     */
    boolean isAlreadyRegistered(Integer memberNumber);
    
    /**
     * 이메일(로그인 아이디) 중복 확인
     * @param email 사용자 이메일 (member_email)
     * @return 중복이면 true
     */
    boolean isEmailDuplicate(String email);

    /**
     * 학번/교수코드로 Member 조회 (선 인증용)
     * @param memberNumber 학번/교수코드
     */
    MemberVO getMemberByMemberNumber(Integer memberNumber);

    /**
     * 최종 회원가입 처리: Member에 로그인 정보 및 기타 정보 설정 및 DB 업데이트
     * @param member 사용자 입력 정보가 담긴 Member DTO
     */
    void registerNewMember(MemberVO member);

    /**
     * SNS 회원가입: SNS_ID 연결 및 이메일 UPDATE (기존 SNS 로직 유지)
     */
    void registerWithSns(Integer memberNumber, Integer snsId, String email);
    
    /**
     * SNS 테이블에 임시 레코드 저장 (기존 SNS 로직 유지)
     */
    SnsVO saveSnsTemporary(String snsType, String snsUserId, String email, Map<String, Object> attributes);
}