// admin_community_js.js
// 관리자 대시보드 - 커뮤니티 관리 (신고된 게시글)

$(document).ready(function() {

	// 카테고리 섹션 HTML 생성
	//createCategorySection();
	// 페이지 로드 시 신고된 게시글 목록 가져오기
	/*loadReportedPosts();
	// 카테고리 목록 로드
	loadCategories();*/
});


/**
 * 카테고리 목록 로드 (하드코딩)
 */
function loadCategories() {
	// 하드코딩된 카테고리 데이터
	const categories = [
		{ category_id: 1, category_name: '스터디', post_count: 0 },
		{ category_id: 2, category_name: '질문', post_count: 0 },
		{ category_id: 3, category_name: '동아리', post_count: 0 },
		{ category_id: 4, category_name: '맛집', post_count: 0 },
		{ category_id: 5, category_name: '마타', post_count: 0 },
		{ category_id: 6, category_name: '대타', post_count: 0 }
	];

	displayCategories(categories);
}

/**
 * 카테고리 화면에 표시 
 */
function displayCategories(categories) {
	const container = $('.category-list');

	// 기존 내용 제거
	container.empty();

	categories.forEach(function(cat) {
		const item = `
		<div class="category-item">
			<div class="category-info">
				<span class="category-name">${cat.category_name}</span>
				<span class="category-count">게시글${cat.post_count}개</span>
			</div>
			<div class="category-actions">
				<button class="btn btn-sm btn-outline" onclick="editCategory"(${cat.category_id}, '${cat.category_name}')">수정</button>
				<button class="btn btn-sm btn-danger" onclick="deleteCategory"(${cat.category_id},'${cat.category_name}')">삭제</button>
			</div>
		</div>
		`;
		container.append(item);
	})
}

/**
 * 카테고리 추가 (하드코딩 버전)
 */
function addCategory() {
	alert('카테고리 추가 기능은 개발 중입니다.\n현재는 기본 카테고리만 사용 가능합니다.');
}

/**
 * 카테고리 수정 (하드코딩 버전)
 */
function editCategory(categoryId, oldName) {
	alert('카테고리 수정 기능은 개발 중입니다.\n현재는 기본 카테고리만 사용 가능합니다.');
}

/**
 * 카테고리 삭제 (하드코딩 버전)
 */
function deleteCategory(categoryId, categoryName) {
	alert('카테고리 삭제 기능은 개발 중입니다.\n현재는 기본 카테고리만 사용 가능합니다.');
}

/*
신고된 게시글 목록 로드
*/
function loadReportedPosts() {
	$.ajax({
		url: '/admin/reported_posts',
		type: 'GET',
		dataType: 'json',
		success: function(data) {
			console.log('신고된 게시글 데이터:', data);
			displayReportedPosts(data);
		},
		error: function(xhr, status, error) {
			console.error('신고된 게시글 조회 실패:', error);
			alert('신고된 게시글을 불러오는데 실패했습니다.');
		}
	});
}

/**
 * 신고된 게시글 화면에 표시 
 */
function displayReportedPosts(reports) {
	const container = $('.reported-posts');

	// 기존 내용 제거
	container.empty();

	if (!reports || reports.length === 0) {
		container.html('<p style="text-align: center; padding: 20px; color: #666;">신고된 게시글이 없습니다.</p>');

		// 우측 상단 배지도 0으로 업데이트
		$('.card-header .badge-danger').text('0건');
		return;
	}

	// 우측 상단 배지 업데이트
	$('.card-header .badge-danger').text(reports.length + '건');

	// 각 신고 항목 생성
	reports.forEach(function(report) {
		const postItem = createReportedPostItem(report);
		container.append(postitem);
	})
}
/**
 * 신고된 게시글 아이템 생성
 */
function createReportedPostItem(report) {
	// 날짜 포맷팅
	const postDate = formatDate(report.post_date);
	const reportDate = formatDate(report.post_report_date);

	// 카테고리 뱃지 색상 결정
	const badgeClass = getCategoryBadgeClass(report.post_category);

	const html = `
	<div class="post-item reported" data-post-id="${report.post_id}" data-report-id="${report.post_report_id}"> 
		<div class="post-header"
		<span class="badge ${badgeClass}"${report.post_category || '일반'}></span>
		<span class="report-count">신고 ${report.report_count || 1}회</span>
	</div>
	<h3 class="post-title">${escapeHtml(report.post_title)}</h3>
	<div class="post-meta">
		<span>작성자: ${escapeHtml(report.post_nickname)}</span>
		<span>작성일: ${postDate}</span>
		</div>
		<div class="report-reason">
			<strong>신고 이유:</strong> ${escapeHtml(report.post_report_reason)}
		</div>
		<div class="post-actions">
			<button class="btn btn-sm btn-outline" onclick="viewPostDetail(${report.post_id})">상세보기</button>
			<button class="btn btn-sm btn-warning" onclick="warnPost(${report.post_id},${report.post_report_id})">경고</button>
			<button class="btn btn-sm btn-danger" onclick="deleteReportedPost(${report.post_id},${report.post_report_id})">삭제</button>
		</div>
	</div>	
		`;

	return html;
}

