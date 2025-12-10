$(document).ready(function(){
	
	//div overall-progress 값 세팅하기
	let creditProgressValue = $("div[class='overall-progress-value']").text();
	let studentCredit = Number(creditProgressValue.split("/")[0]);
	
	let graduationCredit = 130;
	$("div[class='progress-bar']").css({"width": ""+(studentCredit/graduationCredit*100).toFixed(1)+"%"})
	$("span[class='badge badge-warning']").text((studentCredit/graduationCredit*100).toFixed(1)+"%")
	$("div[class='overall-progress'] p").text("졸업까지 "+(graduationCredit-studentCredit)+"학점 남았습니다.")
})