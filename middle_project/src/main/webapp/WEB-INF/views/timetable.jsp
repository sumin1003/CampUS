<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>시간표 - CampUS</title>
<link rel="stylesheet" href="/css/common.css">
<link rel="stylesheet" href="/css/timetable_style.css">
</head>
<body>
	<header class="header">
		<div class="header-content">
			<a href="dashboard" class="logo">CampUS</a>
			<nav>
				<ul class="nav-menu">
					<li><a href="dashboard">대시보드</a></li>
					<li><a href="timetable" class="active">시간표</a></li>
					<li><a href="courses">강의조회</a></li>
					<li><a href="community">커뮤니티</a></li>
					<li><a href="attendance">출석관리</a></li>
					<li><a href="graduation">졸업관리</a></li>
					<li><a href="chat">채팅</a></li>
				</ul>
			</nav>
			<div class="user-menu">
				<div class="user-info">
					<div class="user-name">홍길동</div>
					<div class="user-role">20210001 · 컴퓨터공학과</div>
				</div>
				<a href="mypage" class="btn btn-outline">마이페이지</a> <a href="login"
					class="btn btn-outline">로그아웃</a>
			</div>
		</div>
	</header>

	<main class="main-content">
		<div class="container">
			<div class="timetable-header">
				<div class="page-header">
					<h1 class="page-title">시간표</h1>
					<p class="page-description">나의 시간표 관리</p>
				</div>
				<div class="timetable-actions">
					<button class="btn btn-outline"
						onclick="document.getElementById('newTimetableModal').classList.add('active')">+
						새 시간표</button>
					<button class="btn btn-primary"
						onclick="document.getElementById('addCourseModal').classList.add('active')">강의
						추가</button>
					<button class="btn btn-outline"
						onclick="document.getElementById('timeConflictModal').classList.add('active')">시간표충돌</button>
				</div>
			</div>

			<div class="timetable-tabs">
				<div class="timetable-tab active">2024-1학기</div>
				<div class="timetable-tab">2023-2학기</div>
				<div class="timetable-tab">2023-1학기</div>
				<div class="timetable-tab">2022-2학기</div>
			</div>

			<div class="timetable-container">
				<table class="timetable">
					<thead>
						<tr>
							<th style="width: 80px;">시간</th>
							<th>월</th>
							<th>화</th>
							<th>수</th>
							<th>목</th>
							<th>금</th>
						</tr>
					</thead>
					<tbody>
						<tr>
							<td class="time-cell">09:00</td>
							<td style="position: relative;">
								<div class="class-block primary"
									style="top: 4px; height: 200px;">
									<div class="class-name">데이터베이스</div>
									<div class="class-room">공학관 301</div>
								</div>
							</td>
							<td></td>
							<td style="position: relative;">
								<div class="class-block primary"
									style="top: 4px; height: 110px;">
									<div class="class-name">데이터베이스</div>
									<div class="class-room">공학관 301</div>
								</div>
							</td>
							<td></td>
							<td></td>
						</tr>
						<tr>
							<td class="time-cell">10:00</td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
						</tr>
						<tr>
							<td class="time-cell">11:00</td>
							<td></td>
							<td style="position: relative;">
								<div class="class-block secondary"
									style="top: 4px; height: 290px;">
									<div class="class-name">알고리즘</div>
									<div class="class-room">공학관 205</div>
								</div>
							</td>
							<td></td>
							<td style="position: relative;">
								<div class="class-block secondary"
									style="top: 4px; height: 116px;">
									<div class="class-name">알고리즘</div>
									<div class="class-room">공학관 205</div>
								</div>
							</td>
							<td></td>
						</tr>
						<tr>
							<td class="time-cell">12:00</td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
						</tr>
						<tr>
							<td class="time-cell">13:00</td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
						</tr>
						<tr>
							<td class="time-cell">14:00</td>
							<td style="position: relative;">
								<div class="class-block tertiary"
									style="top: 4px; height: 116px;">
									<div class="class-name">웹프로그래밍</div>
									<div class="class-room">정보관 401</div>
								</div>
							</td>
							<td></td>
							<td></td>
							<td></td>
							<td style="position: relative;">
								<div class="class-block tertiary"
									style="top: 4px; height: 116px;">
									<div class="class-name">웹프로그래밍</div>
									<div class="class-room">정보관 401</div>
								</div>
							</td>
						</tr>
						<tr>
							<td class="time-cell">15:00</td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
						</tr>
						<tr>
							<td class="time-cell">16:00</td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
						</tr>
						<tr>
							<td class="time-cell">17:00</td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
							<td></td>
						</tr>
					</tbody>
				</table>
			</div>
		</div>
	</main>

	<!-- 새 시간표 생성 모달 -->
	<div id="newTimetableModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3 class="modal-title">새 시간표 만들기</h3>
			</div>
			<form>
				<div class="form-group">
					<label class="form-label" for="semester">학기 선택</label> <select
						id="semester" class="form-select">
						<option value="">학기를 선택하세요</option>
						<option value="2024-1">2024-1학기</option>
						<option value="2024-2">2024-2학기</option>
					</select>
				</div>
				<div class="form-group">
					<label class="form-label" for="timetableName">시간표 이름</label> <input
						type="text" id="timetableName" class="form-input"
						placeholder="예: 1안, 2안">
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-outline"
						onclick="document.getElementById('newTimetableModal').classList.remove('active')">취소</button>
					<button type="submit" class="btn btn-primary">생성</button>
				</div>
			</form>
		</div>
	</div>

	<!-- 강의 추가 모달 -->
	<div id="addCourseModal" class="modal">
		<div class="modal-content" style="max-width: 800px;">
			<div class="modal-header">
				<h3 class="modal-title">강의 추가</h3>
			</div>

			<div style="margin-bottom: 20px;">
				<div class="form-group">
					<input type="text" class="form-input" placeholder="강의명 또는 강의코드로 검색">
				</div>

				<div style="display: flex; gap: 12px; margin-top: 12px;">
					<select class="form-select" style="flex: 1;">
						<option value="">전체</option>
						<option value="major">전공</option>
						<option value="general">교양</option>
					</select> <select class="form-select" style="flex: 1;">
						<option value="">학과 전체</option>
						<option value="computer">컴퓨터공학과</option>
						<option value="electronic">전자공학과</option>
					</select>
				</div>
			</div>

			<div style="max-height: 400px; overflow-y: auto;">
				<div
					style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">
					<div
						style="display: flex; justify-content: space-between; align-items: start; margin-bottom: 12px;">
						<div style="flex: 1;">
							<div style="font-weight: 600; margin-bottom: 4px;">데이터베이스시스템</div>
							<div style="color: var(--text-secondary); font-size: 14px;">CS401
								· 김교수 · 3학점</div>
							<div
								style="color: var(--text-secondary); font-size: 14px; margin-top: 4px;">월/수
								09:00-10:30 · 공학관 301</div>
						</div>
						<div style="display: flex; gap: 8px;">
							<button class="btn btn-outline"
								onclick="window.open('course-detail.html', '_blank')">상세보기</button>
							<button class="btn btn-primary">추가</button>
						</div>
					</div>
				</div>

				<div
					style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">
					<div
						style="display: flex; justify-content: space-between; align-items: start; margin-bottom: 12px;">
						<div style="flex: 1;">
							<div style="font-weight: 600; margin-bottom: 4px;">인공지능개론</div>
							<div style="color: var(--text-secondary); font-size: 14px;">CS402
								· 이교수 · 3학점</div>
							<div
								style="color: var(--text-secondary); font-size: 14px; margin-top: 4px;">화/목
								11:00-12:30 · 공학관 205</div>
						</div>
						<div style="display: flex; gap: 8px;">
							<button class="btn btn-outline"
								onclick="window.open('course-detail.html', '_blank')">상세보기</button>
							<button class="btn btn-primary">추가</button>
						</div>
					</div>
				</div>

				<div
					style="padding: 16px; background: var(--background); border-radius: 8px; margin-bottom: 12px;">
					<div
						style="display: flex; justify-content: space-between; align-items: start; margin-bottom: 12px;">
						<div style="flex: 1;">
							<div style="font-weight: 600; margin-bottom: 4px;">웹프로그래밍</div>
							<div style="color: var(--text-secondary); font-size: 14px;">CS403
								· 박교수 · 3학점</div>
							<div
								style="color: var(--text-secondary); font-size: 14px; margin-top: 4px;">월/금
								14:00-15:30 · 정보관 401</div>
						</div>
						<div style="display: flex; gap: 8px;">
							<button class="btn btn-outline"
								onclick="window.open('course-detail.html', '_blank')">상세보기</button>
							<button class="btn btn-primary">추가</button>
						</div>
					</div>
				</div>
			</div>

			<div class="modal-footer">
				<button type="button" class="btn btn-outline"
					onclick="document.getElementById('addCourseModal').classList.remove('active')">닫기</button>
			</div>
		</div>
	</div>

	<!-- 시간 중복 알림 모달 -->
	<div id="timeConflictModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3 class="modal-title">⚠️ 시간표 중복</h3>
			</div>
			<p style="margin: 20px 0;">기존 강의와 시간이 겹쳐 추가할 수 없습니다.</p>
			<div class="modal-footer">
				<button type="button" class="btn btn-primary"
					onclick="document.getElementById('timeConflictModal').classList.remove('active')">확인</button>
			</div>
		</div>
	</div>
</body>
</html>
