$(document).ready(function() {

	//div overall-progress 값 세팅하기
	let creditProgressValue = $("div[class='overall-progress-value']").text();
	let studentCredit = Number(creditProgressValue.split("/")[0]);

	let graduationCredit = 130;
	$("div[class='progress-bar']").css({ "width": "" + (studentCredit / graduationCredit * 100).toFixed(1) + "%" })
	$("span[class='badge badge-warning']").text((studentCredit / graduationCredit * 100).toFixed(1) + "%")
	$("div[class='overall-progress'] p").text("졸업까지 " + (graduationCredit - studentCredit) + "학점 남았습니다.")

	$(".detail").click(function() {
		let btnDiv = $(this).parent(); // 버튼 감싸는 div
		let gradeDiv = btnDiv.prev(); // 바로 다음 div
		if ($(this).html() == "자세히 보기") {
			gradeDiv.slideDown("slow");
			btnDiv.children("button").html("닫기");
		} else {
			gradeDiv.slideUp("slow");
			btnDiv.children("button").html("자세히 보기");
		}

	})
})