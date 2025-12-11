// /js/minjungJS/minjung_community.js
const searchInput = document.querySelector(".search-input");
const tabButtons = document.querySelectorAll(".tab-button");
const postListArea = document.querySelector("#post-list-area");

// debounce 타이머
let debounceTimer = null;

// 카테고리 → 색상 클래스 매핑 함수 추가
function getBadgeClass(category) {
    switch(category) {
        case "스터디": return "badge-primary";   // 파랑
        case "질문": return "badge-success";     // 초록
        case "동아리": return "badge-danger";    // 빨강
        case "맛집": return "badge-warning";     // 노랑
        case "마타": return "badge-primary";
        case "대타": return "badge-success";
        default: return "badge-primary";
    }
}

// 공통: 서버에서 게시글 목록을 가져와 화면 갱신
function loadPostList(category = "", keyword = "") {

    category = category ?? "";
    keyword = keyword ?? "";

    const url = `/community/search?category=${encodeURIComponent(category)}&keyword=${encodeURIComponent(keyword)}`;

    fetch(url)
        .then(res => {
            if (!res.ok) throw new Error("Network response was not ok");
            return res.json();
        })
        .then(data => {

            let html = "";

            data.forEach(post => {

                // AJAX에서도 색상 클래스 적용
                const badgeClass = getBadgeClass(post.post_category);

                html += `
                <div class="post-card" onclick="location.href='/post_detail?post_id=${post.post_id}'">
                    <div class="post-header">
                        <span class="badge ${badgeClass}">${post.post_category ? post.post_category : ''}</span>
                    </div>
                    <div class="post-title">${escapeHtml(post.post_title)}</div>
                    <div class="post-content">${escapeHtml(truncate(post.post_content, 200))}</div>
                    <div class="post-footer">
                        <div class="post-author">
                            <span>${escapeHtml(post.post_nickname)}</span>
                            <span>${formatDate(post.post_date)}</span>
                        </div>
                        <div class="post-stats">
                            <span>👍 ${post.post_like ?? 0}</span>
                            <span>💬 ${post.comment_count ?? 0}</span>
                            <span>👁 ${post.post_view ?? 0}</span>
                        </div>
                    </div>
                </div>
                `;
            });

            postListArea.innerHTML = html;
        })
        .catch(err => {
            console.error("loadPostList error:", err);
            postListArea.innerHTML = "<p>게시글을 불러오는 중 오류가 발생했습니다.</p>";
        });
}

// 간단한 XSS 대비
function escapeHtml(str) {
    if (!str && str !== 0) return "";
    return String(str)
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;")
      .replace(/'/g, "&#039;");
}

// 글 길이 자르기
function truncate(str, maxLen) {
    if (!str) return "";
    if (str.length <= maxLen) return str;
    return str.substring(0, maxLen) + "...";
}

// 날짜 포맷 (YYYY-MM-DD HH:mm:ss 형식으로 변환)
function formatDate(raw) {
    if (!raw) return "";
	
	//Java Date 객체나 문자열을 Javascript Date로 변환
	const date = new Date(raw);
	
	if (isNaN(date.getTime())) return raw; // 변환 실패시 원본 반환

	  const year = date.getFullYear();
	    let month = date.getMonth() + 1;
	    let day = date.getDate();
	    let hours = date.getHours();
	    let minutes = date.getMinutes();
	    let seconds = date.getSeconds();
	    
	    // 2자리로 맞추기 (10보다 작으면 앞에 0 붙이기)
	    month = month < 10 ? '0' + month : month;
	    day = day < 10 ? '0' + day : day;
	    hours = hours < 10 ? '0' + hours : hours;
	    minutes = minutes < 10 ? '0' + minutes : minutes;
	    seconds = seconds < 10 ? '0' + seconds : seconds;
	    
	    return year + '-' + month + '-' + day + ' ' + hours + ':' + minutes + ':' + seconds;
	}

// 탭 클릭 이벤트
tabButtons.forEach(btn => {
    btn.addEventListener("click", () => {
        tabButtons.forEach(b => b.classList.remove("active"));
        btn.classList.add("active");

        const category = btn.dataset.category ?? "";
        const keyword = searchInput.value ?? "";

        loadPostList(category, keyword);
    });
});

// 검색 debounce
searchInput.addEventListener("keyup", () => {
    clearTimeout(debounceTimer);
    debounceTimer = setTimeout(() => {
        const keyword = searchInput.value ?? "";
        const activeTab = document.querySelector(".tab-button.active");
        const category = activeTab ? (activeTab.dataset.category ?? "") : "";

        loadPostList(category, keyword);
    }, 250);
});

// 엔터 즉시 검색
searchInput.addEventListener("keydown", e => {
    if (e.key === "Enter") {
        const keyword = searchInput.value ?? "";
        const activeTab = document.querySelector(".tab-button.active");
        const category = activeTab ? (activeTab.dataset.category ?? "") : "";

        loadPostList(category, keyword);
    }
});

// 초기 로드는 JSP에서 서버사이드 렌더링으로 처리하므로 제거
document.addEventListener("DOMContentLoaded", () => {
	// 초기 로드는 필요없음 - JSP에서 이미 렌더링됨
});

// ------------------------------
// 목록 페이지에서 localStorage 좋아요 수 반영하기
// ------------------------------
// 왜 필요한가?
// - 상세 페이지에서 좋아요를 눌렀을 때
// - 목록 페이지로 돌아오면 변경된 좋아요 수를 보여줘야 함
// - localStorage에 저장된 데이터를 읽어서 화면에 표시
// ------------------------------

document.addEventListener('DOMContentLoaded', function(){
	console.log("좋아요 상태 체크 시작");
	
	//모든 게시글 카드 찾기
	const postCards = document.querySelectorAll('.post-card');
	
	postCards.forEach(card => {
		// 각 카드의 onclick 속성에서 게시글 ID 추출
		// 에: onclick="location.href='/post_detail?post_id=123'"
		const onclickAttr = card.getAttribute('onclick')
		
		if (onclickAttr){
			//정규표현식으로 post_id= 숫자 부분 찾기
			const match = onclickAttr.match(/post_id=(\d+)/);
			
			if (match) {
				const postId = match[1]; //123
				
				// localStorage엣 이 게시글의 좋아요 수 가져오기
				
				const isLiked = localStorage.getItem(`post_${postId}_liked`) === 'true';
					
				// 좋아요 수 표시하는 span 찾기 (👍 24 형태)
				const likeSpan = card.querySelector('.post-stats span:first-child');
				
				if (isLiked && likeSpan) {
					// 좋아요를 눌렀던 게시글이면 시각적 표시
					likeSpan.style.color = '#007bff'; // 파란색으로 강조
					likeSpan.style.fontWeight = 'bold';
					console.log(`게시글 ${postId}: 좋아요 누름 상태 표시`);
				}
			}
		}
	});
	
	console.log("좋아요 상태 체크 완료");
});

/*-----------------------------------
사용 방법 요약
-------------------------------------
1. 상세 페이지에서 좋아요 클릭
-> localStorage에 저장됨
-> 우측 상단 숫자도 바로 변경됨

2. 목록 페이지로 돌아오기
-> 이 코드가 자동으로 실행됨
-> localStorage에서 읽어서 좋아요 수 업데이트

3. 브라우저 새로고침해도 유지됨!

*/
