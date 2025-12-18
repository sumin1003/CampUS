package com.example.joohyun.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.hyeyoon.repository.FriendsRepository;
import com.example.hyeyoon.service.ChatMessageService;
import com.example.joohyun.domain.CommentsVO;
import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.domain.PostVO;
import com.example.joohyun.domain.SnsVO;
import com.example.joohyun.repository.MemberRepository;
import com.example.joohyun.repository.SnsRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

	@Autowired
	private MemberRepository memberRepository;
	
	@Autowired
	private FriendsRepository friendsRepository;
	
	@Autowired
	private SnsRepository snsRepository;
	
	@Autowired
	private ChatMessageService chatMessageService;

	@Autowired
	private PasswordEncoder passwordEncoder;

    @Override
    public boolean isMemberIdAvailable(String memberId) {
        return memberRepository.findByMemberId(memberId) == null;
    }

    @Override
    public boolean isEmailDuplicate(String email) {
        return memberRepository.findByMemberEmail(email) != null;
    }

    @Override
    public boolean isMemberCodeAlreadyExists(Integer memberNumber) {
        return memberRepository.findByMemberNumber(memberNumber) != null;
    }

    @Override
    public MemberVO getMemberByMemberNumber(Integer memberNumber) {
        return memberRepository.findByMemberNumber(memberNumber);
    }

    @Override
    @Transactional
    public boolean registerMember(MemberVO member) {
        try {
            if (isMemberCodeAlreadyExists(member.getMember_number()) || isEmailDuplicate(member.getMember_email())) {
                return false;
            }

            String encryptedPassword = passwordEncoder.encode(member.getMember_password());
            member.setMember_password(encryptedPassword);

            memberRepository.save(member);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    @Transactional
    public boolean createFacultyAccount(MemberVO memberData, String initialPassword) {
        try {
            if (isMemberCodeAlreadyExists(memberData.getMember_number())) return false;
            memberData.setMember_password(passwordEncoder.encode(initialPassword));
            memberRepository.save(memberData);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public MemberVO login(String memberId, String rawPassword) {
        MemberVO member = memberRepository.findByMemberEmail(memberId);
        if (member != null && passwordEncoder.matches(rawPassword, member.getMember_password())) {
            return member;
        }
        return null;
    }
    
    @Override
    @Transactional
    public void updateLoginInfo(MemberVO member) {
        MemberVO existingMember = memberRepository.findByMemberNumber(member.getMember_number());
        log.info("회원정보 수정 할 회원 : " + existingMember.toString());
        
        if (existingMember != null) {
            existingMember.setMember_email(member.getMember_email());
            existingMember.setMember_phone(member.getMember_phone());
            memberRepository.updateLoginInfo(existingMember);
        }
        log.info("회원정보 수정 완료");
    }
    
    @Override
    @Transactional
    public void updatePassword(MemberVO member, String newPassword) {
        MemberVO existingMember = memberRepository.findByMemberNumber(member.getMember_number());
        log.info("회원정보 수정 할 회원 : " + existingMember.toString());
        
        if (existingMember != null) {
            existingMember.setMember_password(passwordEncoder.encode(newPassword));
            memberRepository.updatePassword(existingMember);
        }
        log.info("비밀번호 변경 완료");
    }
    
    /**
     * ⭐ 회원 탈퇴 처리
     * 1. 멘토-멘티 관계 해제
     * 2. 친구 관계 처리 (채팅방 비활성화 또는 삭제)
     * 3. MongoDB 채팅 메시지 삭제
     * 4. SNS 연동 해제
     * 5. 회원 정보 소프트 삭제 (개인정보 마스킹)
     */
    @Override
    @Transactional
    public void withdrawMember(Integer memberNumber) {
        log.info("=== 회원 탈퇴 시작: {} ===", memberNumber);
        
        try {
            // 1. 회원 정보 조회
            MemberVO member = memberRepository.findByMemberNumber(memberNumber);
            if (member == null) {
                throw new RuntimeException("회원 정보를 찾을 수 없습니다: " + memberNumber);
            }
            
            // 2. 멘토-멘티 관계 해제 (이 회원이 멘토인 경우)
            log.info("멘토-멘티 관계 해제 중...");
            memberRepository.clearMentorRelations(memberNumber);
            
            // 3. 친구 관계 및 채팅 처리
            log.info("친구 관계 및 채팅 메시지 삭제 중...");
            
            // 3-1. 해당 회원이 포함된 모든 roomId 조회
            List<String> roomIds = friendsRepository.getAllRoomIdsByMember(memberNumber);
            log.info("삭제할 채팅방 수: {}", roomIds.size());
            
            // 3-2. MongoDB에서 채팅 메시지 삭제
            for (String roomId : roomIds) {
                try {
                    chatMessageService.deleteMessagesByRoomId(roomId);
                    log.info("채팅방 {} 메시지 삭제 완료", roomId);
                } catch (Exception e) {
                    log.error("채팅방 {} 메시지 삭제 실패: {}", roomId, e.getMessage());
                }
            }
            
            // 3-3. 친구 관계 삭제 (또는 비활성화)
            // 옵션 A: 완전 삭제
            int deletedFriends = friendsRepository.deleteAllFriendships(memberNumber);
            log.info("친구 관계 {}건 삭제 완료", deletedFriends);
            
            // 옵션 B: 비활성화만 (선택)
            // int deactivatedFriends = friendsRepository.deactivateAllFriendships(memberNumber);
            // log.info("친구 관계 {}건 비활성화 완료", deactivatedFriends);
            
            // 4. SNS 연동 해제
            if (member.getSns_id() != null) {
                log.info("SNS 연동 해제 중...");
                try {
                    SnsVO sns = snsRepository.findById(member.getSns_id());
                    if (sns != null) {
                    	
                    	// 1) 먼저 MEMBER에서 SNS_ID = NULL 로 FK 해제
                    	memberRepository.updateSnsId(memberNumber,null);
                    	
                    	// 2) 그 다음 SNS 테이블에서 삭제
                        snsRepository.delete(sns.getSns_type(), sns.getSns_user_id());
                        log.info("SNS 정보 삭제 완료");
                    }
                } catch (Exception e) {
                    log.error("SNS 정보 삭제 실패: {}", e.getMessage());
                }
            }
            
            // ⭐ 5. 게시글 삭제 (POST & POST_FILE & COMMENTS CASCADE)
            log.info("게시글 삭제 중...");
            memberRepository.deletePostsByMemberNumber(memberNumber);
            log.info("게시글 삭제 완료");
            
            // 6. 댓글 삭제
            memberRepository.deleteCommentsByMemberNumber(memberNumber);
            
            // 7. 회원 정보 소프트 삭제 (개인정보 마스킹)
            log.info("회원 정보 소프트 삭제 중...");
            memberRepository.withdrawMember(memberNumber);
            
            log.info("=== 회원 탈퇴 완료: {} ===", memberNumber);
            
        } catch (Exception e) {
            log.error("회원 탈퇴 처리 중 오류 발생: {}", e.getMessage(), e);
            throw new RuntimeException("회원 탈퇴 처리 중 오류가 발생했습니다.", e);
        }
    }
        
    // ========================================
    // ⭐ 내 활동 조회 관련 메서드 구현
    // ========================================
    
    // 내가 쓴 게시글 목록 조회
    @Override
    public List<Map<String, Object>> getMyposts(Integer memberNumber){
    	log.info("회원 {} 의 게시글 목록 조회 시작", memberNumber);
    	
    	List<Map<String, Object>> posts = memberRepository.getMyPosts(memberNumber);
    	
    	log.info("회원 {} 의 게시글 {}건 조회 완료", memberNumber, posts.size());
    	
    	return posts;

    }
    
    // 내가 쓴 게시글 단일 삭제
    @Override
    public void deletePostById(Integer postId) {
    	log.info("회원 {} 의 게시글 단일 삭제", postId);
    	
    	PostVO post = memberRepository.findPostById(postId);
    	
    	if (post == null) {
    		throw new IllegalArgumentException("존재하지 않는 게시글입니다:" + postId);
    	}
    	memberRepository.deletePostById(postId);
    }
    
    // 내가 쓴 게시글 다중 삭제
    @Override
    public void deleteSelectedPosts(List<Integer> postIdList) {
        log.info("게시글 다중 삭제 요청: {}", postIdList);

        if (postIdList == null || postIdList.isEmpty()) {
            throw new IllegalArgumentException("삭제할 게시글이 없습니다.");
        }

        memberRepository.deleteSelectedPosts(postIdList);
    }
    
    // 내가 쓴 댓글 목록 조회
    @Override
    public List<Map<String, Object>> getMyComments(Integer memberNumber) {
        return memberRepository.getMyComments(memberNumber);
    }
    
    // 내가 쓴 댓글 단일 삭제
    @Override
    public void deleteCommentById(Integer commentsId) {
        log.info("댓글 단일 삭제 요청: {}", commentsId);

        CommentsVO comment = memberRepository.findCommentById(commentsId);
        if (comment == null) {
            throw new IllegalArgumentException("존재하지 않는 댓글입니다: " + commentsId);
        }

        memberRepository.deleteCommentById(commentsId);
    }
    
    // 내가 쓴 댓글 다중 삭제
    @Override
    public void deleteSelectedComments(List<Integer> commentsIdList) {
        log.info("댓글 다중 삭제 요청: {}", commentsIdList);

        if (commentsIdList == null || commentsIdList.isEmpty()) {
            throw new IllegalArgumentException("삭제할 댓글이 없습니다.");
        }

        memberRepository.deleteSelectedComments(commentsIdList);
    }

}