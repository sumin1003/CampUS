<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix='c' uri='http://java.sun.com/jsp/jstl/core'%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>교수 대시보드 - CampUS</title>
  <link rel="stylesheet" href="/css/common.css">
  <link rel="stylesheet" href="/css/professor_dashboard_style.css">
  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
  <script src="/js/soominJS/professor_dashboard.js"></script>
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp" />	

  <main class="main-content">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">교수 대시보드</h1>
        <p class="page-description">담당 강의 및 지도학생 관리</p>
      </div>
		
      <div class="grid grid-3"><!-- 빈칸발견 -->
        <div class="card">
          <div class="stat-card">
            <div class="stat-icon primary">📚</div><!-- 빈칸발견 -->
            <div>
              <div class="stat-value">${ProfDashboardList[0].totalCourses}</div>
              <div class="stat-label">담당 강의</div>
            </div>
          </div>
        </div>

        <div class="card">
          <div class="stat-card">
            <div class="stat-icon warning">👥</div><!-- 빈칸발견 -->
            <div>
              <div class="stat-value">${ProfDashboardList[0].totalStudents}</div>
              <div class="stat-label">수강 학생</div>
            </div>
          </div>
        </div>

        <div class="card">
          <div class="stat-card">
            <div class="stat-icon success">🎓</div><!-- 빈칸발견 -->
            <div>
              <div class="stat-value">${ProfDashboardList[0].totalAdvisees}</div>
              <div class="stat-label">지도학생</div>
            </div>
          </div>
        </div>
      </div>

      <div class="tabs">
        <ul class="tab-list">
          <li><button class="tab-button active" onclick="showTab('courses')">담당 강의</button></li><!-- 빈칸발견 -->
          <li><button class="tab-button" onclick="showTab('attendance')">출석 관리</button></li>
          <li><button class="tab-button" onclick="showTab('grades')">성적 관리</button></li>
          <li><button class="tab-button" onclick="showTab('advisee')">지도학생 관리</button></li>
        </ul>
      </div>

      <!-- 담당 강의 탭 -->
      
      <div id="courses-tab" class="tab-content active">
        <div class="grid grid-3">
        
        <c:forEach var="AssignedCoursesList" items="${AssignedCoursesList}">
          <div class="card">
           
            <div class="card-header">
              <h3 class="card-title">${AssignedCoursesList.courseName}</h3>
              <c:set var="badgeClass" value="badge-secondary" />
              <c:choose>
              	<c:when test="${AssignedCoursesList.majorCore =='전공'}">
              		<c:set var="badgeClass" value="badge-primary"/>
              	</c:when>
              	<c:when test="${AssignedCoursesList.majorCore =='교양'}">
              		<c:set var="badgeClass" value="badge-warning"/>
              	</c:when>
              </c:choose>
              <span class="badge ${badgeClass}">${AssignedCoursesList.majorCore}</span>
            </div>
            <div style="margin-bottom: 16px;">
              <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                <span style="color: var(--text-secondary);">수강 인원</span>
                <span style="font-weight: 600; font-size: 15px">${AssignedCoursesList.enrolledCount}</span>
              </div>
              <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
                <span style="color: var(--text-secondary);">시간</span>
                <span style="font-weight: 600; font-size: 14px">${AssignedCoursesList.openTime}</span>
              </div>
            </div>
            <button class="btn btn-primary" style="width: 100%;" 
            data-open-id="${AssignedCoursesList.openId}"
            data-open-date="${AssignedCoursesList.openDate}"
            onclick="openAttendanceCheckModal('${AssignedCoursesList.courseName}',this)">출석체크하기</button>
          </div>
          </c:forEach>

        </div>
      </div>

      <!-- 출석 관리 탭 (증빙서류 처리) -->
      <div id="attendance-tab" class="tab-content">
        <div class="card">
          <div class="card-header">
            <h3 class="card-title">출석 증빙서류 처리</h3>
            <p class="card-description">학생들이 제출한 증빙서류를 확인하고 처리하세요</p>
          </div>
			<c:forEach var="attendStuList" items="${attendStudentList}">
          <div class="attendance-request-item">
            <div class="request-header">
              <div class="request-info">
                <h4>${attendStuList.memberName} - ${attendStuList.courseName}</h4>
                <div class="request-meta">
                  <span>${attendStuList.memberNumber} · ${attendStuList.majorName}</span>
                  <span style="margin-left: 12px;">${attendStuList.attendDate} ${attendStuList.attendCondition}</span>
                </div>
              </div>
            </div>
            <div class="request-reason">
              <strong>사유:</strong> ${attendStuList.attendReason} 
            </div>
            <div class="document-preview">
            	📄
	            <a href="/downloadAttendFile?attendId=${attendStuList.attendId}">
	             ${attendStuList.fileOriginName} 
	            </a>
            </div>
            <div class="request-actions" style="margin-top: 16px;">
              <button class="btn btn-primary">출석 처리</button>
              <button class="btn btn-outline">반려</button>
            </div>
          </div>
          </c:forEach>
        </div>
      </div>

      <!-- 성적 관리 탭 -->
      <div id="grades-tab" class="tab-content">
        <div class="card">
          <div class="card-header">
            <h3 class="card-title">성적 입력</h3>
            <p class="card-description">과목별 학생 성적을 입력하고 저장하세요</p>
          </div>
          <form method="post" action="/saveScore">
            <div class="form-group">
              <label class="form-label" for="selectCourseForGrades">과목 선택</label>
              <select id="selectCourseForGrades" class="form-select">
                <option value="">과목을 선택하세요</option>
                <c:forEach var="course" items="${AssignedCoursesList}">
                <option value="${course.openId}">${course.courseName}</option>
               </c:forEach>
              </select>
            </div>

            <div style="margin-top: 20px;">
              <table class="table">
                <thead>
                  <tr>
                    <th>학번</th>
                    <th>이름</th>
                    <th>중간시험</th>
                    <th>기말시험</th>
                    <th>과제</th>
                    <th>총점</th>
                  </tr>
                </thead>
                <tbody id="ScoreList"> <!-- id="ScoreList" 추가 -->
                </tbody>
              </table>
              <!-- id="saveScore" 추가 -->
              <button type="submit" id="saveScore" class="btn btn-primary" style="margin-top: 20px;">저장하기</button>
            </div>
          </form>
        </div>
      </div>

      <!-- 지도학생 관리 탭 -->
      <div id="advisee-tab" class="tab-content">
        <div class="card">
          <div class="card-header">
            <h3 class="card-title">지도학생 목록</h3>
            <p class="card-description">컴퓨터공학과 지도학생 15명</p>
          </div>
          
          <div class="student-item">
            <div class="student-info">
              <h4>홍길동</h4>
              <div class="student-meta">20210001 · 3학년 · 재학</div>
            </div>
            <div style="display: flex; gap: 8px;">
              <button class="btn btn-outline">상세보기</button>
              <button class="btn btn-primary">휴학 승인 요청</button>
            </div>
          </div>

          <div class="student-item">
            <div class="student-info">
              <h4>김철수</h4>
              <div class="student-meta">20210002 · 3학년 · 휴학 신청 중</div>
            </div>
            <div style="display: flex; gap: 8px;">
              <button class="btn btn-primary">휴학 승인</button>
              <button class="btn btn-outline">반려</button>
            </div>
          </div>

          <div class="student-item">
            <div class="student-info">
              <h4>이영희</h4>
              <div class="student-meta">20210015 · 3학년 · 재학</div>
            </div>
            <div style="display: flex; gap: 8px;">
              <button class="btn btn-outline">상세보기</button>
              <button class="btn btn-primary">휴학 승인 요청</button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </main>

  <!-- 출석체크 모달 -->
  <div id="attendanceCheckModal" class="modal">
    <div class="modal-content" style="max-width: 600px;">
      <div class="modal-header">
        <h3 class="modal-title"></h3>
      </div>
      
      <form>
        <div class="form-group">
          <label class="form-label" for="attendanceDate">날짜 선택</label>
          <select id="attendanceDate" class="form-select">
            <option value="classDates">날짜를 선택하세요</option>
          </select>
        </div>

        <div style="margin: 20px 0;">
          <table class="table">
            <thead>
              <tr>
                <th>학번</th>
                <th>이름</th>
                <th>지각</th>
                <th>결석</th>
              </tr>
            </thead>
            <tbody id="studentsTbody"> <!-- id="studentsTbody" 추가 -->
              
            </tbody>
          </table>
        </div>

        <div class="modal-footer">
          <button type="button" class="btn btn-outline" onclick="document.getElementById('attendanceCheckModal').classList.remove('active')">취소</button>
          <button type="submit" id='attendanceCheckSave' class="btn btn-primary">제출하기</button>
          <!-- id='attendanceCheckSave' 추가 -->
        </div>
      </form>
    </div>
  </div>

  <script>
    function showTab(tabName) {
      document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
      });
      document.querySelectorAll('.tab-button').forEach(btn => {
        btn.classList.remove('active');
      });

      document.getElementById(tabName + '-tab').classList.add('active');
      event.target.classList.add('active');
    }

    function openAttendanceCheckModal(courseName,buttonElement) {
      let openId = $(buttonElement).data('open-id');
      let openDate = $(buttonElement).data('open-date');
      $('#attendanceCheckModal').data('openId', openId);
      document.querySelector('#attendanceCheckModal .modal-title').textContent = courseName + ' - 출석 체크';
      document.getElementById('attendanceCheckModal').classList.add('active');
      openAttendanceCheckList(openId);
      classDates(openDate);
    }
  </script>
</body>
</html>
