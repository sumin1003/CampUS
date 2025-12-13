/*
=======================
LocalStorage란?
========================
브라우저에 데치터를 저장하는 저장소 (마치 작은 데이터베이스)
- 페이지를 새로고침해도 데이터가 유지됨
- 브라우저를 닫았다 열어도 데이터가 남아있음
- 같은 사이트의 다른 페이지에서도 데이터를 공유할 수 있음

사용예시:
LocalStorage.setItem('이름','값'); // 저장
LocalStorage.getItem('이름'); 	 // 불러오기
LocalStorage.removeItem('이름');  // 삭제
=================================================
------------------------------------------
1. 좋아요 기능 (localStorage 활용)
--------------------------------
왜 localStorage를 쓰나?
- 좋아요를 눌렀을 때 그 정보를 브라우저에 저장해서
- 목록 페이지로 돌아가도 좋아요 상태를 기억함
- 페이지를 새로고침해도 좋아요가 유지됨
-------------------------------------
*/
// JSP에서 전달받은 값 처리
// post_detail.jsp에서 <div id="postData" data-post-id="${post.post_id}" data-is-author="${isAuthor}"></div> 형태로 전달
const postDataElement = document.getElementById('postData');
const POST_ID = postDataElement ? parseInt(postDataElement.dataset.postId) : null;
const IS_AUTHOR = postDataElement ? (postDataElement.dataset.isAuthor === 'true') : false;

console.log('POST_ID:', POST_ID);
console.log('IS_AUTHOR:', IS_AUTHOR);


/*===========================
1. 좋아요 기능 (로컬 + 서버 연동)
============================*/

const likeForm = document.querySelector(".post-detail-actions form[action='/like']");

if (likeForm) {
	const likeBtn = likeForm.querySelector("button");

	// 게시글 ID 가져오기
	/*  const urlParams = new URLSearchParams(window.location.search);
	  const postId = urlParams.get("post_id");
	
	  console.log("현재 게시글 ID:", postId);*/

	if (!POST_ID) {
		console.error('게시글 ID를 찾을 수 없습니다.');
	} else {

		// 페이지 로드 시: localStorage에서 "내가 좋아요 눌렀는지" 확인
		const storageKey = `post_${POST_ID}_liked`;
		const isLiked = localStorage.getItem(storageKey) === "true";

		if (isLiked) {
			likeBtn.classList.add("active");
		}

		// 좋아요 버튼 클릭 이벤트
		likeBtn.addEventListener("click", (e) => {
			e.preventDefault();

			const currentlyLiked = likeBtn.classList.contains("active");

			// 서버에 좋아요/취소 요청
			fetch("/post_like", {
				method: "POST",
				headers: {
					'Content-Type': 'application/x-www-form-urlencoded',
				},
				body: `post_id=${POST_ID}&is_liked=${currentlyLiked}`
			})
				.then(response => response.json())
				.then(data => {
					if (data.success) {
						// 서버에서 받은 실제 좋아요 수로 업데이트
						const count = data.likeCount;
						likeBtn.innerText = `👍 좋아요 ${count}`;

						// 우측 상단도 업데이트
						const metaLikes = document.querySelector(".post-detail-stats span:first-child");
						if (metaLikes) {
							metaLikes.textContent = `👍 ${count}`;
						}

						// 이미 좋아요 누른 상태 → 취소
						if (currentlyLiked) {
							likeBtn.classList.remove("active");
							localStorage.removeItem(storageKey);
							console.log(`좋아요 취소 - 현재: ${count}개`);
						} else {
							//좋아요 누르지 않은 상태 -> 추가
							likeBtn.classList.add("active");
							localStorage.setItem(storageKey, 'true');
							console.log(`좋아요 추가 - 현재: ${count}개`)
						}
					}
				})
				.catch(error => {
					console.error('좋아요 처리 오류:', error);
					alert('좋아요 처리 중 오류가 발생했습니다.');
				});
		});
	}
}


// ------------------------------
// 2. 공유하기 (URL 복사)
// ------------------------------
const shareForm = document.querySelector(".post-detail-actions form[action='/share']");

if (shareForm) {
	const shareBtn = shareForm.querySelector("button");

	shareBtn.addEventListener("click", (e) => {
		e.preventDefault();

		//현재 페이지 URL을 클립보드에 복사
		navigator.clipboard.writeText(window.location.href)
			.then(() => {
				alert("게시글 링크가 복사되었습니다!");
			})
			.catch((err) => {
				console.error("복사 실패:", err);
				alert("링크 복사에 실패했습니다.");
			});
	});
}

// ------------------------------
// 3. 신고하기 (팝업창 + 서버 전송)
// ------------------------------
const reportForm = document.querySelector(".post-detail-actions form[action='/report']");

