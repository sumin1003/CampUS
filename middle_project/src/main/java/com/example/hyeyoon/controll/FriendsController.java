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

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Controller
public class FriendsController {
	
	
	@Autowired
	private FriendsService friendsService;
	
	@Autowired
	private ChatMessageService chatMessageService;
//	@Autowired
//	private LoginService loginService;
	
	
	@GetMapping("getSessionMemberNumber") 
	@ResponseBody
	public int getSessionMemberNumber(HttpSession session) {
		
		// 학생 학번 세션에서 가져오기 (js 사용 용도)
		int result = Integer.parseInt((String)session.getAttribute("member_number"));
		
		return result;
		
	}
	
	
	
	@RequestMapping("/chat")
	public void saveSession(HttpSession session, Model m) {
		//session.invalidate();
		session.setAttribute("member_number", "20230001");
		session.setAttribute("member_role", "STUDENT");
		System.out.println(session.getAttribute("member_number"));

//        SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
//        
//        if (sessionMember == null) {
//            return "redirect:/login";
//        }
//        
//        // ✅ /dashboard로 리디렉트 (권한 자동 판별)
//        return "redirect:/chat";
		
		int member_number = Integer.parseInt((String)session.getAttribute("member_number"));
		String member_role = (String)session.getAttribute("member_role");
		
		HashMap userInfo = friendsService.searchFriends(member_number);
		
		// 화면에 세션값 전달
		m.addAttribute("userInfo", userInfo);
		
	}
	
//	@GetMapping("/chat")
//	public String chatView(Model m, HttpSession session) {
//		SessionMemberVO sessionMember = (SessionMemberVO) session.getAttribute("SESSION_MEMBER");
//        
//        if (sessionMember == null) {
//            return "redirect:/login"; 
//        }
//        
//        // 공통 정보 모델에 추가
////        m.addAttribute("SESSION_MEMBER", sessionMember);
////        m.addAttribute("SNS_TYPE", session.getAttribute("SNS_TYPE"));
//        
//        // DB에서 추가 정보 조회
//        TestMemberVO member = loginService.getMemberByMemberNumber(sessionMember.getMember_number());
//        m.addAttribute("member_name", member.getMember_name());
// 
//        
//        // ✅ 권한별로 다른 JSP 반환
//        String role = sessionMember.getMember_role();
//        
//        System.out.println("=== Dashboard 접근 ===");
//        System.out.println("요청 URL: /dashboard");
//        System.out.println("사용자 권한: " + role);
//        
//        return "chat";
        
    
//	}
	
	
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
		String member_number = (String)session.getAttribute("member_number");

		int mNum = Integer.parseInt(member_number);
		
		List<HashMap> result = friendsService.getChattingRoomList(mNum);
		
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
		
		String member_id = (String) session.getAttribute("member_number");
		int member_number = Integer.parseInt(member_id);
		
		List<HashMap> result = friendsService.getFriendsList(member_number);
		//log.info("result: " + result.size());
		//m.addAttribute("friendsList", result);
		
		//return "chat";
		return result;
	}
	
	// 친구 추가 메뉴 - 회원 조회
	@GetMapping("searchFriends")
	@ResponseBody
	public HashMap searchFriends(String searchMemberId, HttpSession session) {
		
		int searchMemberNum = Integer.parseInt(searchMemberId);
		
		HashMap result = friendsService.searchFriends(searchMemberNum);
		//log.info(result.toString());
		
//		if(result == null) {
//			result = new HashMap();
//		}
		
		return result;
		
	}
	
	
	@GetMapping("addFriend")
	@ResponseBody
	public int addFriend(String myNumber, String friendNumber) {
		
		// params 가져오는 데 오류 발생했을 경우 (둘 중 null 값이 있을 경우)
		if(myNumber == null || friendNumber == null) {
			return 0;
		}
			
		int mNum = Integer.parseInt(myNumber);
		int fNum = Integer.parseInt(friendNumber);
		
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
