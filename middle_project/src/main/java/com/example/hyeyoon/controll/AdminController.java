package com.example.hyeyoon.controll;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.hyeyoon.service.AdminServiceImpl;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Controller
public class AdminController {
	
	
	@Autowired
	private AdminServiceImpl adminService;
	
	
	// 로그인 리퀘스트
//	@PostMapping("admin_dashboard")
//	@ResponseBody
//	public int adminLogin(AdminVO vo, Model m) {
//		
//		int result = adminService.adminLogin(vo);
//		
//		return result;
//		
//	}
	
	@RequestMapping("admin_dashboard")
	public void setDashboard(Model m) {
		
		// 관리자 통계 대시보드 - 학과별 학생 총 수
		List<HashMap> mts = adminService.getMajorTotalStudent();
		m.addAttribute("mts", mts);
		
	}
	
	
}
