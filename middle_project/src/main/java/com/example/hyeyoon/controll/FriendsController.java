package com.example.hyeyoon.controll;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.hyeyoon.domain.ChatMessageVO;
import com.example.hyeyoon.service.ChatMessageService;
import com.example.hyeyoon.service.FriendsService;
import com.example.joohyun.domain.MemberVO;
import com.example.joohyun.service.LoginService;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Controller
public class FriendsController {
	
	
	@Autowired
	private FriendsService friendsService;
	
	@Autowired
	private ChatMessageService chatMessageService;
	
	@Autowired
    private LoginService loginService;

	
    private MemberVO getSessionMember(HttpSession session) {
        Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
        if (memberNumber == null) return null;
        return loginService.getMemberByMemberNumber(memberNumber);
    }
	
	
	@GetMapping("getSessionMemberNumber") 
	@ResponseBody
	public int getSessionMemberNumber(HttpSession session) {
		
		// 학생 학번 세션에서 가져오기 (js 사용 용도)
		int result = (int)session.getAttribute("MEMBER_NUMBER");
		
		return result;
		
	}
	
	
	
	@RequestMapping("/chat")
	public String saveSession(HttpSession session, Model m) {
	
		MemberVO member = getSessionMember(session);
		if (member == null) return "redirect:/login";
		
		m.addAttribute("MEMBER_NUMBER", member.getMember_number());
		m.addAttribute("MEMBER_ROLE", member.getMember_role());
		m.addAttribute("SYS_TYPE", session.getAttribute("SNS_TYPE"));
		m.addAttribute("member_name", member.getMember_name());

		return "chat";
		
	}
	
	
	// 학번으로 회원 조회
	@GetMapping("getNameByMemberNumber")
	@ResponseBody
	public HashMap getNameByMemberNumber(String mNum) {
		int member_number = Integer.parseInt(mNum);
		
		HashMap result = friendsService.searchFriends(member_number);
		
		return result;
	}
	
	
	// 채팅방 목록 전체 조회
	@GetMapping("getChattingRoomList")
	@ResponseBody
	public List<HashMap> getChattingRoomList(HttpSession session) {
		int member_number = (int)session.getAttribute("MEMBER_NUMBER");
		
		List<HashMap> result = friendsService.getChattingRoomList(member_number);
		
		return result;
		
	}
	
	
	@GetMapping("getChatMessages") 
	@ResponseBody
	public List<ChatMessageVO> getChatMessages(String roomId) {
		if(roomId == null || roomId.isEmpty()) {
			return List.of();  // roomId 없으면 빈 리스트 반환
		}
		
		return chatMessageService.getChatMessagesByRoomId(roomId);
	}
	
	
	
	@GetMapping("updateFriendsIsExist")
	@ResponseBody
	public int updateFriendsIsExist(String myNumber, String friendNumber) {
		
		int mNum = Integer.parseInt(myNumber);
		int fNum = Integer.parseInt(friendNumber);

		String checkFriendsIsExist = friendsService.checkFriendsIsExist(mNum, fNum);
		// 채팅방이 없을 경우 - 새로 생성
		if(checkFriendsIsExist.equals("N")) {
			int result = friendsService.updateFriendsIsExist(mNum, fNum);
			return result;
		}
		else { // 채팅방이 이미 있을 경우
			return 0;
		}
	}
	
	
	// 친구 목록 조회
	@GetMapping("getFriendsList")
	@ResponseBody
	public List<HashMap> getFriendsList(HttpSession session) {
		
		int member_number = (int)session.getAttribute("MEMBER_NUMBER");
		
		List<HashMap> result = friendsService.getFriendsList(member_number);

		return result;
	}
	
	// 친구 추가 메뉴 - 회원 조회
	@GetMapping("searchFriends")
	@ResponseBody
	public HashMap searchFriends(String searchMemberId, HttpSession session) {
		
		int searchMemberNum = Integer.parseInt(searchMemberId);
		
		HashMap result = friendsService.searchFriends(searchMemberNum);
		
		return result;
		
	}
	
	
	@GetMapping("addFriend")
	@ResponseBody
	public int addFriend(HttpSession session, String myNumber, String friendNumber) {
		
		// params 가져오는 데 오류 발생했을 경우 (둘 중 null 값이 있을 경우)
		if(myNumber == null || friendNumber == null) {
			return 0;
		}
			
		int mNum = Integer.parseInt(myNumber);
		int fNum = Integer.parseInt(friendNumber);
		
		// 본인을 추가한 거면 막기
		if((int)session.getAttribute("MEMBER_NUMBER") == fNum) {
			return 3;
		}
		
		// 서로 친구 관계인지 확인
		int checkFriend = friendsService.checkFriend(mNum, fNum);
		
		// 친구관계가 아닐 경우 친구 추가 가능(insert 후 1 리턴)
		if(checkFriend == 0) {
			int result = friendsService.addFriend(mNum, fNum);
			return result;
		}
		else {  // 이미 친구 관계일 경우
			return 2;
		}
	}
	
	
	// 친구 삭제
	@GetMapping("deleteFriend")
	@ResponseBody
	public int deleteFriend(String myNumber, String friendNumber) {
		
		// params 가져오는 데 오류 발생했을 경우 (둘 중 null 값이 있을 경우)
		if(myNumber == null || friendNumber == null) {
			return 0;
		}
		
		try {
			int mNum = Integer.parseInt(myNumber);
			int fNum = Integer.parseInt(friendNumber);
			
			// roomId 계산
			String roomId = (mNum < fNum)
							? "" + mNum + fNum
							: "" + fNum + mNum;
			
			// MongoDB 삭제
			chatMessageService.deleteMessagesByRoomId(roomId);
			
			// 오라클 FRIENDS 테이블에서 친구내역 삭제
			int result = friendsService.deleteFriend(mNum, fNum);
			
			return result;
		} 
		catch(Exception e) {
			e.printStackTrace();
			return 0;
		}

		
		
	}
}
