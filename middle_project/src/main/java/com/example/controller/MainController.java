package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;


//==========================//
//     메인 컨트롤러 파일        //
//==========================//

@Slf4j
@Controller
public class MainController {
	
	
	// 파일명 경로에 입력하면(.jsp 빼고) 해당 화면으로 출력
	@RequestMapping("/{step}")
	public String viewPage(@PathVariable String step) {
		
		return step;
	}
	
	@RequestMapping("/")
	public String viewFirstPage() {
		
		return "login";
	}
	
}
