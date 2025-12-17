<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!-- JSTL core 라이브러리 설정 -->
<%@ taglib prefix='c' uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>관리자 대시보드 - CampUS</title>

<link rel="stylesheet" href="/css/common.css">
<link rel="stylesheet" href="/css/styles.css">
<link rel="stylesheet" href="/css/admin_dashboard_style.css">

<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script type="text/javascript" src="/js/hyeyoonJS/admin_dashboard_js.js"></script>
<!-- 민정님 커뮤니티 js 파일 -->
<script type="text/javascript" src="/js/hyeyoonJS/admin_community_js.js"></script>
</head>


<body>
	<jsp:include page="/WEB-INF/views/common/header.jsp" />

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
							<div class="stat-value">${totalStudent}</div>
							<div class="stat-label">전체 학생</div>
						</div>
					</div>
				</div>

				<div class="card">
					<div class="stat-card">
						<div class="stat-icon danger">📄</div>
						<div>
							<div class="stat-value">${totalAllow}</div>
							<div class="stat-label">대기 중인 승인</div>
						</div>
					</div>
				</div>

				<div class="card">
					<div class="stat-card">
						<div class="stat-icon warning">📚</div>
						<div>
							<div class="stat-value">${totalCourse}</div>
							<div class="stat-label">현 학기 개설 강의</div>
						</div>
					</div>
				</div>

				<!-- <div class="card">
					<div class="stat-card">
						<div class="stat-icon success">✓</div>
						<div>
							<div class="stat-value">89</div>
							<div class="stat-label">오늘 처리 완료</div>
						</div>
					</div>
				</div> -->
			</div>

			<div class="tabs">
				<ul class="tab-list">
					<li><button class="tab-button active"
							onclick="showTab('approval')">승인 관리</button></li>
					<li><button class="tab-button"
							onclick="showTab('student', event)">학생정보 수정</button></li>
					<li><button class="tab-button"
							onclick="showTab('semester', event)">개설강의 관리</button></li>
					<li><button class="tab-button"
							onclick="showTab('board', event)">커뮤니티 관리</button></li>
					<li><button class="tab-button"
							onclick="showTab('stats', event)">통계 대시보드</button></li>
				</ul>
			</div>

			<div id="approval-tab" class="tab-content active">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">승인 대기 목록</h3>
						<p class="card-description">교수 승인 요청 및 학생 서류 처리</p>
					</div>

					<!-- 
					<div class="approval-item" id="takeAYearAlarm">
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

					<div class="approval-item" id="returnToSchoolAlarm">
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
					</div> -->
				</div>
			</div>

			<div id="student-tab" class="tab-content">
				<div class="card">
					<div class="card-header">
						<h3 class="card-title">학생 정보 검색</h3>
					</div>
					<div class="form-group">
						<input type="text" class="form-input" placeholder="학번으로 검색">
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
								<label class="form-label">학번</label> <input type="text"
									class="form-input" name="student_num" readonly>
							</div>
							<div class="form-group">
								<label class="form-label">이름</label> <input type="text"
									class="form-input" name="student_name">
							</div>
							<div class="form-group">
								<label class="form-label">학과</label> <select class="form-select"
									name="major_id">
									<!-- 동적 생성 -->
								</select>
							</div>
							<div class="form-group">
								<label class="form-label">학년</label> <select class="form-select"
									name="student_ay">
									<option value="">전체</option>
									<option value="2025">1학년</option>
									<option value="2024">2학년</option>
									<option value="2023">3학년</option>
									<option value="2022">4학년</option>
									<option value="2021">5학년</option>
									<option value="2020">6학년</option>
								</select>
							</div>
							<div class="form-group">
								<label class="form-label">재학 상태</label> <select
									class="form-select" name="student_condition">
									<option value="" selected>전체</option>
									<option value="J">재학</option>
									<option value="H">휴학</option>
									<option value="G">졸업</option>
									<option value="">자퇴</option>
								</select>
							</div>
							<div class="form-group">
								<label class="form-label">전화번호</label> <input type="tel"
									class="form-input" name="student_phone"
									placeholder="010-0000-0000">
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
							<c:forEach var="s" items="${semesterOption}">
								<c:choose>
									<c:when test="${s.OPEN_SEMESTER == currSemester}">
										<option value="${s.OPEN_SEMESTER}" selected>${s.OPEN_SEMESTER_TEXT}</option>
									</c:when>
									<c:otherwise>
										<option value="${s.OPEN_SEMESTER}">${s.OPEN_SEMESTER_TEXT}</option>
									</c:otherwise>
								</c:choose>
							</c:forEach>
							<!-- <option value="2024-1">2024학년도 1학기</option>
							<option value="2024-2">2024학년도 2학기</option>
							<option value="2025-1">2025학년도 1학기</option> -->
						</select>
					</div>
					<div class="semester-stats">
						<div class="stat-course-card">
							<div class="stat-label">개설 강의</div>
							<div class="stat-value">${totalCourse}개</div>
						</div>
						<div class="stat-course-card">
							<div class="stat-label">전공</div>
							<div class="stat-value">${totalMajor}개</div>
						</div>
						<div class="stat-course-card">
							<div class="stat-label">교양</div>
							<div class="stat-value">${totalGeneral}개</div>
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
				                  <path
										d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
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
									<!-- <option value="">전체</option>
									<option value="computer">컴퓨터공학과</option>
									<option value="electric">전자공학과</option>
									<option value="mechanical">기계공학과</option>
									<option value="business">경영학과</option> -->
								</select>
							</div>
							<div class="filter-group">
								<label>구분</label> <select class="form-select">
									<option value="">전체</option>
									<option value="전공">전공</option>
									<option value="교양">교양</option>
								</select>
							</div>
							<!-- <div class="filter-group">
								<label>학년</label> 
								<select class="form-select">
									<option value="">전체</option>
									<option value="1">1학년</option>
									<option value="2">2학년</option>
									<option value="3">3학년</option>
									<option value="4">4학년</option>
								</select>
							</div> -->
							<div class="filter-group">
								<label>검색</label> <input type="text" class="form-input"
									placeholder="강의명, 교수명, 강의코드">
							</div>
							<div class="filter-group">
								<button class="btn btn-primary">검색</button>
								<button class="btn btn-outline">초기화</button>
							</div>

						</div>

						<!-- 강의 목록 테이블 -->
						<div class="table-wrapper">
							<table class="data-table">
								<thead>
									<tr>
										<!-- <th><input type="checkbox" id="selectAll"></th> -->
										<th>강의코드</th>
										<th>강의명</th>
										<th>교수</th>
										<th>학과</th>
										<th>구분</th>
										<th>학점</th>
										<th>정원</th>
										<th>시간</th>
										<th>강의실</th>
										<!-- <th>상태</th> -->
										<th>관리</th>
									</tr>
								</thead>
								<tbody>
									<c:forEach var="c" items="${courseListBySemester}">
										<tr>
											<td><input type="checkbox"></td>
											<td>${c.COURSE_ID}</td>
											<td>${c.COURSE_NAME}</td>
											<td>${c.PROFESSOR_NAME}</td>
											<td>${c.MAJOR_NAME}</td>

											<c:choose>
												<c:when test="${c.MAJOR_CORE == '전공'}">
													<td><span class="badge badge-primary">${c.MAJOR_CORE}</span></td>
												</c:when>
												<c:otherwise>
													<td><span class="badge badge-tertiary">${c.MAJOR_CORE}</span></td>
												</c:otherwise>
											</c:choose>

											<td>${c.COURSE_CREDIT}</td>
											<td>${c.TOTAL_STUDENT}/50</td>
											<td>${c.OPEN_TIME}</td>
											<td>${c.OPEN_CLASSROOM}</td>
											<td>
												<button class="btn btn-sm btn-outline">수정</button>
												<button class="btn btn-sm btn-danger">삭제</button>
											</td>
										</tr>
									</c:forEach>
									<!-- <tr>
										<td><input type="checkbox"></td>
										<td>CS301</td>
										<td>데이터베이스</td>
										<td>김교수</td>
										<td>컴퓨터공학과</td>
										<td><span class="badge badge-primary">전공</span></td>
										<td>3</td>
										<td>45/50</td>
										<td>월 09:00~10:30/수 09:00~10:30</td>
										<td>공학관 301</td>
										<td><span class="status-badge status-active">개설</span></td>
										<td>
											<button class="btn btn-sm btn-outline">수정</button>
											<button class="btn btn-sm btn-danger">삭제</button>
										</td>
									</tr>
									 -->
								</tbody>
							</table>
						</div>

						<!-- 페이징 버튼 동적 생성 -->
						<div id="coursePaging"></div>

						<!-- 일괄 작업 버튼 -->
						<div class="bulk-actions">
							<!-- <button class="btn btn-outline">선택 항목 삭제</button> -->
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
										<label>학과 <span class="required">*</span></label> <select
											class="form-select" name="major_id" required>
											<option value="">선택하세요</option>
											<!-- <option value="computer">컴퓨터공학과</option>
											<option value="electric">전자공학과</option>
											<option value="mechanical">기계공학과</option>
											<option value="business">경영학과</option> -->
										</select>
									</div>
									<div class="form-group">
										<label>강의코드 <span class="required">*</span></label> <input
											type="text" class="form-input" placeholder="예: CS301"
											required>
									</div>
								</div>

								<div class="form-row">
									<div class="form-group">
										<label>담당교수 <span class="required">*</span></label> <select
											class="form-select" name="prof_id" required>
											<option value="">선택하세요</option>
											<!-- <option value="kim">김교수</option>
											<option value="lee">이교수</option>
											<option value="park">박교수</option>
											<option value="choi">최교수</option> -->
										</select>
									</div>
									<div class="form-group">
										<label>강의명 <span class="required">*</span></label> <input
											type="text" class="form-input" placeholder="강의명을 입력하세요"
											required>
									</div>
								</div>

								<div class="form-row">
									<div class="form-group">
										<label>구분 <span class="required">*</span></label> <select
											class="form-select" name="major_credit" required>
											<option value="">선택하세요</option>
											<option value="전공">전공</option>
											<option value="교양">교양</option>
										</select>
									</div>
									<div class="form-group">
										<label>학점 <span class="required">*</span></label> <select
											class="form-select" name="major_credit" required>
											<option value="">선택하세요</option>
											<option value="1">1학점</option>
											<option value="2">2학점</option>
											<option value="3">3학점</option>
											<option value="4">4학점</option>
										</select>
									</div>
								</div>

								<div class="form-row">
									<div class="form-group">
										<label>정원 <span class="required">*</span></label> <input
											type="number" class="form-input" placeholder="예: 50" min="1"
											required>
									</div>
									<div class="form-group">
										<label>개설학기 <span class="required">*</span></label> <input
											class="form-input" value="${nextSemester}" readonly>
									</div>
								</div>


								<div class="form-row">
									<!-- <div class="form-group">
										<label>대상학년 <span class="required">*</span></label> <select
											class="form-select" required>
											<option value="">선택하세요</option>
											<option value="1">1학년</option>
											<option value="2">2학년</option>
											<option value="3">3학년</option>
											<option value="4">4학년</option>
											<option value="all">전체</option>
										</select>
									</div> -->
									<div class="form-group">
										<label>강의실 <span class="required">*</span></label> <input
											type="text" class="form-input" placeholder="예: 공학관 301"
											required>
									</div>
								</div>

								<div class="form-group">
									<label>강의시간 <span class="required">*</span></label>
									<div class="time-selector">
										<select class="form-select" name="dayName">
											<option value="">요일 선택</option>
											<option value="월">월요일</option>
											<option value="화">화요일</option>
											<option value="수">수요일</option>
											<option value="목">목요일</option>
											<option value="금">금요일</option>
										</select> <input type="time" class="form-input" placeholder="시작시간">
										<span>~</span> <input type="time" class="form-input"
											placeholder="종료시간">
										<button type="button" class="btn btn-sm addTime">추가</button>
									</div>
									<div class="selected-times">
										<!-- <span class="time-tag">월 09:00-10:30
											<button type="button">&times;</button>
										</span> 
										<span class="time-tag">수 09:00-10:30
											<button type="button">&times;</button>
										</span> -->
									</div>
								</div>

								<div class="form-group">
									<label>강의 첫수업 날짜</label> <input type="date" class="form-input">
								</div>

								<!-- <div class="form-group">
									<label>강의 설명</label>
									<textarea class="form-textarea" rows="4"
										placeholder="강의에 대한 간단한 설명을 입력하세요"></textarea>
								</div> -->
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
										<span class="category-name" name="cate_study">스터디</span> <span
											class="category-count">게시글 45개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name" name="cate_question">질문</span> <span
											class="category-count">게시글 78개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name" name="cate_club">동아리</span> <span
											class="category-count">게시글 32개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name" name="cate_food">맛집</span> <span
											class="category-count">게시글 56개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name" name="cate_market">장터</span> <span
											class="category-count">게시글 23개</span>
									</div>
									<div class="category-actions">
										<button class="btn btn-sm btn-outline">수정</button>
										<button class="btn btn-sm btn-danger">삭제</button>
									</div>
								</div>
								<div class="category-item">
									<div class="category-info">
										<span class="category-name" name="cate_anonymous">익명게시판</span>
										<span class="category-count">게시글 89개</span>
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


			<div id="stats-tab" class="tab-content">
				<div class="grid grid-2">

					<!-- 1. 학과별 학생 분포 (가로 스크롤) -->
					<div class="card">
						<div class="card-header">
							<h3 class="card-title">학과별 학생 분포</h3>
						</div>
						<div class="bar-chart-container" data-chart-type="department">
							<div class="bar-chart-bar-wrapper" id="deptChart">

								<!-- JS로 동적 생성 -->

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
								<!-- 동적으로 추가 -->
							</tbody>
						</table>
					</div>
				</div>
			</div>

		</div>
	</main>


	<script>
	    // SSE 관련 변수
	    let eventSource = null;
	
	    document.addEventListener('DOMContentLoaded', function() {
	        const memberNumber = '${MEMBER_NUMBER}'; // 학사팀 직원 번호
	        if (memberNumber) {
	            connectAdminSSE(memberNumber); // SSE 연결 시작
	
	            // 브라우저 알림 권한 요청
	            if (Notification.permission === "default") {
	                Notification.requestPermission();
	            }
	        }
	    });
	
	    // SSE 서버 연결 (학사팀용)
	    function connectAdminSSE(memberNumber) {
	        eventSource = new EventSource('/attendance/admin/connect/' + memberNumber);
	
	        // 연결 성공 이벤트
	        eventSource.addEventListener('connected', function(e) {
	            console.log('✅ SSE 연결 성공:', e.data);
	        });
	
	        // 교수 승인 완료 알림 수신
	        eventSource.addEventListener('attendanceApproved', function(e) {
	            const data = JSON.parse(e.data); // AttendanceVO JSON 파싱
	            console.log('📢 승인 알림 수신:', data);
	
	            //showBrowserNotification(data); // 데스크톱 알림
	            showToast(`새로운 승인 요청이 있습니다.`);
	            addNewDocumentToUI(data); // UI 업데이트
	        });
	
	        // 연결 오류 처리 및 자동 재연결
	        eventSource.onerror = function(error) {
	            console.error('❌ SSE 연결 오류:', error);
	            eventSource.close();
	            setTimeout(() => connectAdminSSE(memberNumber), 5000);
	        };
	    }
	
	    // 브라우저 데스크톱 알림
	     function showBrowserNotification(document) {
	        if (Notification.permission === "granted") {
	
	        	new Notification("새 증빙서류 제출", {
	                body: document.memberName + '교수님의 ' + document.courseName + '새로운 승인 요청이 있습니다.',
	                icon: '/images/notification-icon.png'
	              });
	        }
	    } 
	
	    // 화면 우측 상단 토스트 메시지
	    function showToast(message) {
	        let toastContainer = document.querySelector('.toast-container');
	        if (!toastContainer) {
	            toastContainer = document.createElement('div');
	            toastContainer.className = 'toast-container';
	            toastContainer.style.cssText = 'position:fixed; top:50px; right:20px; z-index:10000;';
	            document.body.appendChild(toastContainer);
	        }
	
	        const toast = document.createElement('div');
	        toast.className = 'toast';
	        toast.style.cssText = 'background:#007bff; color:white; padding:16px 24px; border-radius:8px; margin-bottom:10px; box-shadow:0 4px 12px rgba(0,0,0,0.3); font-size:14px;';
	        toast.textContent = message;
	        toastContainer.appendChild(toast);
	
	        setTimeout(() => {
	            toast.style.opacity = '0';
	            toast.style.transition = 'opacity 0.3s';
	            setTimeout(() => toast.remove(), 300);
	        }, 3000);
	    }
	
	    // UI에 새 알림 항목 추가 (교수용 스타일 통일)
	    function addNewDocumentToUI(data) {
	        const container = document.querySelector('#admin-attendance-list'); // 학사팀 리스트 컨테이너
	        if (!container) return;
	
	        const newItemHTML = `
	            <div class="attendance-request-item" style="animation: slideIn 0.5s ease; background:#fff3cd; border-left:4px solid #ffc107; padding:15px; margin-bottom:10px; border-radius:4px; box-shadow: 0 2px 4px rgba(0,0,0,0.05);">
	                <div style="display:flex; justify-content:space-between; align-items:center;">
	                    <div>
	                        <h4 style="margin:0; color:#333;">${data.memberName} (${data.memberNumber})</h4>
	                        <div style="font-size:13px; color:#666; margin-top:5px;">
	                            <strong>강의명:</strong> ${data.courseName} | <strong>승인교수:</strong> ${data.professorName}
	                        </div>
	                    </div>
	                    <div style="text-align:right;">
	                        <span style="font-size:12px; color:#888;">${data.attendDate}</span>
	                        <div style="margin-top:5px;"><span class="badge" style="background:#ffc107; color:#000;">학사대기(WH)</span></div>
	                    </div>
	                </div>
	                <div style="margin-top:10px; border-top:1px solid #eee; padding-top:10px; display:flex; justify-content:flex-end;">
	                    <button class="btn btn-sm" onclick="location.href='/admin/attendance/detail?attendId=${data.attendId}'" style="background:#007bff; color:white; border:none; padding:5px 10px; border-radius:3px; cursor:pointer;">상세검토</button>
	                </div>
	            </div>
	        `;
	        container.insertAdjacentHTML('afterbegin', newItemHTML);
	
	        // 3초 후 하이라이트 제거
	        setTimeout(() => {
	            const newItem = container.firstElementChild;
	            if (newItem) {
	                newItem.style.transition = 'all 1s ease';
	                newItem.style.background = '#ffffff';
	                newItem.style.borderLeft = '4px solid #dee2e6';
	            }
	        }, 3000);
	    }
	</script>


</body>
</html>