<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!-- JSTL core 라이브러리 설정 -->
<%@ taglib prefix='c' uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	
	<title>관리자 대시보드 - CampUS</title>
	
	<link rel="stylesheet" href="/css/common.css">
	<link rel="stylesheet" href="/css/styles.css">
	<link rel="stylesheet" href="/css/admin_dashboard_style.css">
	
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
	<script type="text/javascript" src="/js/hyeyoonJS/admin_dashboard_js.js"></script>
</head>


<body>
	<header class="header">
		<div class="header-content">
			<a href="admin-dashboard.jsp" class="logo">CampUS</a>
			<nav>
				<ul class="nav-menu">
					<li></li>
				</ul>
			</nav>
			<div class="user-menu">
				<div class="user-info">
					<div class="user-name">학사지원팀</div>
					<div class="user-role">관리자</div>
				</div>
				<a href="login.jsp" class="btn btn-outline">로그아웃</a>
			</div>
		</div>
	</header>

	<main class="main-content">
		<div class="container">
			<div class="page-header">
				<h1 class="page-title">관리자 대시보드</h1>
				<p class="page-description">학사 관리 시스템</p>
			</div>

			<div class="grid grid-4">
				<div class="card">
					<div class="stat-card">
						<div class="stat-icon primary">👥</div>
						<div>
							<div class="stat-value">1,234</div>
							<div class="stat-label">전체 학생</div>
						</div>
					</div>
				</div>

				<div class="card">
					<div class="stat-card">
						<div class="stat-icon danger">📄</div>
						<div>
							<div class="stat-value">23</div>
							<div class="stat-label">대기 중인 승인</div>
						</div>
					</div>
				</div>

				<div class="card">
					<div class="stat-card">
						<div class="stat-icon warning">📚</div>
						<div>
							<div class="stat-value">156</div>
							<div class="stat-label">개설 강의</div>
						</div>
					</div>
				</div>

				<div class="card">
					<div class="stat-card">
						<div class="stat-icon success">✓</div>
						<div>
							<div class="stat-value">89</div>
							<div class="stat-label">오늘 처리 완료</div>
						</div>
					</div>
				</div>
			</div>

			<div class="tabs">
				<ul class="tab-list">
					<li><button class="tab-button active"
							onclick="showTab('approval')">승인 관리</button></li>
					<li><button class="tab-button" onclick="showTab('student')">학생정보
							수정</button></li>
					<li><button class="tab-button" onclick="showTab('semester')">개설강의
							관리</button></li>
					<li><button class="tab-button" onclick="showTab('board')">커뮤니티
							관리</button></li>
					<li><button class="tab-button" onclick="showTab('stats')">통계
							대시보드</button></li>
				</ul>
			</div>

			<div id="approval-tab" class="tab-content active">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">승인 대기 목록</h3>
						<p class="card-description">교수 승인 요청 및 학생 서류 처리</p>
					</div>

					<div class="approval-item">
						<div class="approval-header">
							<div class="approval-info">
								<h4>홍길동 - 출석 인정 요청</h4>
								<div class="approval-meta">
									<span>20210001 · 컴퓨터공학과</span> <span style="margin-left: 12px;">데이터베이스
										(김교수)</span> <span style="margin-left: 12px;">2024.01.10 결석</span>
								</div>
							</div>
						</div>
						<div class="approval-reason">
							<strong>교수 승인 사유:</strong> 병원 진료로 인한 결석. 진료확인서 제출 완료.
						</div>
						<div class="document-preview">📄 진료확인서.pdf</div>
						<div class="approval-actions" style="margin-top: 16px;">
							<button class="btn btn-primary">출석 처리 승인</button>
							<button class="btn btn-outline">반려</button>
						</div>
					</div>

					<div class="approval-item">
						<div class="approval-header">
							<div class="approval-info">
								<h4>김철수 - 휴학 신청</h4>
								<div class="approval-meta">
									<span>20210002 · 전자공학과</span> <span style="margin-left: 12px;">지도교수:
										이교수</span> <span style="margin-left: 12px;">2024.01.14</span>
								</div>
							</div>
						</div>
						<div class="approval-reason">
							<strong>휴학 사유:</strong> 가정 사정으로 인한 휴학 신청
						</div>
						<div class="document-preview">📄 휴학신청서.pdf</div>
						<div class="approval-actions" style="margin-top: 16px;">
							<button class="btn btn-primary">휴학 승인</button>
							<button class="btn btn-outline">반려</button>
						</div>
					</div>

					<div class="approval-item">
						<div class="approval-header">
							<div class="approval-info">
								<h4>이영희 - 복학 신청</h4>
								<div class="approval-meta">
									<span>20200015 · 기계공학과</span> <span style="margin-left: 12px;">지도교수:
										박교수</span> <span style="margin-left: 12px;">2024.01.13</span>
								</div>
							</div>
						</div>
						<div class="approval-reason">
							<strong>복학 사유:</strong> 휴학 기간 종료로 인한 복학 신청
						</div>
						<div class="document-preview">📄 복학신청서.pdf</div>
						<div class="approval-actions" style="margin-top: 16px;">
							<button class="btn btn-primary">복학 승인</button>
							<button class="btn btn-outline">반려</button>
						</div>
					</div>
				</div>
			</div>

			<div id="student-tab" class="tab-content">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">학생 정보 검색</h3>
					</div>
					<div class="form-group">
						<input type="text" class="form-input" placeholder="학번 또는 이름으로 검색">
					</div>
					<button type="button" class="btn btn-primary">검색하기</button>
				</div>

				<div class="card">
					<div class="card-header">
						<h3 class="card-title">학생 정보 수정</h3>
					</div>
					<form>
						<div class="grid grid-2">
							<div class="form-group">
								<label class="form-label">학번</label> 
								<input type="text"
									class="form-input" name="student_id" value="20210001" readonly
								>
							</div>
							<div class="form-group">
								<label class="form-label">이름</label> 
								<input type="text"
									class="form-input" name="student_name" value="홍길동"
								>
							</div>
							<div class="form-group">
								<label class="form-label">학과</label> 
								<select class="form-select" name="major_id">
									<option>컴퓨터공학과</option>
									<option>전자공학과</option>
									<option>기계공학과</option>
								</select>
							</div>
							<div class="form-group">
								<label class="form-label">학년</label> 
								<select class="form-select" name="student_ay">
									<option>1학년</option>
									<option>2학년</option>
									<option selected>3학년</option>
									<option>4학년</option>
								</select>
							</div>
							<div class="form-group">
								<label class="form-label">재학 상태</label> 
								<select class="form-select" name="student_condition">
									<option selected>재학</option>
									<option>휴학</option>
									<option>졸업</option>
									<option>자퇴</option>
								</select>
							</div>
							<div class="form-group">
								<label class="form-label">전화번호</label> 
								<input type="tel"
									class="form-input" name="student_phone" value="010-1234-5678">
							</div>
						</div>
						<button type="submit" class="btn btn-primary">저장하기</button>
					</form>
				</div>
			</div>





			<!-- 학기 선택 및 통계 -->
			<div id="semester-tab" class="tab-content">
				<div class="semester-header">
					<div class="semester-selector">
						<label for="semesterSelect">학기 선택</label> <select
							id="semesterSelect" class="form-select">
							<option value="2024-1">2024학년도 1학기</option>
							<option value="2024-2">2024학년도 2학기</option>
							<option value="2025-1">2025학년도 1학기</option>
						</select>
					</div>
					<div class="semester-stats">
						<div class="stat-course-card">
							<div class="stat-label">개설 강의</div>
							<div class="stat-value">156개</div>
						</div>
						<div class="stat-course-card">
							<div class="stat-label">전공필수</div>
							<div class="stat-value">45개</div>
						</div>
						<div class="stat-course-card">
							<div class="stat-label">전공선택</div>
							<div class="stat-value">68개</div>
						</div>
						<div class="stat-course-card">
							<div class="stat-label">교양</div>
							<div class="stat-value">43개</div>
						</div>
					</div>
				</div>

				<!-- 강의 개설 버튼 및 필터 -->
				<div class="card mb-4">
					<div class="card-header">
						<h2>강의 목록</h2>
						<div class="header-actions">
							<button class="btn btn-outline" id="importCourseBtn">
								<svg width="16" height="16" viewBox="0 0 24 24" fill="none"
									stroke="currentColor" stroke-width="2">
                  <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                  <polyline points="7 10 12 15 17 10"></polyline>
                  <line x1="12" y1="15" x2="12" y2="3"></line>
                </svg>
								엑셀 가져오기
							</button>
							<button class="btn btn-primary" id="addCourseBtn">
								<svg width="16" height="16" viewBox="0 0 24 24" fill="none"
									stroke="currentColor" stroke-width="2">
                  <line x1="12" y1="5" x2="12" y2="19"></line>
                  <line x1="5" y1="12" x2="19" y2="12"></line>
                </svg>
								강의 개설
							</button>
						</div>
					</div>
					<div class="card-body">
						<!-- 필터 영역 -->
						<div class="filter-section">
							<div class="filter-group">
								<label>학과</label> <select class="form-select">
									<option value="">전체</option>
									<option value="computer">컴퓨터공학과</option>
									<option value="electric">전자공학과</option>
									<option value="mechanical">기계공학과</option>
									<option value="business">경영학과</option>
								</select>
							</div>
							<div class="filter-group">
								<label>구분</label> <select class="form-select">
									<option value="">전체</option>
									<option value="major-required">전공필수</option>
									<option value="major-elective">전공선택</option>
									<option value="general">교양</option>
								</select>
							</div>
							<div class="filter-group">
								<label>학년</label> <select class="form-select">
									<option value="">전체</option>
									<option value="1">1학년</option>
									<option value="2">2학년</option>
									<option value="3">3학년</option>
									<option value="4">4학년</option>
								</select>
							</div>
							<div class="filter-group">
								<label>검색</label> <input type="text" class="form-input"
									placeholder="강의명, 교수명, 강의코드">
							</div>
							<button class="btn btn-outline">초기화</button>
						</div>

						<!-- 강의 목록 테이블 -->
						<div class="table-wrapper">
							<table class="data-table">
								<thead>
									<tr>
										<th><input type="checkbox" id="selectAll"></th>
										<th>강의코드</th>
										<th>강의명</th>
										<th>교수</th>
										<th>학과</th>
										<th>구분</th>
										<th>학점</th>
										<th>정원</th>
										<th>시간</th>
										<th>강의실</th>
										<th>상태</th>
										<th>관리</th>
									</tr>
								</thead>
								<tbody>
									<tr>
										<td><input type="checkbox"></td>
										<td>CS301</td>
										<td>데이터베이스</td>
										<td>김교수</td>
										<td>컴퓨터공학과</td>
										<td><span class="badge badge-primary">전공필수</span></td>
										<td>3</td>
										<td>45/50</td>
										<td>월/수 09:00-10:30</td>
										<td>공학관 301</td>
										<td><span class="status-badge status-active">개설</span></td>
										<td>
											<button class="btn btn-sm btn-outline">수정</button>
											<button class="btn btn-sm btn-danger">삭제</button>
										</td>
									</tr>
									<tr>
										<td><input type="checkbox"></td>
										<td>CS302</td>
										<td>알고리즘</td>
										<td>이교수</td>
										<td>컴퓨터공학과</td>
										<td><span class="badge badge-primary">전공필수</span></td>
										<td>3</td>
										<td>38/45</td>
										<td>화/목 11:00-12:30</td>
										<td>공학관 205</td>
										<td><span class="status-badge status-active">개설</span></td>
										<td>
											<button class="btn btn-sm btn-outline">수정</button>
											<button class="btn btn-sm btn-danger">삭제</button>
										</td>
									</tr>
									<tr>
										<td><input type="checkbox"></td>
										<td>CS303</td>
										<td>웹프로그래밍</td>
										<td>박교수</td>
										<td>컴퓨터공학과</td>
										<td><span class="badge badge-secondary">전공선택</span></td>
										<td>3</td>
										<td>42/50</td>
										<td>월/금 14:00-15:30</td>
										<td>정보관 401</td>
										<td><span class="status-badge status-active">개설</span></td>
										<td>
											<button class="btn btn-sm btn-outline">수정</button>
											<button class="btn btn-sm btn-danger">삭제</button>
										</td>
									</tr>
									<tr>
										<td><input type="checkbox"></td>
										<td>CS304</td>
										<td>인공지능</td>
										<td>최교수</td>
										<td>컴퓨터공학과</td>
										<td><span class="badge badge-secondary">전공선택</span></td>
										<td>3</td>
										<td>0/40</td>
										<td>화/목 14:00-15:30</td>
										<td>공학관 501</td>
										<td><span class="status-badge status-pending">대기</span></td>
										<td>
											<button class="btn btn-sm btn-outline">수정</button>
											<button class="btn btn-sm btn-danger">삭제</button>
										</td>
									</tr>
									<tr>
										<td><input type="checkbox"></td>
										<td>GE101</td>
										<td>대학영어</td>
										<td>정교수</td>
										<td>교양학부</td>
										<td><span class="badge badge-tertiary">교양</span></td>
										<td>2</td>
										<td>50/50</td>
										<td>수 13:00-14:50</td>
										<td>인문관 201</td>
										<td><span class="status-badge status-full">마감</span></td>
										<td>
											<button class="btn btn-sm btn-outline">수정</button>
											<button class="btn btn-sm btn-danger">삭제</button>
										</td>
									</tr>
								</tbody>
							</table>
						</div>

						<!-- 일괄 작업 버튼 -->
						<div class="bulk-actions">
							<button class="btn btn-outline">선택 항목 삭제</button>
							<button class="btn btn-outline">선택 항목 복사</button>
							<button class="btn btn-outline">엑셀 다운로드</button>
						</div>
					</div>
				</div>


				<!-- 강의 개설 모달 -->
				<div class="modal" id="courseModal">
					<div class="modal-content modal-large">
						<div class="modal-header">
							<h2>강의 개설</h2>
							<button class="modal-close">&times;</button>
						</div>
						<div class="modal-body">
							<form class="course-form">
								<div class="form-row">
									<div class="form-group">
										<label>강의코드 <span class="required">*</span></label> <input
											type="text" class="form-input" placeholder="예: CS301"
											required>
									</div>
									<div class="form-group">
										<label>강의명 <span class="required">*</span></label> <input
											type="text" class="form-input" placeholder="강의명을 입력하세요"
											required>
									</div>
								</div>

								<div class="form-row">
									<div class="form-group">
										<label>학과 <span class="required">*</span></label> <select
											class="form-select" required>
											<option value="">선택하세요</option>
											<option value="computer">컴퓨터공학과</option>
											<option value="electric">전자공학과</option>
											<option value="mechanical">기계공학과</option>
											<option value="business">경영학과</option>
										</select>
									</div>
									<div class="form-group">
										<label>담당교수 <span class="required">*</span></label> <select
											class="form-select" required>
											<option value="">선택하세요</option>
											<option value="kim">김교수</option>
											<option value="lee">이교수</option>
											<option value="park">박교수</option>
											<option value="choi">최교수</option>
										</select>
									</div>
								</div>

								<div class="form-row">
									<div class="form-group">
										<label>구분 <span class="required">*</span></label> <select
											class="form-select" required>
											<option value="">선택하세요</option>
											<option value="major-required">전공필수</option>
											<option value="major-elective">전공선택</option>
											<option value="general">교양</option>
										</select>
									</div>
									<div class="form-group">
										<label>학점 <span class="required">*</span></label> <select
											class="form-select" required>
											<option value="">선택하세요</option>
											<option value="1">1학점</option>
											<option value="2">2학점</option>
											<option value="3">3학점</option>
											<option value="4">4학점</option>
										</select>
									</div>
									<div class="form-group">
										<label>정원 <span class="required">*</span></label> <input
											type="number" class="form-input" placeholder="예: 50" min="1"
											required>
									</div>
								</div>

								<div class="form-row">
									<div class="form-group">
										<label>대상학년 <span class="required">*</span></label> <select
											class="form-select" required>
											<option value="">선택하세요</option>
											<option value="1">1학년</option>
											<option value="2">2학년</option>
											<option value="3">3학년</option>
											<option value="4">4학년</option>
											<option value="all">전체</option>
										</select>
									</div>
									<div class="form-group">
										<label>강의실 <span class="required">*</span></label> <input
											type="text" class="form-input" placeholder="예: 공학관 301"
											required>
									</div>
								</div>

								<div class="form-group">
									<label>강의시간 <span class="required">*</span></label>
									<div class="time-selector">
										<select class="form-select">
											<option value="">요일 선택</option>
											<option value="mon">월요일</option>
											<option value="tue">화요일</option>
											<option value="wed">수요일</option>
											<option value="thu">목요일</option>
											<option value="fri">금요일</option>
										</select> <input type="time" class="form-input" placeholder="시작시간">
										<span>~</span> <input type="time" class="form-input"
											placeholder="종료시간">
										<button type="button" class="btn btn-outline btn-sm">추가</button>
									</div>
									<div class="selected-times">
										<span class="time-tag">월 09:00-10:30
											<button type="button">&times;</button>
										</span> <span class="time-tag">수 09:00-10:30
											<button type="button">&times;</button>
										</span>
									</div>
								</div>

								<div class="form-group">
									<label>강의계획서</label>
									<div class="file-upload">
										<input type="file" id="syllabusFile" accept=".pdf,.doc,.docx">
										<label for="syllabusFile" class="file-upload-label"> <svg
												width="20" height="20" viewBox="0 0 24 24" fill="none"
												stroke="currentColor" stroke-width="2">
		                  <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
		                  <polyline points="17 8 12 3 7 8"></polyline>
		                  <line x1="12" y1="3" x2="12" y2="15"></line>
		                </svg> 파일 선택
										</label> <span class="file-name">선택된 파일 없음</span>
									</div>
								</div>

								<div class="form-group">
									<label>강의 설명</label>
									<textarea class="form-textarea" rows="4"
										placeholder="강의에 대한 간단한 설명을 입력하세요"></textarea>
								</div>
							</form>
						</div>
						<div class="modal-footer">
							<button class="btn btn-outline">취소</button>
							<button class="btn btn-primary">개설하기</button>
						</div>
					</div>
				</div>

				<!-- 엑셀 가져오기 모달 -->
				<div class="modal" id="excelModal">
					<div class="modal-content">
						<div class="modal-header">
							<h2>엑셀 파일 가져오기</h2>
							<button class="modal-close">&times;</button>
						</div>
						<div class="modal-body">
							<div class="import-guide">
								<h3>가져오기 안내</h3>
								<ul>
									<li>엑셀 파일(.xlsx, .xls)만 업로드 가능합니다.</li>
									<li>첫 번째 행은 헤더로 인식됩니다.</li>
									<li>필수 컬럼: 강의코드, 강의명, 교수, 학과, 구분, 학점, 정원</li>
									<li>최대 500개의 강의를 한 번에 가져올 수 있습니다.</li>
								</ul>
								<button class="btn btn-outline btn-sm">
									<svg width="16" height="16" viewBox="0 0 24 24" fill="none"
										stroke="currentColor" stroke-width="2">
		              <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
		              <polyline points="7 10 12 15 17 10"></polyline>
		              <line x1="12" y1="15" x2="12" y2="3"></line>
		            </svg>
									템플릿 다운로드
								</button>
							</div>
							<div class="file-upload-area">
								<input type="file" id="excelFile" accept=".xlsx,.xls"> <label
									for="excelFile" class="file-upload-area-label"> <svg
										width="48" height="48" viewBox="0 0 24 24" fill="none"
										stroke="currentColor" stroke-width="2">
		              <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
		              <polyline points="17 8 12 3 7 8"></polyline>
		              <line x1="12" y1="3" x2="12" y2="15"></line>
		            </svg>
									<p>파일을 드래그하거나 클릭하여 선택하세요</p> <span class="file-types">지원
										형식: .xlsx, .xls</span>
								</label>
							</div>
						</div>
						<div class="modal-footer">
							<button class="btn btn-outline">취소</button>
							<button class="btn btn-primary">가져오기</button>
						</div>
					</div>
				</div>


			</div>





			<div id="board-tab" class="tab-content">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">커뮤니티 관리</h3>
						<p class="card-description">신고된 게시글 및 댓글 관리</p>
					</div>

					<!-- 카테고리 관리 섹션 -->
					<div class="card mb-4">
						<div class="card-header">
							<h2>카테고리 관리</h2>
							<button class="btn btn-primary" id="addCategoryBtn">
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
								<div class="category-item">
									<div class="category-info">
										<span class="category-name">스터디</span> <span
											class="category-count">게시글 45개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name">질문</span> <span
											class="category-count">게시글 78개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name">동아리</span> <span
											class="category-count">게시글 32개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name">맛집</span> <span
											class="category-count">게시글 56개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name">장터</span> <span
											class="category-count">게시글 23개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name">익명게시판</span> <span
											class="category-count">게시글 89개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
							</div>
						</div>
					</div>

					<!-- 신고된 게시글 관리 -->
					<div class="card mb-4">
						<div class="card-header">
							<h2>신고된 게시글</h2>
							<span class="badge badge-danger">3건</span>
						</div>
						<div class="card-body">
							<div class="reported-posts">
								<div class="post-item reported">
									<div class="post-header">
										<span class="badge badge-secondary">스터디</span> <span
											class="report-count">신고 5회</span>
									</div>
									<h3 class="post-title">부적절한 내용이 포함된 게시글</h3>
									<div class="post-meta">
										<span>작성자: 익명</span> <span>작성일: 2024.01.15</span>
									</div>
									<div class="post-actions">
										<button class="btn btn-sm btn-outline">상세보기</button>
										<button class="btn btn-sm btn-warning">경고</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="post-item reported">
									<div class="post-header">
										<span class="badge badge-secondary">질문</span> <span
											class="report-count">신고 3회</span>
									</div>
									<h3 class="post-title">스팸성 게시글</h3>
									<div class="post-meta">
										<span>작성자: 홍길동</span> <span>작성일: 2024.01.14</span>
									</div>
									<div class="post-actions">
										<button class="btn btn-sm btn-outline">상세보기</button>
										<button class="btn btn-sm btn-warning">경고</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
							</div>
						</div>
					</div>

					<!-- 전체 게시글 관리 -->
					<div class="card">
						<div class="card-header">
							<h2>전체 게시글 관리</h2>
							<div class="search-box">
								<input type="text" placeholder="게시글 검색..." class="form-input">
								<button class="btn btn-outline">검색</button>
							</div>
						</div>
						<div class="card-body">
							<table class="data-table">
								<thead>
									<tr>
										<th>카테고리</th>
										<th>제목</th>
										<th>작성자</th>
										<th>작성일</th>
										<th>조회수</th>
										<th>관리</th>
									</tr>
								</thead>
								<tbody>
									<tr>
										<td><span class="badge badge-secondary">스터디</span></td>
										<td>중간고사 스터디 모집합니다</td>
										<td>홍길동</td>
										<td>2024.01.15</td>
										<td>156</td>
										<td>
											<button class="btn btn-sm btn-outline">보기</button>
											<button class="btn btn-sm btn-danger">삭제</button>
										</td>
									</tr>
									<tr>
										<td><span class="badge badge-secondary">맛집</span></td>
										<td>공학관 카페 추천해주세요</td>
										<td>김철수</td>
										<td>2024.01.15</td>
										<td>203</td>
										<td>
											<button class="btn btn-sm btn-outline">보기</button>
											<button class="btn btn-sm btn-danger">삭제</button>
										</td>
									</tr>
									<tr>
										<td><span class="badge badge-secondary">질문</span></td>
										<td>알고리즘 과제 질문있어요</td>
										<td>이영희</td>
										<td>2024.01.14</td>
										<td>89</td>
										<td>
											<button class="btn btn-sm btn-outline">보기</button>
											<button class="btn btn-sm btn-danger">삭제</button>
										</td>
									</tr>
								</tbody>
							</table>
						</div>
					</div>

				</div>
			</div>

			<!-- <div id="stats-tab" class="tab-content">
				<div class="grid grid-2">
					<div class="card">
						<div class="card-header">
							<h3 class="card-title">학과별 학생 분포</h3>
						</div>
						<div class="bar-chart-container">
							<div class="bar-chart-bar-wrapper">
								<div class="bar-chart-bar" style="height: 80%;">
									<span class="bar-chart-bar-value">342</span> <span
										class="bar-chart-bar-label">컴퓨터</span>
								</div>
								<div class="bar-chart-bar" style="height: 70%;">
									<span class="bar-chart-bar-value">298</span> <span
										class="bar-chart-bar-label">전자</span>
								</div>
								<div class="bar-chart-bar" style="height: 65%;">
									<span class="bar-chart-bar-value">276</span> <span
										class="bar-chart-bar-label">기계</span>
								</div>
								<div class="bar-chart-bar" style="height: 75%;">
									<span class="bar-chart-bar-value">318</span> <span
										class="bar-chart-bar-label">경영</span>
								</div>
							</div>
						</div>
					</div>

					<div class="card">
						<div class="card-header">
							<h3 class="card-title">학기 개설 강의 수</h3>
						</div>
						
						<div class="bar-chart-container">
							<div class="bar-chart-bar-wrapper">
								<div class="bar-chart-bar" style="height: 70%;">
									<span class="bar-chart-bar-value">120</span> <span
										class="bar-chart-bar-label">2023-1</span>
								</div>
								<div class="bar-chart-bar" style="height: 85%;">
									<span class="bar-chart-bar-value">145</span> <span
										class="bar-chart-bar-label">2023-2</span>
								</div>
								<div class="bar-chart-bar" style="height: 90%;">
									<span class="bar-chart-bar-value">156</span> <span
										class="bar-chart-bar-label">2024-1</span>
								</div>
							</div>
						</div>
						
					</div>

					<div class="card" style="grid-column: span 2;">
						<div class="card-header">
							<h3 class="card-title">전공별 학생 평균 성적 (학년별)</h3>
						</div>
						<table class="table">
							<thead>
								<tr>
									<th>학과</th>
									<th>1학년</th>
									<th>2학년</th>
									<th>3학년</th>
									<th>4학년</th>
								</tr>
							</thead>
							<tbody>
								<tr>
									<td>컴퓨터공학과</td>
									<td>3.5</td>
									<td>3.6</td>
									<td>3.7</td>
									<td>3.8</td>
								</tr>
								<tr>
									<td>전자공학과</td>
									<td>3.4</td>
									<td>3.5</td>
									<td>3.6</td>
									<td>3.7</td>
								</tr>
								<tr>
									<td>기계공학과</td>
									<td>3.3</td>
									<td>3.4</td>
									<td>3.5</td>
									<td>3.6</td>
								</tr>
								<tr>
									<td>경영학과</td>
									<td>3.6</td>
									<td>3.7</td>
									<td>3.8</td>
									<td>3.9</td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</div> -->
			
			<div id="stats-tab" class="tab-content">
				  <div class="grid grid-2">
				    
				    <!-- 1. 학과별 학생 분포 (가로 스크롤) -->
				    <div class="card">
				      <div class="card-header">
				        <h3 class="card-title">학과별 학생 분포</h3>
				      </div>
				      <div class="bar-chart-container" data-chart-type="department">
				        <div class="bar-chart-bar-wrapper" id="deptChart">
				        	<c:forEach var="m" items="${mts}">
				        		<div class="bar-chart-bar" style="height: 70%;">
									<span class="bar-chart-bar-value">${m.TOTAL_MEMBER}</span> 
									<span class="bar-chart-bar-label">전자</span>
								</div>
				        	</c:forEach>
				          <!-- <div class="bar-chart-bar" style="height: 80%;">
									<span class="bar-chart-bar-value">342</span> <span
										class="bar-chart-bar-label">컴퓨터</span>
								</div>
								<div class="bar-chart-bar" style="height: 70%;">
									<span class="bar-chart-bar-value">298</span> <span
										class="bar-chart-bar-label">전자</span>
								</div>
								<div class="bar-chart-bar" style="height: 65%;">
									<span class="bar-chart-bar-value">276</span> <span
										class="bar-chart-bar-label">기계</span>
								</div>
								<div class="bar-chart-bar" style="height: 75%;">
									<span class="bar-chart-bar-value">318</span> <span
										class="bar-chart-bar-label">경영</span>
								</div>
								<div class="bar-chart-bar" style="height: 80%;">
									<span class="bar-chart-bar-value">342</span> <span
										class="bar-chart-bar-label">컴퓨터</span>
								</div>
								<div class="bar-chart-bar" style="height: 70%;">
									<span class="bar-chart-bar-value">298</span> <span
										class="bar-chart-bar-label">전자</span>
								</div>
								<div class="bar-chart-bar" style="height: 65%;">
									<span class="bar-chart-bar-value">276</span> <span
										class="bar-chart-bar-label">기계</span>
								</div>
								<div class="bar-chart-bar" style="height: 75%;">
									<span class="bar-chart-bar-value">318</span> <span
										class="bar-chart-bar-label">경영경영경영경영경영경영경영</span>
								</div> -->
				        </div>
				      </div>
				    </div>
				
				    <!-- 2. 학기 개설 강의 수 (가로 스크롤) -->
				    <div class="card">
				      <div class="card-header">
				        <h3 class="card-title">학기 개설 강의 수</h3>
				      </div>
				      <div class="bar-chart-container" data-chart-type="semester">
				        <div class="bar-chart-bar-wrapper" id="semesterChart">
				          <!-- JS로 동적 생성 -->
				          <div class="bar-chart-bar" style="height: 70%;">
									<span class="bar-chart-bar-value">120</span> <span
										class="bar-chart-bar-label">2023-1</span>
							</div>
							<div class="bar-chart-bar" style="height: 85%;">
								<span class="bar-chart-bar-value">145</span> <span
									class="bar-chart-bar-label">2023-2</span>
							</div>
							<div class="bar-chart-bar" style="height: 90%;">
								<span class="bar-chart-bar-value">156</span> <span
									class="bar-chart-bar-label">2024-1</span>
							</div>
							<div class="bar-chart-bar" style="height: 70%;">
								<span class="bar-chart-bar-value">120</span> <span
									class="bar-chart-bar-label">2023-1</span>
							</div>
							<div class="bar-chart-bar" style="height: 85%;">
								<span class="bar-chart-bar-value">145</span> <span
									class="bar-chart-bar-label">2023-2</span>
							</div>
							<div class="bar-chart-bar" style="height: 90%;">
								<span class="bar-chart-bar-value">156</span> <span
									class="bar-chart-bar-label">2024-1</span>
							</div>
							<div class="bar-chart-bar" style="height: 70%;">
									<span class="bar-chart-bar-value">120</span> <span
										class="bar-chart-bar-label">2023-1</span>
								</div>
								<div class="bar-chart-bar" style="height: 85%;">
									<span class="bar-chart-bar-value">145</span> <span
										class="bar-chart-bar-label">2023-2</span>
								</div>
								<div class="bar-chart-bar" style="height: 90%;">
									<span class="bar-chart-bar-value">156</span> <span
										class="bar-chart-bar-label">2024-1</span>
								</div>
				        </div>
				      </div>
				    </div>
				
				    <!-- 3. 전공별 학생 평균 성적 (테이블은 그대로) -->
				    <div class="card" style="grid-column: span 2;">
				      <div class="card-header">
				        <h3 class="card-title">전공별 학생 평균 성적 (학년별)</h3>
				      </div>
				      <table class="table" id="gradeTable">
				        <!-- JS로 동적 생성 또는 JSP 데이터 바인딩 -->
				        <thead>
								<tr>
									<th>학과</th>
									<th>1학년</th>
									<th>2학년</th>
									<th>3학년</th>
									<th>4학년</th>
								</tr>
							</thead>
							<tbody>
								<tr>
									<td>컴퓨터공학과</td>
									<td>3.5</td>
									<td>3.6</td>
									<td>3.7</td>
									<td>3.8</td>
								</tr>
								<tr>
									<td>전자공학과</td>
									<td>3.4</td>
									<td>3.5</td>
									<td>3.6</td>
									<td>3.7</td>
								</tr>
								<tr>
									<td>기계공학과</td>
									<td>3.3</td>
									<td>3.4</td>
									<td>3.5</td>
									<td>3.6</td>
								</tr>
								<tr>
									<td>경영학과</td>
									<td>3.6</td>
									<td>3.7</td>
									<td>3.8</td>
									<td>3.9</td>
								</tr>
							</tbody>
				      </table>
				    </div>
				  </div>
				</div>
							
		</div>
	</main>

</body>
</html>
