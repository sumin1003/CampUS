package com.example.minjung.controll;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.joohyun.service.LoginService;
import com.example.minjung.domain.CommentsVO;
import com.example.minjung.domain.MemberVO;
import com.example.minjung.domain.PostVO;
import com.example.minjung.domain.Post_FileVO;
import com.example.minjung.domain.Post_ReportVO;
import com.example.minjung.service.CommentsService;
import com.example.minjung.service.PostService;
import com.example.minjung.service.Post_ReportService;
import com.example.minjung.util.MD5Generator;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class PostController {

	@Autowired
	private PostService postService;

	@Autowired
	private CommentsService commentsService;
	
	@Autowired
	private Post_ReportService reportService;
	
	@Autowired
	private LoginService loginService;

	/*
	 * @PostMapping("/community/write") public String writeSubmit(PostVO vo) {
	 * log.info("[POST community/write] {}", vo);
	 * 
	 * postService.savePost(vo); // 글 저장 로직
	 * 
	 * return "redirect:/community"; // 저장 후 목록으로 이동 }
	 */

	@GetMapping("/community")
	public String getPostList(PostVO vo, Model m, HttpSession session) {

		//주현 수정 부분*********
		// ✅ 1. 세션에서 MEMBER_NUMBER (Integer 타입)를 가져옵니다.
		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");

		if (memberNumber == null) {
			return "redirect:/login";
		}

		com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(memberNumber);

		if (member == null) {
			return "redirect:/login";
		}

		// (메뉴)
		m.addAttribute("member_name", member.getMember_name());
		//주현 수정 부분*********
				
		// 초기 페이지 렌더링 (서버 사이드 렌더링)
		List<PostVO> postList = postService.getPostList(vo);
		log.info("==> /community 호출: 게시글 개수 = {}", postList.size());
		m.addAttribute("postList", postList);
		return "community"; // community.jsp
	}

	// AJAX 검색/필터 엔드포인트
	@GetMapping("/community/search")
	@ResponseBody
	public List<PostVO> search(
			@RequestParam(value = "category", required = false) String category,
			@RequestParam(value = "keyword", required = false) String keyword) {

		log.info("===> /community/search 호출: category={}, keyword={}", category, keyword);

		// "all" or empty -> 전체를 의미 (mapper 조건에서 생략)
		if (category != null && category.trim().equalsIgnoreCase("all")) {
			category = "";
		}

		if (keyword == null) {
			keyword = "";
		}

		Map<String, Object> params = new HashMap<>();
		params.put("category", category == null ? "" : category.trim());
		params.put("keyword", keyword == null ? "" : keyword.trim());

		List<PostVO> result = postService.getPostListByParams(params);
		log.info("===> 검색 결과: {} 개", result.size());

		return result;
	}

	// 글 저장
	@RequestMapping("/community_write")
	public String insertPost(@RequestParam("post_file") MultipartFile[] post_file, // 배열로 변경
			PostVO vo, HttpSession session) { // HttpSession 추가
		try {

			//주현 수정 부분*********
			Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
            if (memberNumber == null) return "redirect:/login";

            com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
            if (member == null) return "redirect:/login";

            // 게시글 작성자 정보 세팅
            vo.setMember_number(member.getMember_number());
		     // JSP에서 전달받은 닉네임 사용 (사용자가 입력한 값)
		     // vo.setPost_nickname()은 이미 폼에서 자동으로 바인딩됨
		     // 추가 코드 필요 없음!
            //주현 수정 부분*********
            
			

			log.info("===> 게시글 작성 시작");
			log.info("첨부파일 개수: {}", post_file != null ? post_file.length : 0);

			// 1) 게시글 먼저 저장
			postService.savePost(vo);

			// 2) 방근 저장한 게시글 ID 가져오기
			Integer postId = postService.selectId();
			log.info("생성된 POST_ID: {}", postId);

			// 3) 첨부된 파일들 처리
			if (post_file != null && post_file.length > 0) {

				int post_fileCount = 0;
				for (MultipartFile post_file1 : post_file) {

					// 빈 파일은 스킵
					if (post_file1.isEmpty()) {
						continue;
					}

					// 최대 5개까지만
					if (post_fileCount >= 5) {
						log.warn("파일 첨부 개수 초과");
						break;
					}

					// 파일의 원본이름
					String originPost_Filename = post_file1.getOriginalFilename();
					log.info("원본파일명:" + originPost_Filename);

					// 타임스탬프 추가 (UNIQUE 제약 회피)
					String timestamp = String.valueOf(System.currentTimeMillis());
					Thread.sleep(1); // 타임스탬프 중복 방지
					String postfilename = new MD5Generator(originPost_Filename + timestamp).toString();
					// 추후작업 : 변경파일명 뒤에 원본파일의 확장자 붙이기
					String ext = originPost_Filename.substring(originPost_Filename.lastIndexOf("."));
					// 파일 확장자만 추출하는 방법 lastIndexOf가장 마지막 위치(index)
					String postfilename1 = postfilename + ext;// 변경파일명 뒤에 원본파일명 붙이기
					// log.info("변경파일명:"+filename1);
					// log.info("변경파일명:"+filename);
					// 추후작업: 변경파일명 뒤에 원본파일명 붙이기

					// ------------------확장자, 저장경로
					String savepath = System.getProperty("user.dir")
							+ "\\src\\main\\resources\\static\\minjung_files\\community"; //상대경로
					log.info("저장경로:" + savepath);

					File saveDir = new File(savepath);
					// 폴더없어서 만들 경우에 쓴다
					if (!saveDir.exists()) {
						saveDir.mkdirs();
					}

					// 실제 저장 위치
					String filepath = savepath +  File.separator + postfilename1;
					post_file1.transferTo(new File(filepath));
					log.info(filepath + "저장되었음");
					
					String dbPath = "\\minjung_files\\community\\" + postfilename1;
					

					// 여기서 Post_FileVO 생성
					Post_FileVO post_fileVO = new Post_FileVO();
					post_fileVO.setPost_id(postId); // 게시글 ID 반드시 넣기, 필수 FK 연결해야 됨

					post_fileVO.setPost_file_origin(originPost_Filename);
					post_fileVO.setPost_file_md5(postfilename1);
					post_fileVO.setPost_file_savepath(dbPath);

					// 게시글 저장이 아닌 파일만 저장.
					postService.savePostFile(post_fileVO);
					log.info("파일 정보 DB 저장 완료");

					post_fileCount++;
				}

				log.info("총 {}개 파일 업로드 완료", post_fileCount);
			}

			log.info("===> 게시글 작성 완료");

		} catch (Exception e) {
			log.error("글 작성 중 오류 발생", e);
			e.printStackTrace();
		}

		return "redirect:/community";
	}

	@GetMapping("/post_detail")
	public String postDetail(@RequestParam("post_id") int post_id, Model m, HttpSession session) {

		//주현 수정 부분*********
		Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
        if (memberNumber == null) return "redirect:/login";

        com.example.joohyun.domain.MemberVO member = loginService.getMemberByMemberNumber(memberNumber);
        if (member == null) return "redirect:/login";

        // 게시글 작성자 정보 세팅
        m.addAttribute("member_name", member.getMember_name());
        //주현 수정 부분*********
		
        postService.updateViewCount(post_id);
        
		// 게시글 조회
		PostVO post = postService.getPostDetail(post_id);

		// 게시글이 없는 경우
		if (post == null) {
			log.warn("존재하지 않는 게시글 조회 시도: post_id={}", post_id);
			return "redirect:/community";
		}

		// 댓글 목록 조회
		List<CommentsVO> commentList = commentsService.getCommentsByPostId(post_id);
		int commentsCount = commentsService.getCommentsCount(post_id);

		// 작성자 확인
		int currentMemberNumber = memberNumber; // 세션값 rkwudhrl
		boolean isAuthor = (currentMemberNumber == post.getMember_number());

		// 2) 조회수 증가 (선택 - 나중에 구현)
		// postService.updateViewCount(post_id);

		m.addAttribute("post", post);
		m.addAttribute("commentsList", commentList);
		m.addAttribute("commentsCount", commentsCount);
		m.addAttribute("isAuthor", isAuthor);
		m.addAttribute("currentMemberNumber", currentMemberNumber);

		return "post_detail"; // -> post_detail.jsp
	}

	/**
	 * 좋아요 토글 (DB 기반)클릭식 추가/취소
	 */
	@PostMapping("/post_like")
	@ResponseBody
	public Map<String, Object> toggleLike(
			@RequestParam("post_id") int post_id,
			HttpSession session) {
		
		Map<String, Object> result = new HashMap<>();
		
		try {
			// 1. 세션에서 회원 번호 가져오기
			Integer member_number = (Integer) session.getAttribute("MEMBER_NUMBER");
			
			if (member_number == null) {
				result.put("success", false);
				result.put("message", "로그인이 필요합니다.");
				return result;
			}
			
			log.info("===> 좋아요 토글: post_id={}, member_number={}", post_id, member_number);
			
			// 2. 좋아요 토글 (Service에서 처리)
			boolean isLiked = postService.toggleLike(post_id, member_number);
			
			// 3. 업데이트된 좋아요 수 조회
			PostVO post = postService.getPostDetail(post_id);
			int likeCount = (post != null) ? post.getPost_like() : 0;
			
			result.put("success", true);
			result.put("isLiked", isLiked);           // true = 추가됨, false = 취소됨
			result.put("likeCount", likeCount);
			
			log.info("===> 좋아요 처리 완료: isLiked={}, likeCount={}", isLiked, likeCount);
			
		} catch (Exception e) {
			log.error("좋아요 처리 중 오류", e);
			result.put("success", false);
			result.put("message", "좋아요 처리 중 오류가 발생했습니다.");
				
		}
		
		return result;
	}

	/**
	 * 좋아요 상태 확인 (페이지 로드 시)
	 */
	@GetMapping("/post_like_check")
	@ResponseBody
	public Map<String, Object> checkLikeStatus(
			@RequestParam("post_id") int post_id,
			HttpSession session) {
		
		Map<String, Object> result = new HashMap<>();
		
		try {
			Integer member_number = (Integer) session.getAttribute("MEMBER_NUMBER");
			
			if (member_number == null) {
				result.put("success", false);
				result.put("message", "로그인이 필요합니다");
				return result;
			}
			
			// 좋아요 확인
			boolean isLiked = postService.checkLikeExists(post_id, member_number);
			
			result.put("success", true);
			result.put("isLiked", isLiked);
			
		} catch (Exception e) {
			log.error("좋아요 확인 중 오류", e);
			result.put("success", false);
			result.put("message", "상태 확인 중 오류가 발생했습니다.");
		}
		
		return result;
	}
	
	// 게시글 삭제
	@PostMapping("/post_delete")
	@ResponseBody
	public Map<String, Object> deletePost(
			@RequestParam("post_id") int post_id, HttpSession session) {
		Map<String, Object> result = new HashMap<>();

		try {
			
			Integer member_number = (Integer) session.getAttribute("MEMBER_NUMBER");

			 if (member_number == null) { 
				 result.put("success", false); 
				 result.put("message", "로그인이 필요합니다."); 
				 return result; 
				 } 
		
			// 권한 체크: 작성자만 삭제 가능
			PostVO post = postService.getPostDetail(post_id);
			if (post == null || !member_number.equals(post.getMember_number())) {
				log.warn("권한 없는 게시글 삭제 시도");
				result.put("success", false);
				result.put("message", "삭제 권한이 없습니다.");
				return result;
			}

			// 1. 신고 내역 먼저 삭제
			try {
				reportService.deleteReportsByPostId(post_id);
				log.info("신고 내역 삭제 완료: post_id={}", post_id);
			} catch (Exception e) {	
				log.warn("신고 내역 삭제 중 오류 (무시하고 계속): {}", e.getMessage());
			}
			
			// 2. 게시글 삭제
				postService.deletePost(post_id);
				log.info("게시글 삭제 완료: post_id={}", post_id);

				result.put("success", true);
				result.put("message","게시글이 삭제되었습니다.");
				
			} catch (Exception e) {
				log.error("게시글 삭제 중 오류", e);
				result.put("success", false);
				result.put("message", "삭제 중 오류가 발생했습니다." + e.getMessage());
			}
			return result;
		}

		// 게시글 수정 데이터 가져오기 (AJAX)
		@GetMapping("/post_edit_data")
		@ResponseBody
		public Map<String, Object> getPostEditData(
				@RequestParam("post_id") int post_id, HttpSession session) {
			Map<String, Object> result = new HashMap<>();

			try {
				// 권한 체크
				Integer member_number = (Integer) session.getAttribute("MEMBER_NUMBER");

				if (member_number == null) {
					result.put("success", false);
					result.put("message", "로그인이 필요합니다.");
					return result;
				}
				
				PostVO post = postService.getPostDetail(post_id);
				if (post == null || !member_number.equals(post.getMember_number())) {
					log.warn("권한 없는 게시글 수정 시도");
					result.put("success", false);
					result.put("message", "수정 권한이 없습니다.");
					return result;
				}

				result.put("success", true);
				result.put("post", post);
				
			} catch (Exception e) {
				log.error("게시글 데이터 조회 중 오류", e);
				result.put("success", false);
				result.put("message", "데이터 조회 중 오류가 발생했습니다.");
			}
			return result;
		}


		// 게시글 수정 처리
		@PostMapping("/post_update")
		@ResponseBody
		public Map<String, Object> updatePost(
				@RequestParam("post_id") int post_id,
				@RequestParam("post_title") String post_title, 
				@RequestParam("post_content") String post_content,
				@RequestParam("post_category") String post_category, 
				HttpSession session) {
			Map<String, Object> result = new HashMap<>();

			try {
				Integer member_number = (Integer) session.getAttribute("MEMBER_NUMBER");
				
				if (member_number == null) {
					result.put("success", false);
					result.put("message", "로그인이 필요합니다.");
					return result; 
				}

				PostVO post = postService.getPostDetail(post_id);
				if (post == null || !member_number.equals(post.getMember_number())) {
					log.warn("권한 없는 게시글 수정 시도");
					result.put("success", false);
					result.put("message", "수정 권한이 없습니다.");
					return result;
				}

				post.setPost_id(post_id);
				post.setPost_title(post_title);
				post.setPost_content(post_content);
				post.setPost_category(post_category);

				postService.updatePost(post);
				log.info("게시글 수정 완료: post_id={}, title= {}", post_id, post_title);

				result.put("success", true);
				result.put("message", "게시글이 수정되었습니다.");
				
			} catch (Exception e) {
				log.error("게시글 수정 중 오류", e);
				result.put("success", false);
				result.put("message", "수정 중 오류가 발생했습니다." + e.getMessage());
			}
			return result;
		}

		// 신고 접수
		@PostMapping("/post_report")
		@ResponseBody
		public Map<String, Object> reportPost(
				@RequestParam("post_id") int post_id,
				@RequestParam("report_reason") String report_reason, 
				HttpSession session) {
			Map<String, Object> result = new HashMap<>();

			try {
				Post_ReportVO reportVO = new Post_ReportVO();
				reportVO.setPost_id(post_id);
				reportVO.setPost_report_reason(report_reason);

				reportService.insertReport(reportVO);
				log.info("게시글 신고 완료: post_id={}, reason={}", post_id, report_reason);

				result.put("success", true);
				result.put("message", "신고가 접수되었습니다.");
				
			} catch (Exception e) {
				log.error("신고 처리 중 오류", e);
				result.put("success", false);
				result.put("message", "신고 처리 중 오류가 발생했습니다.");
			}
			return result;
		}

	}