if (reportForm) {
	const reportBtn = reportForm.querySelector("button");

	reportBtn.addEventListener("click", (e) => {
		e.preventDefault();

		// 신고 이유 입력 팝업
		const reportReason = prompt("신고 이유를 입력해주세요:");

		if (reportReason && reportReason.trim() !== "") {
			// 서버로 신고 전송

			fetch("/post_report", {
				method: "POST",
				headers: {
					'Content-Type': 'application/x-www-form-urlencoded',
				},
				body: `post_id=${POST_ID}&report_reason=${encodeURIComponent(reportReason)}`
			})
				.then(response => response.json())
				.then(data => {
					if (data.success) {
						alert(data.bessage || "신고가 접수되었습니다.");
					} else {
						alert(data.message || "신고 처리 중 오류가 발생했습니다.");
					}
				})
				.catch(error => {
					consol.error('신고 처리 오류:', error);
					alert('신고 처리 중 오류가 발생했습니다.');
				});
		} else if (reportReason !== null) {
			alert("신고 이유를 입력해주세요.");
		}
	});
}

// ------------------------------
// 4. 게시글 수정 (팝업창 방식) 
// ------------------------------
function editPost() {
	if (!POST_ID) {
		alert('게시글 정보를 찾을 수 없습니다.');
		return;
	}

	if (!IS_AUTHOR) {
		alert('수정 권한이 없습니다.');
		return;
	}

	if (!confirm('게시글을 수정하시겠습니까?')) {
		return;
	}

	// 1. 기존 게시글 데이터 가져오기
	fetch(`/post_edit_data?post_id=${POST_ID}`)
		.then(response => response.json())
		.then(data => {
			if (!data.success) {
				alert(data.message || '권한이 없습니다.');
				return;
			}

			const post = data.post;

			// 2. 수정 팝업 생성
			const modalHtml = `
			<div class="modal" id="editModal" style="display: flex;" position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); z-index: 9999; align-items: center; justify-content: center;">
				<div class="modal-content" style="background: white; border-radius: 8px; max-width: 600px; width: 90%; max-height: 90vh; overflow-y: auto; position: relative;">
				<div class="modal-header" style="padding: 20px; border-bottom: 1px solid #e5e7eb; display: flex; justify-content: space-between; align-items: center;">
				 <h2 style="margin: 0; font-size: 1.5rem; font-weight: 600;">게시글 수정</h2>
				              <button class="modal-close" onclick="closeEditModal()" style="background: none; border: none; font-size: 2rem; cursor: pointer; color: #6b7280; line-height: 1; padding: 0; width: 32px; height: 32px;">&times;</button>
				            </div>
				            <div class="modal-body">
				              <form id="editPostForm">
				                <input type="hidden" name="post_id" value="${POST_ID}">
				                
				                <div class="form-group">
				                  <label class="form-label">카테고리</label>
				                  <select class="form-select" name="post_category" required>
				                    <option value="스터디" ${post.post_category === '스터디' ? 'selected' : ''}>스터디</option>
				                    <option value="질문" ${post.post_category === '질문' ? 'selected' : ''}>질문</option>
				                    <option value="동아리" ${post.post_category === '동아리' ? 'selected' : ''}>동아리</option>
				                    <option value="맛집" ${post.post_category === '맛집' ? 'selected' : ''}>맛집</option>
				                    <option value="마타" ${post.post_category === '마타' ? 'selected' : ''}>마타</option>
				                    <option value="대타" ${post.post_category === '대타' ? 'selected' : ''}>대타</option>
				                  </select>
				                </div>
				                
				                <div class="form-group">
				                  <label class="form-label">제목</label>
				                  <input type="text" class="form-input" name="post_title" 
				                         value="${escapeHtml(post.post_title)}" required>
				                </div>
				                
				                <div class="form-group">
				                  <label class="form-label">내용</label>
				                  <textarea class="form-textarea" name="post_content" 
				                            rows="10" required>${escapeHtml(post.post_content)}</textarea>
				                </div>
				              </form>
				            </div>
				            <div class="modal-footer">
				              <button class="btn btn-outline" onclick="closeEditModal()">취소</button>
				              <button class="btn btn-primary" onclick="submitEdit()">수정 완료</button>
				            </div>
				          </div>
				        </div>
				      `;

			// 3. 모달을 body에 추가
			document.body.insertAdjacentHTML('beforeend', modalHtml);
		})
		.catch(error => {
			console.error('게시글 데이터 조회 오류:', error);
			alert('데이터 조회 중 오류가 발생했습니다.');
		});
}

// HTML 이스케이프 함수 (XSS 방지)
function escapeHtml(text) {
	if (!text) return '';
	const div = document.createElement('div');
	div.textContent = text;
	return div.innerHTML;
}

// 수정 팝업 닫기
function closeEditModal() {
	const modal = document.getElementById('editModal');
	if (modal) {
		modal.remove();
	}
}

// 수정 내용 제출
function submitEdit() {
	const form = document.getElementById('editPostForm');
	const formData = new FormData(form);

	// 유효성 검사
	const title = formData.get('post_title');
	const content = formData.get('post_content');

	if (!title || title.trim() === '') {
		alert('제목을 입력해주세요.');
		return;
	}

	if (!content || content.trim() === '') {
		alert('내용을 입력해주세요.');
		return;
	}

	// FormData를 URLSearchParams로 변환
	const params = new URLSearchParams();
	for (const [key, value] of formData.entries()) {
		params.append(key, value);
	}

	fetch('/post_update', {
		method: 'POST',
		headers: {
			'Content-Type': 'application/x-www-form-urlencoded',
		},
		body: params.toString()
	})
		.then(response => response.json())
		.then(data => {
			if (data.success) {
				alert('게시글이 수정되었습니다.');
				closeEditModal();
				location.reload(); // 페이지 새로고침
			} else {
				alert(data.message || '수정에 실패했습니다.');
			}
		})
		.catch(error => {
			console.error('수정 처리 오류:', error);
			alert('수정 중 오류가 발생했습니다.');
		});
}

