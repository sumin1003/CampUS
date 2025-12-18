
let currentIndex = 0;
let sliderInterval = null;

$(document).ready(function() {
	majorCoreCSS();
	postCategoryCSS();


	/* 메인 대시보드 공지 슬라이드 자동 넘김 */
	const slides = document.querySelectorAll(".slide");
	const sliderWrapper = document.getElementById("sliderWrapper");
	const slideCount = slides.length;
	
	if(sliderWrapper || slideCount > 1) {
		function moveSlide(index) {
			sliderWrapper.style.transform = `translateX(-${index * 100}%)`;
		}
		
		function startSlider() {
			if(sliderInterval) return;
			
			sliderInterval = setInterval(() => {
				currentIndex = (currentIndex + 1) % slideCount;
				moveSlide(currentIndex);
			}, 3000);
		}
		
		currentIndex = 0;
		moveSlide(0);
		startSlider();
	}

	//전공, 교양 CSS 강제 활성화
	function majorCoreCSS() {
		$(".major-core").each(function() {
			if ($(this).text().trim() == "전공") {
				$(this).addClass("badge badge-primary");
			} else if ($(this).text().trim() == "교양") {
				$(this).addClass("badge badge-warning");
			}
		});
	}

	function postCategoryCSS() {
		$(".post-category").each(function() {
			if ($(this).text().trim() == "동아리") {
				$(this).addClass("badge badge-danger");
			} else if (
				$(this).text().trim() == "질문" ||
				$(this).text().trim() == "대타"
				) {
				$(this).addClass("badge badge-success");
			} else if (
				$(this).text().trim() == "스터디" || 
				$(this).text().trim() == "마타"
				) {
				$(this).addClass("badge badge-primary");
			} else if ($(this).text().trim() == "맛집") {
				$(this).addClass("badge badge-warning");
			}
		});
	}
	

})


