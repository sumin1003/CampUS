// ============================================
// minjung_post_detail.js
// 게시글 상세 페이지 기능 모음 (DB 기반 좋아요)
// ============================================

// ============================================
// 페이지 로드 시 실행 (Document Ready)
// ============================================
$(document).ready(function() {
	console.log('✅ post_detail.js 로드됨');
	
	// ========================================
	// 1. 페이지 로드 시 좋아요 상태 확인 (DB 조회)
	// ========================================
	const postId = $('#postData').data('post-id');
	
	if (postId) {
		checkLikeStatus(postId);
	}
	
	// ========================================
	// 2. 좋아요 버튼 클릭 이벤트
	// ========================================
	$('.btn-primary:contains("좋아요")').on('click', function(e) {
		e.preventDefault();
		toggleLike();
	});
	
	// ========================================
	// 3. 공유하기 버튼
	// ========================================
	$('.btn-outline:contains("공유하기")').on('click', function(e) {
		e.preventDefault();
		sharePost();
	});
	
	// ========================================
	// 4. 신고하기 버튼
	// ========================================
	$('.btn-outline:contains("신고하기")').on('click', function(e) {
		e.preventDefault();
		reportPost();
	});
	
	// ========================================
	// 5. 댓글 작성 폼
	// ========================================
	/*$('#commentForm').on('submit', function(e) {
		e.preventDefault();
		submitComment();
	});*/

	$("form#commentForm button").click(function(e) {
		e.preventDefault();
		submitComment();
	})
	
	console.log('✅ 모든 이벤트 연결 완료!');
});

