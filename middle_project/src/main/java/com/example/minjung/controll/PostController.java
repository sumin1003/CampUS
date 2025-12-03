package com.example.minjung.controll;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.minjung.domain.*;
import com.example.minjung.service.*;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class PostController {

    @Autowired
    private PostService postService;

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
    @PostMapping("/post/write")
    public String writePost(PostVO post) {
    	
    	postService.write(post); //DB 저장 실행
    	
    	return "redirect:/community"; //저장 후 목록으로 이동
    }
    
    
    
}
