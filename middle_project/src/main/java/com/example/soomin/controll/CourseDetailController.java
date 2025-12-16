
package com.example.soomin.controll;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.soomin.domain.CourseDetailVO;
import com.example.soomin.service.CourseDetailService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CourseDetailController {
	
	@Autowired
	private CourseDetailService courseDetailService;
	
	//뷰페이지
	@GetMapping("/courseDetail")
	public String showCourseDetail(@RequestParam("openId")Integer openId, HttpSession session, Model m) {
		//String은 ${showCourseDetail[0].totalReviewScore} Integer ${showCourseDetail.courseName}
		//강의상세내용
		m.addAttribute("showCourseDetail",courseDetailService.showCourseDetail(openId));
		//강의평
		m.addAttribute("enrollmentReview",courseDetailService.enrollmentReviewList(openId));
		
		//세션값
	    Integer memberNumber = (Integer) session.getAttribute("MEMBER_NUMBER");
	    System.out.println("🔥 memberNumber from session = " + memberNumber);
	    Integer enrollId = courseDetailService.getReviewEnrollId(openId, memberNumber);
		//openId값
	    m.addAttribute("openId", openId);
	    //enrollId값
	    m.addAttribute("enrollId", enrollId); // JSP에서 hidden input으로 받음
<<<<<<< HEAD
	    System.out.println("🔥 openId = " + openId);
	    System.out.println("🔥 enrollId from service = " + enrollId);
=======
//	    System.out.println("🔥 openId = " + openId);
//	    System.out.println("🔥 enrollId from service = " + enrollId);
>>>>>>> chattingTest2
	    return "course_detail";
	}
	
	//강의평 작성하여 저장
	@ResponseBody
	@PostMapping("/enrollReview")
	public String enrollReviewSave(CourseDetailVO vo) {
		courseDetailService.enrollReviewSave(vo);
		return "success";
		
	}
}
