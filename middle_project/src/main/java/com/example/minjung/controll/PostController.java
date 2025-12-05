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

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class PostController {

    @Autowired
    private PostService postService;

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

        // "all" or empty -> 전체을 의미 (mapper 조건에서 생략)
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
    		@RequestParam("post_file") MultipartFile post_files, PostVO vo) {
    	try {
    		
    		// ⭐ 테스트용 member_number 강제 지정
            vo.setMember_number(1);   // 로그인 없이 테스트이므로 임시 값 넣기
    		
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
    		e.printStackTrace();
    	}
				
    	return "redirect:/community";
    }
    
    @GetMapping("/post_detail")
    public String postDetail(
            @RequestParam(value = "post_id", required = false) Integer post_id, 
            Model m) {
        
        // post_id가 없는 경우
        if (post_id == null) {
            log.warn("post_id 파라미터가 없습니다.");
            return "redirect:/community";
        }
        
        // 게시글 조회
        PostVO post = postService.getPostDetail(post_id);
        
        // 게시글이 없는 경우
        if (post == null) {
            log.warn("게시글을 찾을 수 없습니다. post_id: {}", post_id);
            return "redirect:/community";
        }
        
        // 디버그 로그
        log.info("postDetail: id={}, title={}, files={}", 
                 post_id, 
                 post.getPost_title(),
                 post.getFileList() == null ? 0 : post.getFileList().size());
        
        m.addAttribute("post", post);
        
        return "post_detail";
    }
				
}