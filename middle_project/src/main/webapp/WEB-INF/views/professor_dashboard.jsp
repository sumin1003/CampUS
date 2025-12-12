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
        <p class="page-description">담당 강의 및 학생 관리</p>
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
                  <span>학번:${attendStuList.memberNumber} - 학과:${attendStuList.majorName}</span>
                  <span style="margin-left: 12px;">날짜:${attendStuList.attendDate}  [${attendStuList.attendCondition}]</span>
                </div>
              </div>
            </div>
            <div class="request-reason">
              <strong>사유:</strong> ${attendStuList.attendReason} 
            </div>
            <div class="document-preview">
            	📄
	            <a href="#" 
					       data-attend-id="${attendStuList.attendId}" 
					       onclick="attendFilePreview(this.getAttribute('data-attend-id')); return false;">
	             ${attendStuList.fileOriginName}
	            </a>
            </div>
            <div class="request-actions" style="margin-top: 16px;">
              <button class="btn btn-primary attend-action" id="attendAcceptWH" 
              		data-student-name="${attendStuList.memberName}" data-attend-id="${attendStuList.attendId}">출석 처리</button>
              <button class="btn btn-outline attend-action" id="attendAcceptR" 
              		data-student-name="${attendStuList.memberName}" data-attend-id="${attendStuList.attendId}">반려</button>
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
    
 	// SSE 코드 시작
    let eventSource = null;

    document.addEventListener('DOMContentLoaded', function() {
      const memberNumber = '${MEMBER_NUMBER}';
      
      if (memberNumber) {
        connectSSE(memberNumber);
        
        if (Notification.permission === "default") {
          Notification.requestPermission();
        }
      }
    });

    function connectSSE(memberNumber) {
      eventSource = new EventSource('/attendance/professor/connect/' + memberNumber);
      
      eventSource.addEventListener('connected', function(e) {
        console.log('✅ SSE 연결 성공:', e.data);
      });
      
      eventSource.addEventListener('newDocument', function(e) {
        const document = JSON.parse(e.data);
        console.log('📄 새 증빙서류:', document);
        
        showBrowserNotification(document);
        showToast(document.memberName + '님이 증빙서류를 제출했습니다');
        
        if (document.getElementById('attendance-tab').classList.contains('active')) {
          addNewDocumentToUI(document);
        }
      });
      
      eventSource.onerror = function(error) {
        console.error('❌ SSE 연결 오류:', error);
        eventSource.close();
        
        setTimeout(() => {
          console.log('🔄 SSE 재연결 시도...');
          connectSSE(memberNumber);
        }, 5000);
      };
    }

    function showBrowserNotification(document) {
      if (Notification.permission === "granted") {
        new Notification("새 증빙서류 제출", {
          body: document.memberName + '님이 ' + document.courseName + ' 증빙서류를 제출했습니다.',
          icon: '/images/notification-icon.png'
        });
      }
    }

    function showToast(message) {
      let toastContainer = document.querySelector('.toast-container');
      if (!toastContainer) {
        toastContainer = document.createElement('div');
        toastContainer.className = 'toast-container';
        toastContainer.style.cssText = 'position:fixed; top:20px; right:20px; z-index:10000;';
        document.body.appendChild(toastContainer);
      }
      
      const toast = document.createElement('div');
      toast.className = 'toast';
      toast.style.cssText = 'background:#323232; color:white; padding:16px 24px; border-radius:8px; margin-bottom:10px; box-shadow:0 4px 12px rgba(0,0,0,0.3);';
      toast.textContent = message;
      toastContainer.appendChild(toast);
      
      setTimeout(() => {
        toast.style.opacity = '0';
        toast.style.transition = 'opacity 0.3s';
        setTimeout(() => toast.remove(), 300);
      }, 3000);
    }

    function addNewDocumentToUI(document) {
      const container = document.querySelector('#attendance-tab .card');
      if (!container) return;
      
      const newItemHTML = 
        '<div class="attendance-request-item" style="animation: slideIn 0.5s ease; background:#fff3cd; border-left:4px solid #ffc107;">' +
          '<div class="request-header">' +
            '<div class="request-info">' +
              '<h4>' + document.memberName + ' - ' + document.courseName + '</h4>' +
              '<div class="request-meta">' +
                '<span>' + document.attendDate + '</span>' +
              '</div>' +
            '</div>' +
          '</div>' +
          '<div class="request-reason">' +
            '<strong>사유:</strong> ' + (document.attendFileReason || '증빙서류 제출') +
          '</div>' +
          '<div class="document-preview">' +
            '📄 <a href="/downloadAttendFile?attendId=' + document.attendId + '">증빙서류</a>' +
          '</div>' +
          '<div class="request-actions" style="margin-top: 16px;">' +
            '<button class="btn btn-primary">출석 처리</button>' +
            '<button class="btn btn-outline">반려</button>' +
          '</div>' +
        '</div>';
      
      const cardHeader = container.querySelector('.card-header');
      cardHeader.insertAdjacentHTML('afterend', newItemHTML);
      
      setTimeout(() => {
        const newItem = cardHeader.nextElementSibling;
        if (newItem) {
          newItem.style.background = '';
          newItem.style.borderLeft = '';
        }
      }, 3000);
    }// SSE 코드 종료
    
    //증빙서류제출에 따른 처리시 제출 서류 화면 미리보기 (함수가 호출될 때 전달받은 attendId)
 	function attendFilePreview(attendId){	
		//console.log("1. 받은 attendId:", attendId);
		 		    
		// 미리보기를 원하는 파일의 고유 ID(attendId)를 쿼리 파라미터로 포함한 URL을 생성 
		//JSP가 파싱 못하게 이스케이프 
		const url = "/previewAttendFile?attendId=" + attendId;  // 
		//console.log("2. 만들어진 URL:", url);
		
		//화면 크기, 생성된 URL로 새로운 브라우저 팝업 창을 열도록 요청
		window.open(url, 'AttendFilePreview', 
		`width=1200,height=800,left=300,top=300,resizable=yes,scrollbars=yes`
		);
    }
  </script>
</body>
</html>