/**
 * 카테고리별 배지 색상 클래스 반환
 */
function getCategoryBadgeClass(category) {
	switch (category) {
		case '스터디': return 'badge-primary';
		case '질문': return 'badge-success';
		case '동아리': return 'badge-danger';
		case '맛집': return 'badge-warning';
		case '마타': return 'badge-primary';
		case '대타': return 'badge-success';
		default: return 'badge-secondary';
	}
}

/*
날짜 포맷팅 함수
*/
function formatDate(dateStr) {
	if (!dateStr) return '';

	const date = new Date(dateStr)
	if (isNaN(date.getTime())) return dateStr;

	const year = date.getFullYear();
	const month = String(date.getMonth() + 1).padStart(2, '0');
	const day = String(date.getDate()).padStart(2, '0');

	return `${year}.${month}.${day}`;
}

/**
 * HTML 이스케이프 (XSS 방지)
 */
function escapeHtml(text) {
	if (!text) return '';
	const div = document.createElement('div');
	div.textContent = text;
	return div.innerHTML;
}

/**
 * 게시글 상세보기 - post_detail 페이지로 이동
 */
function viewPostDetail(postId) {
	window.open('/post_detail?post_id=' + postId, '_blank');
}

/**
 * 게시글 경고 처리
 */
function warnPost(postId, reportId) {
	if (!confirm('이 게시글에 경고를 부여하시겠습니까?')) {
		return;
	}

	$.ajax({
		url: '/admin/warn_post',
		type: 'POST',
		data: { post_id: postId },
		dataType: 'json',
		success: function(response) {
			if (response.success) {
				alert(response.message || '경고 처리되었습니다.');
				loadReportedPosts(); // 목록 새로고침
			} else {
				alert(response.message || '경고 처리에 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('경고 처리 오류:', error);
			alert('경고 처리 중 오류가 발생했습니다.');
		}
	});
}

/**
 * 신고된 게시글 삭제
 */
function deleteReportedPost(postId, reportId) {
	if (!confirm('이 게시글을 삭제하시겠습니까?\n삭제된 게시글은 복구할 수 없습니다.')) {
		return;
	}

	$.ajax({
		url: '/admin/delete_reported_post',
		type: 'POST',
		data: { post_id: postId },
		dataType: 'json',
		success: function(response) {
			if (response.success) {
				alert(response.message || '게시글이 삭제되었습니다.');
				loadReportedPosts(); // 목록 새로고침
			} else {
				alert(response.message || '삭제에 실패했습니다.');
			}
		},
		error: function(xhr, status, error) {
			console.error('삭제 오류:', error);
			alert('삭제 중 오류가 발생했습니다.');
		}
	});
}

	/**
	 * 카테고리 관리 섹션 HTML 동적 생성
	 */
	/*function createCategorySection() {
		const html = `
			<div class="card mb-4">
				<div class="card-header">
					<h2>카테고리 관리</h2>
					<button class="btn btn-primary" id="addCategoryBtn" onclick="addCategory()">
						<svg width="16" height="16" viewBox="0 0 24 24" fill="none"
							stroke="currentColor" stroke-width="2">
							<line x1="12" y1="5" x2="12" y2="19"></line>
							<line x1="5" y1="12" x2="19" y2="12"></line>
						</svg>
						카테고리 추가
					</button>
				</div>
				<div class="card-body">
					<div class="category-list">
						<!-- JavaScript로 동적 생성 -->
					</div>
				</div>
			</div>
		`;
		
		$('#categoryManagementSection').html(html); */

// 관리자 대시보드 - 카테고리 전체 목록 가져오기
function createCategorySection() {
	// ajax 로 카테고리 이름, 코드, 카테고리 게시글 개수 등등 
	//alert("FKJ")

	// 기존 목록 초기화
	$("#board-tab .card-body .category-list").empty();

	$.ajax({
		url: '/admin/categories'
		, type: 'GET'
		, dataType: 'json'
		, success: function(result) {

			for (let a of result) {
				let html = `
								<div class="category-item">
									<div class="category-info">
										<span class="category-name" name="${a.POST_CATEGORY}">${a.POST_TITLE}</span> 
										<span class="category-count">게시글 ${a.POST_COUNT}개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline" onclick="editCategory(${a.POST_CATEGORY}, '${a.POST_TITLE}')">수정</button>
										<button class="btn btn-sm btn-danger" onclick="deleteCategory(${a.POST_CATEGORY}, '${a.POST_TITLE}')">삭제</button>
									</div>
								</div>
						`;

				$("#board-tab .card-body .category-list").append(html);
			}
		},
		error: function() {
			alert('카테고리 목록을 불러오지 못했습니다.');
		}
	});
}

/**
 * 카테고리 추가
 */
function addCategory() {
	alert('카테고리 추가 기능은 개발 중입니다.');
}

/**
 * 카테고리 수정
 */
function editCategory(categoryId, oldName) {
	alert('카테고리 수정 기능은 개발 중입니다.');
}

/**
 * 카테고리 삭제
 */
function deleteCategory(categoryId, categoryName) {
	alert('카테고리 삭제 기능은 개발 중입니다.');
}


/* ===============================
   신고된 게시글 관련
================================ */

/**
 * 신고된 게시글 목록 로드
 */
function loadReportedPosts() {
	$.ajax({
		url: '/admin/reported_posts',
		type: 'GET',
		dataType: 'json',
		success: function(data) {
			displayReportedPosts(data);
		},
		error: function() {
			alert('신고된 게시글을 불러오는데 실패했습니다.');
		}
	});
}

/**
 * 신고된 게시글 화면 표시
 */
function displayReportedPosts(reports) {

	const container = $('.reported-posts');
	container.empty();

	if (!reports || reports.length === 0) {
		container.html('<p style="text-align:center;">신고된 게시글이 없습니다.</p>');
		$('.card-header .badge-danger').text('0건');
		return;
	}

	$('.card-header .badge-danger').text(reports.length + '건');

	reports.forEach(function(report) {
		container.append(createReportedPostItem(report));
	});
}

/**
 * 신고된 게시글 아이템 생성
 */
function createReportedPostItem(report) {

	const postDate = formatDate(report.post_date);
	const badgeClass = getCategoryBadgeClass(report.post_category);

	return `
					        <div class="post-item reported">
					            <div class="post-header">
					                <span class="badge ${badgeClass}">
					                    ${report.post_category || '일반'}
					                </span>
					                <span class="report-count">신고 ${report.report_count || 1}회</span>
					            </div>

					            <h3 class="post-title">${escapeHtml(report.post_title)}</h3>

					            <div class="post-meta">
					                <span>작성자: ${escapeHtml(report.post_nickname)}</span>
					                <span>작성일: ${postDate}</span>
					            </div>

					            <div class="report-reason">
					                <strong>신고 이유:</strong>
					                ${escapeHtml(report.post_report_reason)}
					            </div>

					            <div class="post-actions">
					                <button class="btn btn-sm btn-outline"
					                    onclick="viewPostDetail(${report.post_id})">상세보기</button>
					                <button class="btn btn-sm btn-warning"
					                    onclick="warnPost(${report.post_id}, ${report.post_report_id})">경고</button>
					                <button class="btn btn-sm btn-danger"
					                    onclick="deleteReportedPost(${report.post_id}, ${report.post_report_id})">삭제</button>
					            </div>
					        </div>
					    `;
}


/* ===============================
   공통 유틸
================================ */

function getCategoryBadgeClass(category) {
	switch (category) {
		case '스터디': return 'badge-primary';
		case '질문': return 'badge-success';
		case '동아리': return 'badge-danger';
		case '맛집': return 'badge-warning';
		default: return 'badge-secondary';
	}
}

function formatDate(dateStr) {
	if (!dateStr) return '';
	const date = new Date(dateStr);
	if (isNaN(date)) return dateStr;

	return `${date.getFullYear()}.${String(date.getMonth() + 1).padStart(2, '0')}.${String(date.getDate()).padStart(2, '0')}`;
}

function escapeHtml(text) {
	if (!text) return '';
	const div = document.createElement('div');
	div.textContent = text;
	return div.innerHTML;
}

function viewPostDetail(postId) {
	window.open('/post_detail?post_id=' + postId, '_blank');
}

function warnPost(postId) {
	alert('경고 처리 (구현 예정)');
}

function deleteReportedPost(postId) {
	alert('삭제 처리 (구현 예정)');
}

// 전역 함수로 등록
window.addCategory = addCategory;
window.editCategory = editCategory;
window.deleteCategory = deleteCategory;