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

import com.example.minjung.domain.*;
import com.example.minjung.service.*;
import com.example.minjung.util.MD5Generator;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class PostController {

    private final PostServiceImpl postService_1;

    @Autowired
    private PostService postService;

    PostController(PostServiceImpl postService_1) {
        this.postService_1 = postService_1;
    }

	/*
	 * @PostMapping("/community/write") 
	 * public String writeSubmit(PostVO vo) {
	 * log.info("[POST community/write] {}", vo);
	 * 
	 * postService.savePost(vo); // 글 저장 로직
	 * 
	 * return "redirect:/community"; // 저장 후 목록으로 이동 }
	 */



    @GetMapping("/community")
    public String getPostList(PostVO vo, Model m) {
        // 초기 페이지 렌더링 (서버 사이드 렌더링)
        m.addAttribute("postList", postService.getPostList(vo));
        return "community";  // community.jsp
    }

    // AJAX 검색/필터 엔드포인트
    @GetMapping("/community/search")
    @ResponseBody
    public List<PostVO> search(
            @RequestParam(value = "category", required = false) String category,
            @RequestParam(value = "keyword", required = false) String keyword
    ) {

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

        return postService.getPostListByParams(params);
    }
    
    //글 저장
    @RequestMapping("/community_write")
    public String insertPost(
    		@RequestParam("post_file") MultipartFile post_files,
    		PostVO vo, 
    		HttpSession session) { // HttpSession 추가
    	try {
    		
    		// 세션에서 로그인한 사용자 정보 가져오기 
            // 팀원들과 협의한 세션 키 이름을 사용해야 함
            // 예: "loginMember", "loginUser", "member" 등
    		
    		//====테스트용 코드 (합치기 전까지 사용)===
    		vo.setMember_number(1); 
    		
    		 /* ===== 실제 배포용 코드 (합칠 때 주석 해제) =====
            // 방법 1: MemberVO 객체를 세션에 저장한 경우
    		MemberVO loginMember = (MemberVO) session.getAttribute("loginMember");
    		
    		if(loginMember == null) {
    			// 로그인 안 되어 있으면 로그인 페이지로 리다이렉트
    			log.warn("로그인하지 않은 사용자의 글쓰기 시도");
    			return "redirect:/login"; // 또는 "redirect:/login.jsp"
    		}
    		
    		// 로그인한 사용자의 member_number 세팅
            vo.setMember_number(loginMember.getMember_number());   
            
            // 닉네임도 세션에서 가져올 수 있음 (선택사항)
            // vo.setPost_nickname(loginMember.getMember_name());
            
            log.info("글 작성 사용자: member_number={}, nickname={}",
            		loginMember.getMember_number();
            		================================================ */
    		
    		//파일의 원본이름
			String originPost_Filename = post_files.getOriginalFilename();
			log.info("원본파일명:" + originPost_Filename);
			
			//첨부된 파일이 있는 경우
			if(originPost_Filename != null && !originPost_Filename.equals("")) {
				String postfilename = new MD5Generator(originPost_Filename).toString();
				//log.info("변경파일명:" + filename);
				//**************************
				// 추후작업 : 변경파일명 뒤에 원본파일의 확장자 붙이기
				
				String ext = originPost_Filename.substring(originPost_Filename.lastIndexOf("."));
				//파일 확장자만 추출하는 방법 lastIndexOf가장 마지막 위치(index)
				String postfilename1 = postfilename + ext;// 변경파일명 뒤에 원본파일명 붙이기
				//log.info("변경파일명:"+filename1);
				//log.info("변경파일명:"+filename);
				//추후작업: 변경파일명 뒤에 원본파일명 붙이기	
				
				//------------------확장자, 저장경로
				String savepath = System.getProperty("user.dir")
						+"\\src\\main\\resources\\static\\minjung_files\\community";
				log.info("저장경로:" + savepath);
				//폴더없어서 만들 경우에 쓴다
				if( !new File(savepath).exists()) {
					new File(savepath).mkdirs();
				}
				// 실제 저장 위치
				String filepath = savepath + "\\"+ postfilename1;
				post_files.transferTo(new File(filepath));
				log.info(filepath + "저장되었음");
				
				// 여기서 Post_FileVO 생성
				Post_FileVO post_fileVO = new Post_FileVO();
				post_fileVO.setPost_file_origin(originPost_Filename);
				post_fileVO.setPost_file_md5(postfilename1);
				post_fileVO.setPost_file_savepath(filepath);
				
				postService.savePost(vo, post_fileVO);
				}
				// 첨부파일 없는 경우	
			else {
				postService.savePost(vo , null);
			}
			 
    	} catch (Exception e) {
    		log.error("글 작성 중 오류 발생", e);
    		e.printStackTrace();
    	}
				
    	return "redirect:/community";
    }
    
    @GetMapping("/post_detail")
    public String postDetail(
            @RequestParam("post_id") int post_id, Model m) {
        
        // 게시글 조회
        PostVO post = postService.getPostDetail(post_id);
        
        // 게시글이 없는 경우
        if (post == null) {
            log.warn("존재하지 않는 게시글 조회 시도: post_id={}", post_id);
            return "redirect:/community";
        }
        
        // 2) 조회수 증가 (선택 - 나중에 구현)
        //postService.updateViewCount(post_id);
        
        m.addAttribute("post", post);
        
        return "post_detail";	// -> post_detail.jsp
    }
				
}