/*===========================
5. 게시글 삭제
============================*/
function deletePost() {
	if (!POST_ID) {
		alert('게시글 정보를 찾을 수 없습니다.');
		return;
	}

	if (!IS_AUTHOR) {
		alert('삭제 권한이 없습니다.');
		return;
	}

	if (!confirm('정말로 이 게시글을 삭제하시겠습니까?\n삭제된 게시글은 복구할 수 없습니다.')) {
		return;
	}

	fetch('/post_delete', {
		method: 'POST',
		headers: {
			'Content-Type': 'application/x-www-form-urlencoded',
		},
		body: `post_id=${POST_ID}`
	})
		.then(response => response.json())
		.then(data => {
			if (data.success) {
				alert('게시글이 삭제되었습니다.');
				location.href = '/community';
			} else {
				alert('게시글 삭제에 실패했습니다: ' + (data.message || ''));
			}
		})
		.catch(error => {
			console.error('삭제 오류:', error);
			alert('삭제 중 오류가 발생했습니다.');
		});
}

/*===========================
6. 댓글 작성, 수정, 삭제 기능
============================*/
const commentText = document.querySelector(".comment-input-area textarea");
const commentSection = document.querySelector(".comment-section");
//댓글 작성 폼 처리
const commentForm = document.querySelector("#commentForm");


if (commentForm) {
	commentForm.addEventListener("submit", (e) => {
		e.preventDefault();

		const formData = new FormData(commentForm);

		fetch("/comments_insert", {
			method: "POST",
			body: new URLSearchParams(formData)
		})
			.then(response => {
				if (response.redirected) {
					// 서버에서 리다이렉트를 하면 페이지 새로고침
					window.location.href = response.url;
				}
			})
			.catch(error => {
				console.error('댓글 작성 오류:', error);
				alert('댓글 작성 중 오류가 발생했습니다.');
			});
	});
}

// 댓글 수정/삭제
function editComment(button) {
	const commentItem = button.closest(".comment-item");
	const commentId = commentItem.dataset.commentId;
	const contentDiv = commentItem.querySelector(".comment-content");
	const currentText = contentDiv.textContent.trim();

	//프롬프트로 수정할 내용 입력받기
	const newText = prompt("댓글 수정", currentText);

	if (newText && newText.trim() !== "" && newText !== currentText) {
		// 서버로 수정 요청	
		const formData = new URLSearchParams();
		formData.append('comments_id', commentId);
		formData.append('post_id', POST_ID);
		formData.append('comments_content', newText);

		fetch('/comments_update', {
			method: 'POST',
			headers: {
				'Content-Type': 'application/x-www-form-urlencoded',
			},
			body: formData.toString()
		})
			.then(response => {
				if (response.redirected) {
					window.location.href = response.url;
				}
			})
			.catch(error => {
				console.error('댓글 수정 오류:', error);
				alert('댓글 수정 중 오류가 발생했습니다.');
			});
	}
}

//댓글 삭제
function deleteComment(button) {
	if (!confirm("정말 이 댓글을 삭제하시겠습니까?")) {
		return;
	}

	const commentItem = button.closest(".comment-item");
	const commentId = commentItem.dataset.commentId;

	const formData = new URLSearchParams();
	formData.append('comments_id', commentId);
	formData.append('post_id', POST_ID);

	fetch('/comments_delete', {
		method: 'POST',
		headers: {
			'Content-Type': 'application/x-www-form-urlencoded',
		},
		body: formData.toString()
	})
		.then(response => {
			if (response.redirected) {
				window.location.href = response.url;
			}
		})
		.catch(error => {
			console.error('댓글 삭제 오류:', error);
			alert('댓글 삭제 중 오류가 발생했습니다.');
		})
};

/*===========================
8. 이미지 슬라이더
============================*/
const images = document.querySelectorAll(".post-detail-image");
let currentImg = 0;

function updateImages() {
	images.forEach((img, idx) => {
		img.style.display = idx === currentImg ? "block" : "none";
	});
}

if (images.length > 1) {
	updateImages();
	images.forEach((img) => {
		img.addEventListener("click", () => {
			currentImg = (currentImg + 1) % images.length;
			updateImages();
		});
	});
}

// 전역 함수로 등록 (JSP에서 onclick으로 호출 가능하도록)
window.editPost = editPost;
window.deletePost = deletePost;
window.closeEditModal = closeEditModal;
window.submitEdit = submitEdit;
window.editComment = editComment;
window.deleteComment = deleteComment;


/////////////////////////////////////////////////////////////

// 게시글 수정
/*$(function() {
	alert("DK");
})*/