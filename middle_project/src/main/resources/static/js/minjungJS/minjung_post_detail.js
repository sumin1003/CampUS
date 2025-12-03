// ------------------------------
// 1. 좋아요 버튼 (form 막고 프런트에서만 처리)
// ------------------------------
const likeForm = document.querySelector(".post-detail-actions form[action='/like']");
if (likeForm) {
  const likeBtn = likeForm.querySelector("button");

  likeBtn.addEventListener("click", (e) => {
    e.preventDefault(); // 백엔드 안 가도록 막기

    // "👍 좋아요 24" → 숫자만 추출
    const parts = likeBtn.innerText.split(" ");
    let count = parseInt(parts[2]);

    // 토글 효과
    if (!likeBtn.classList.contains("active")) {
      count++;
      likeBtn.classList.add("active");
    } else {
      count--;
      likeBtn.classList.remove("active");
    }

    likeBtn.innerText = `👍 좋아요 ${count}`;
  });
}

// ------------------------------
// 2. 공유하기 (URL 복사)
// ------------------------------
const shareForm = document.querySelector(".post-detail-actions form[action='/share']");
if (shareForm) {
  const shareBtn = shareForm.querySelector("button");

  shareBtn.addEventListener("click", (e) => {
    e.preventDefault();

    navigator.clipboard.writeText(window.location.href);
    alert("게시글 링크가 복사되었습니다!");
  });
}

// ------------------------------
// 3. 신고하기 (알림만)
// ------------------------------
const reportForm = document.querySelector(".post-detail-actions form[action='/report']");
if (reportForm) {
  const reportBtn = reportForm.querySelector("button");

  reportBtn.addEventListener("click", (e) => {
    e.preventDefault();
    alert("신고가 접수되었습니다.");
  });
}

// ------------------------------
// 4. 댓글 작성 (프런트 전용 즉시 반영)
// ------------------------------
const commentForm = document.querySelector(".comment-input-area form");
const commentText = document.querySelector(".comment-input-area textarea");
const commentSection = document.querySelector(".comment-section");

if (commentForm && commentText) {
  commentForm.addEventListener("submit", (e) => {
    e.preventDefault();

    const text = commentText.value.trim();
    if (text === "") return;

    // 새로운 댓글 요소 만들기
    const newItem = document.createElement("div");
    newItem.classList.add("comment-item");
    newItem.innerHTML = `
      <div class="comment-header">
        <span class="comment-author">익명</span>
        <span class="comment-date">${new Date().toISOString().slice(0, 10)}</span>
      </div>
      <div class="comment-content">${text}</div>
    `;

    // 댓글 목록에 추가
    commentSection.appendChild(newItem);

    // 입력 초기화
    commentText.value = "";
  });
}

// ------------------------------
// 5. 이미지 슬라이더 (2장 있을 때만)
// ------------------------------
const images = document.querySelectorAll(".post-detail-image");
let currentImg = 0;

function updateImages() {
  images.forEach((img, idx) => {
    img.style.display = idx === currentImg ? "block" : "none";
  });
}

if (images.length > 1) {
  updateImages();

  // 클릭 시 다음 이미지로 이동
  images.forEach((img) => {
    img.addEventListener("click", () => {
      currentImg = (currentImg + 1) % images.length;
      updateImages();
    });
  });
}