// ============================================
// 함수: checkLikeStatus()
// 기능: 페이지 로드 시 좋아요 상태 확인
// ============================================
function checkLikeStatus(postId) {
	console.log('🔵 checkLikeStatus() 시작');
	
	$.ajax({
		url: '/post_like_check',
		type: 'GET',
		data: { post_id: postId },
		dataType: 'json',
		success: function(response) {
			if (response.success && response.isLiked) {
				// 이미 좋아요를 누른 상태
				const likeBtn = $('.btn-primary:contains("좋아요")');
				const currentCount = likeBtn.text().match(/\d+/);
				if (currentCount) {
					likeBtn.html('❤️ 좋아요 ' + currentCount[0]);
				}
				console.log('✅ 이미 좋아요를 누른 게시글입니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('❌ 좋아요 상태 확인 오류:', error);
			console.error('❌ 서버 응답:', xhr.responseText);
		}
	});
}

// ============================================
// 함수: toggleLike()
// 기능: 좋아요 토글 (DB 기반)
// ============================================
function toggleLike() {
	console.log('🔵 toggleLike() 함수 시작');
	
	const postId = $('#postData').data('post-id');
	const likeBtn = $('.btn-primary:contains("좋아요")');
	
	$.ajax({
		url: '/post_like',
		type: 'POST',
		data: { post_id: postId },
		dataType: 'json',
		success: function(response) {
			console.log('📡 서버 응답:', response);
			
			if (response.success) {
				// --------------------------------
				// UI 업데이트
				// --------------------------------
				if (response.isLiked) {
					// 좋아요 추가됨 → 빨간 하트
					likeBtn.html('❤️ 좋아요 ' + response.likeCount);
					console.log('✅ 좋아요 추가! 새로운 좋아요 수:', response.likeCount);
				} else {
					// 좋아요 취소됨 → 파란 하트
					likeBtn.html('👍 좋아요 ' + response.likeCount);
					console.log('✅ 좋아요 취소! 새로운 좋아요 수:', response.likeCount);
				}
			} else {
				console.error('❌ 서버 실패:', response.message);
				alert(response.message || '좋아요 처리에 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('❌ AJAX 오류:', error);
			console.error('❌ 응답 상태:', xhr.status);
			console.error('❌ 응답 내용:', xhr.responseText);
			
			if (xhr.status === 401 || xhr.responseText.includes('로그인')) {
				alert('로그인이 필요합니다.');
			} else {
				alert('좋아요 처리 중 오류가 발생했습니다.');
			}
		}
	});
}

// ============================================
// 함수: sharePost()
// 기능: 게시글 공유하기 (URL 복사)
// ============================================
function sharePost() {
	console.log('🔵 sharePost() 시작');
	
	const currentUrl = window.location.href;
	
	navigator.clipboard.writeText(currentUrl)
		.then(function() {
			console.log('✅ URL 복사 성공');
			alert('링크가 복사되었습니다!\n원하는 곳에 붙여넣기(Ctrl+V) 하세요.');
		})
		.catch(function(error) {
			console.error('❌ 복사 실패:', error);
			prompt('링크를 복사하세요 (Ctrl+C):', currentUrl);
		});
}

// ============================================
// 함수: reportPost()
// 기능: 게시글 신고하기
// ============================================
function reportPost() {
	console.log('🔵 reportPost() 시작');
	
	const postId = $('#postData').data('post-id');
	const reason = prompt('신고 이유를 입력하세요:');
	
	if (!reason || reason.trim() === '') {
		console.log('⚠️ 신고 취소');
		alert('신고 이유를 입력해주세요.');
		return;
	}
	
	$.ajax({
		url: '/post_report',
		type: 'POST',
		data: {
			post_id: postId,
			report_reason: reason.trim()
		},
		dataType: 'json',
		success: function(response) {
			console.log('📡 서버 응답:', response);
			if (response.success) {
				alert(response.message || '신고가 접수되었습니다.');
			} else {
				alert(response.message || '신고 처리에 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('❌ 신고 오류:', error);
			alert('신고 처리 중 오류가 발생했습니다.');
		}
	});
}

// ============================================
// 함수: editPost()
// 기능: 게시글 수정하기
// ============================================
function editPost() {
	console.log('🔵 editPost() 시작');
	
	const postId = $('#postData').data('post-id');
	
	$.ajax({
		url: '/post_edit_data',
		type: 'GET',
		data: { post_id: postId },
		dataType: 'json',
		success: function(response) {
			if (response.success) {
				const newTitle = prompt('제목:', response.post.post_title);
				if (!newTitle) return;
				
				const newContent = prompt('내용:', response.post.post_content);
				if (!newContent) return;
				
				updatePost(postId, newTitle, newContent, response.post.post_category);
			} else {
				alert(response.message || '게시글 정보를 불러오는데 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('❌ 조회 오류:', error);
			alert('게시글 정보를 불러오는데 실패했습니다.');
		}
	});
}

// ============================================
// 함수: updatePost()
// 기능: 게시글 수정 내용 전송
// ============================================
function updatePost(postId, title, content, category) {
	$.ajax({
		url: '/post_update',
		type: 'POST',
		data: {
			post_id: postId,
			post_title: title,
			post_content: content,
			post_category: category
		},
		dataType: 'json',
		success: function(response) {
			if (response.success) {
				alert(response.message || '게시글이 수정되었습니다.');
				location.reload();
			} else {
				alert(response.message || '수정에 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('❌ 수정 오류:', error);
			alert('수정 중 오류가 발생했습니다.');
		}
	});
}

// ============================================
// 함수: deletePost()
// 기능: 게시글 삭제하기
// ============================================
function deletePost() {
	if (!confirm('정말 삭제하시겠습니까?\n삭제된 게시글은 복구할 수 없습니다.')) {
		return;
	}
	
	const postId = $('#postData').data('post-id');
	
	$.ajax({
		url: '/post_delete',
		type: 'POST',
		data: { post_id: postId },
		dataType: 'json',
		success: function(response) {
			if (response.success) {
				alert(response.message || '게시글이 삭제되었습니다.');
				window.location.href = '/community';
			} else {
				alert(response.message || '삭제에 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('❌ 삭제 오류:', error);
			alert('삭제 중 오류가 발생했습니다.');
		}
	});
}

// ============================================
// 함수: submitComment()
// 기능: 댓글 작성하기
// ============================================
function submitComment() {
	console.log('🔵 submitComment() 시작');
	
	const formData = $('#commentForm').serialize();
	
	console.log(formData);
	
	$.ajax({
		url: '/comments_insert',
		type: 'POST',
		data: formData,
		dataType: 'json',
		success: function(response) {
			if (response == true || response.success) {
				alert('댓글이 작성되었습니다.');
				location.reload();
			} else {
				alert(response.message || '댓글 작성에 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('❌ 댓글 작성 오류:', error);
			alert('댓글 작성 중 오류가 발생했습니다.');
		}
	});
}


// ============================================
// 함수: editComment()
// 기능: 댓글 수정하기
// ============================================
function editComment(btn) {
	const commentItem = $(btn).closest('.comment-item');
	const commentId = commentItem.data('comment-id');
	const currentContent = commentItem.find('.comment-content').text();
	
	const newContent = prompt('댓글 수정:', currentContent);
	
	if (!newContent || newContent.trim() === '') {
		return;
	}
	
	$.ajax({
		url: '/comments_update',
		type: 'POST',
		data: {
			comments_id: commentId,
			comments_content: newContent.trim()
		},
		dataType: 'json',
		success: function(response) {
			if (response.success) {
				alert('댓글이 수정되었습니다.');
				location.reload();
			} else {
				alert(response.message || '댓글 수정에 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('❌ 댓글 수정 오류:', error);
			alert('댓글 수정 중 오류가 발생했습니다.');
		}
	});
}

// ============================================
// 함수: deleteComment()
// 기능: 댓글 삭제하기
// ============================================
function deleteComment(btn) {
	if (!confirm('댓글을 삭제하시겠습니까?')) {
		return;
	}
	
	const commentItem = $(btn).closest('.comment-item');
	const commentId = commentItem.data('comment-id');
	
	$.ajax({
		url: '/comments_delete',
		type: 'POST',
		data: { comments_id: commentId },
		dataType: 'json',
		success: function(response) {
			if (response.success) {
				alert('댓글이 삭제되었습니다.');
				location.reload();
			} else {
				alert(response.message || '댓글 삭제에 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('❌ 댓글 삭제 오류:', error);
			alert('댓글 삭제 중 오류가 발생했습니다.');
		}
	});
}

// ============================================
// 전역 함수로 등록
// ============================================
window.editPost = editPost;
window.deletePost = deletePost;
window.editComment = editComment;
window.deleteComment = deleteComment;

console.log('✅ minjung_post_detail.js 전체 로드 완료!');