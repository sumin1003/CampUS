package com.example.soomin.controll;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AttendanceController {

	@GetMapping("/attendance")
	public String AttendanceList(Model m) {
		//m.addAttribute(m)
		return "attendance";
	}
}
