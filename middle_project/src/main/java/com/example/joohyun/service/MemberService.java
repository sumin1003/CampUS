package com.example.joohyun.service;

import java.util.List;
import java.util.Map;

import com.example.joohyun.domain.MemberVO;

public interface MemberService {

    // 1. 회원 정보 조회 및 중복 확인
    boolean isMemberIdAvailable(String memberId);
    boolean isEmailDuplicate(String email);
    boolean isMemberCodeAlreadyExists(Integer memberNumber);
    MemberVO getMemberByMemberNumber(Integer memberNumber);

    // 2. 회원 등록
    boolean registerMember(MemberVO member);
    boolean createFacultyAccount(MemberVO memberData, String initialPassword);

    // 3. 자체 로그인 (Spring Security 사용 시 불필요)
    MemberVO login(String memberId, String rawPassword);
    
    // 4. 회원정보 수정
    void updateLoginInfo(MemberVO member);
    
    // 5. 비밀번호 변경
    void updatePassword(MemberVO member, String newPassword);
    
    // 6. ⭐ 회원 탈퇴
    void withdrawMember(Integer memberNumber);
    
    // 7. 내가 쓴 게시글 목록 조회
    List<Map<String, Object>> getMyposts(Integer memberNumber);
    
    // 8. 내가 쓴 게시글 단일 삭제
    void deletePostById(Integer postId);
    
    // 9. 내가 쓴 게시글 다중 삭제
    void deleteSelectedPosts(List<Integer> postId);
    
    // 10. 내가 쓴 댓글 목록 조회
    List<Map<String, Object>> getMyComments(Integer memberNumber);   
    
    // 11. 내가 쓴 댓글 단일 삭제
    void deleteCommentById(Integer commentsId);
    
    // 12. 내가 쓴 댓글 다중 삭제
    void deleteSelectedComments(List<Integer> commentsId);
    
}