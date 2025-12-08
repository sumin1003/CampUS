package com.example.joohyun.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.SnsVO;
import com.example.joohyun.repository.MemberRepository;
import com.example.joohyun.repository.SnsRepository;

/**
 * SNS 연동 서비스 구현체
 * ✅ 수정: member_id 대신 member_number로 인증하도록 변경
 */
@Service
public class SnsLinkServiceImpl implements SnsLinkService {

	private MemberRepository memberRepository;
	private SnsRepository snsRepository;
	private PasswordEncoder passwordEncoder;

	@Autowired
	public void setMemberRepository(MemberRepository memberRepository) {
		this.memberRepository = memberRepository;
	}

	@Autowired
	public void setSnsRepository(SnsRepository snsRepository) {
		this.snsRepository = snsRepository;
	}

	@Autowired
	public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
		this.passwordEncoder = passwordEncoder;
	}

	/**
	 * SNS 사용자 ID로 기존 연동된 계정 찾기 (로그인 시 사용)
	 */
	@Override
	public MemberVO findMemberBySnsUser(String snsType, String snsUserId) {
		System.out.println("=== SNS 연동 계정 조회 ===");
		System.out.println("SNS 타입: " + snsType);
		System.out.println("SNS 사용자 ID: " + snsUserId);
		
		// 1. SNS 테이블에서 조회
		SnsVO sns = snsRepository.findBySnsTypeAndSnsUserId(snsType, snsUserId);
		
		if (sns == null) {
			System.out.println("❌ SNS 정보가 없습니다");
			return null;
		}
		
		// 2. SNS_ID로 Member 조회
		MemberVO member = memberRepository.findBySnsId(sns.getSns_id());
		
		if (member != null) {
			System.out.println("✅ 연동된 계정 발견: " + member.getMember_id());
		} else {
			System.out.println("ℹ️ SNS 정보는 있지만 아직 회원과 연동 안됨. (비정상 상태일 수 있음)");
		}
		
		return member;
	}

	/**
	 * ✅ 수정: 일반 로그인 계정에 SNS 연동 (본인 인증 필수)
	 * - member_number/비밀번호로 본인 인증 후, SNS_ID를 회원 정보에 업데이트합니다.
	 * 
	 * @param memberNumber 회원 번호 (학번/교수코드/관리자코드) - Integer 타입
	 * @param password 비밀번호 (본인 인증용)
	 * @param snsId SNS 테이블 PK
	 * @return 연동 성공 여부
	 */
	@Override
	@Transactional
	public boolean linkSnsToExistingAccount(Integer memberNumber, String password, Integer snsId) {
		System.out.println("=== 기존 계정에 SNS 연동 시작 ===");
		System.out.println("회원 번호 (Member Number): " + memberNumber);
		System.out.println("연동할 SNS_ID: " + snsId);
		
		// 1. ✅ member_number(Integer)로 회원 조회
		MemberVO member = memberRepository.findByMemberNumber(memberNumber); 
		
		if (member == null) {
			System.out.println("❌ 존재하지 않는 회원번호입니다");
			return false;
		}
		
		// 2. 비밀번호 검증 (본인 인증)
		if (member.getMember_password() == null || 
			!passwordEncoder.matches(password, member.getMember_password())) {
			System.out.println("❌ 비밀번호가 일치하지 않습니다");
			return false;
		}
		
		// 3. 이미 다른 SNS가 연동되어 있는지 확인
		if (member.getSns_id() != null) {
			System.out.println("❌ 이미 다른 SNS가 연동되어 있습니다: " + member.getSns_id());
			return false; 
		}
		
		// 4. SNS_ID 업데이트
		member.setSns_id(snsId);
		memberRepository.updateSnsId(member.getMember_number(), snsId); 
		
		System.out.println("✅ SNS 연동 완료");
		return true;
	}

	/**
	 * ✅ 수정: 회원 번호(Integer)로 회원 조회
	 * - 컨트롤러에서 연동 성공 후 회원 정보를 다시 가져올 때 사용합니다.
	 * 
	 * @param memberNumber 회원 번호 (학번/교수코드/관리자코드) - Integer
	 * @return Member 객체
	 */
	@Override
	public MemberVO findMemberByMemberNumber(Integer memberNumber) {
		System.out.println("=== Member Number로 회원 정보 조회 ===");
		return memberRepository.findByMemberNumber(memberNumber);
	}


	/**
	 * SNS 연동 해제
	 * @param memberNumber 회원 PK (Integer)
	 */
	@Override
	@Transactional
	public boolean unlinkSns(Integer memberNumber) {
		System.out.println("=== SNS 연동 해제 ===");
		System.out.println("회원번호 (PK): " + memberNumber);

		MemberVO member = memberRepository.findByMemberNumber(memberNumber);
		
		if (member == null) {
			System.out.println("❌ 존재하지 않는 회원입니다");
			return false;
		}
		
		if (member.getSns_id() == null) {
			System.out.println("ℹ️ 연동된 SNS가 없습니다");
			return false;
		}
		
		// 모든 회원이 ID/PW를 가진다는 전제 하에 안전 장치로 남겨둡니다.
		if (member.getMember_id() == null || member.getMember_password() == null) {
			System.out.println("❌ 일반 로그인 정보가 없어 SNS 연동을 해제할 수 없습니다");
			return false;
		}
		
		// SNS_ID NULL로 변경
		memberRepository.updateSnsId(member.getMember_number(), null);
		
		System.out.println("✅ SNS 연동 해제 완료");
		return true;
	}
}