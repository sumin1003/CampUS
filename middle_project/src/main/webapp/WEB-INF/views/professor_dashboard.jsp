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
  <style type="text/css">
  /* 지도학생 탭 전체 */
#advisee-tab {
    padding: 16px;
}

/* 학과 제목 */
#advisee-tab .card-description {
    margin: 20px 0 10px;
    font-weight: 600;
    font-size: 15px;
    color: #333;
}

/* 학생 한 명 카드 */
.student-item {
    border: 1px solid #e3e6ea;
    border-radius: 8px;
    padding: 14px 16px;
    margin-bottom: 12px;
    background-color: #fff;
    transition: box-shadow 0.2s ease;
}

.student-item:hover {
    box-shadow: 0 4px 10px rgba(0,0,0,0.08);
}

/* 학생 정보 전체 */
.student-info h4 {
    margin: 0 0 6px 0;
    font-size: 17px;
    font-weight: 600;
    color: #222;
}

/* 학번 / 학년 / 학점 */
.student-meta {
    font-size: 14px;
    color: #555;
    margin-bottom: 4px;
}

/* 이메일 / 전화번호 */
.student-email-phone {
    font-size: 13px;
    color: #777;
    margin-bottom: 6px;
}

/* 수강 과목 */
.student-courses {
    font-size: 13px;
    color: #444;
}

.student-courses span {
    display: block;
    padding-left: 6px;
    margin-top: 2px;
}
/* 학생 카드 영역 */
.student-grid {
    display: grid;
    grid-template-columns: repeat(2, 1fr); /* 무조건 2열 */
    gap: 16px;
    margin-bottom: 24px;
}

/* 학생 카드 */
.student-item {
    border: 1px solid #e3e6ea;
    border-radius: 8px;
    background: #fff;
    padding: 16px;
}
.course-grade.f {
    color: #d63333;      /* F = 빨간색 */
    font-weight: 600;
}

  </style>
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
          <li><button class="tab-button" onclick="showTab('advisee')">지도학생 조회</button></li>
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

<<<<<<< HEAD
      <!-- 지도학생 관리 탭 -->
    <div id="advisee-tab" class="tab-content">
    	<div class="card">
        <div class="card-header">
            <h3 class="card-title">지도학생 목록</h3>
        </div>
			
            <!-- Controller에서 그룹화한 학과별 학생 반복 -->
	        <c:forEach var="entry" items="${adviseeByMajor}">
			    <c:set var="majorName" value="${entry.key}" />
			    <c:set var="studentsInMajor" value="${entry.value}" />
			    <p class="card-description">${majorName} 지도학생 ${studentsInMajor.size()}명</p>
				
				<div class="student-grid">
			    <c:forEach var="student" items="${studentsInMajor}">
			        <div class="student-item">
			            <div class="student-info">
			                <h4>🌱 ${student.memberName}</h4>
			                <div class="student-email-phone" style="font-size: 14px;">
				               <c:choose>
	        						<c:when test="${empty fn:trim(student.memberEmail) and empty fn:trim(student.memberPhone)}">
				                	미가입 회원입니다.
				                	</c:when>
				                	<c:otherwise>
								    	${student.memberEmail}  |  ${student.memberPhone}
							    	</c:otherwise>
				                </c:choose>
							</div>
							<c:set var="gpa" value="${1.0 * student.totalGradePoint / student.memberCredit}" />
			                <div class="student-meta">
			    				${student.memberNumber} &nbsp;|&nbsp; ${student.currentYear}학년 &nbsp;|&nbsp; 총평균학점:
							        <c:choose>
								        <c:when test="${student.memberCredit > 0}">
								            <c:set var="gpa" value="${student.totalGradePoint / student.memberCredit}" />
								            <c:choose>
								                <c:when test="${gpa >= 4.5}">A+</c:when>
								                <c:when test="${gpa >= 4.0}">A0</c:when>
								                <c:when test="${gpa >= 3.5}">B+</c:when>
								                <c:when test="${gpa >= 3.0}">B0</c:when>
								                <c:when test="${gpa >= 2.5}">C+</c:when>
								                <c:when test="${gpa >= 2.0}">C0</c:when>
								                <c:when test="${gpa >= 1.5}">D+</c:when>
								                <c:when test="${gpa >= 1.0}">D0</c:when>
								                <c:otherwise>F</c:otherwise>
								            </c:choose>
								        </c:when>
								        <c:otherwise>N/A</c:otherwise>
								    </c:choose> 학점 &nbsp;|&nbsp;
			    				<c:choose>
			    					<c:when test="${student.memberCondition == 'J'}">
			    					🏫 재학
			    					</c:when>
			    					<c:when test="${student.memberCondition == 'H'}">
			    					⏸ 휴학
			    					</c:when>
			    					<c:when test="${student.memberCondition == 'G'}">
			    					🎓 졸업
			    					</c:when>
			    				</c:choose>
							</div>
			                <div class="student-courses" style="font-size: 14px;">
			                <p class="course-title">📋 수강 중인 강의 </p>
			                    <c:set var="hasCourse" value="false"/>
								    <c:forEach var="grade" items="${enrollGradeList}">
								        <c:if test="${grade.memberNumber == student.memberNumber}">
								            <span class="${grade.enrollGrade == 'F' ? 'course-grade f' : ''}">
								                ㆍ강의명 : ${grade.courseName} (학점:${grade.enrollGrade})
								            </span>
								            <c:set var="hasCourse" value="true"/>
								        </c:if>
								    </c:forEach>
								
								    <c:if test="${!hasCourse}">
								        ㆍ 이번 학기 수강 중인 강의가 없습니다.
								    </c:if>
			                </div>
			            </div>
			        </div>
			    </c:forEach>
			    </div>
			</c:forEach>

		  </div>
		</div>
    </div>
  </main>

<!--       <div id="advisee-tab" class="tab-content">
        <div class="card">
          <div class="card-header">
=======
      <!-- 지도학생 관리 탭 --><div id="advisee-tab" class="tab-content">
    <div class="card">
        <div class="card-header">
>>>>>>> chattingTest2
            <h3 class="card-title">지도학생 목록</h3>
        </div>
<<<<<<< HEAD
      </div> -->
=======
       	<!-- Controller에서 그룹화한 학과별 학생 반복 -->
        <c:forEach var="entry" items="${adviseeByMajor}">
		    <c:set var="majorName" value="${entry.key}" />
		    <c:set var="studentsInMajor" value="${entry.value}" />
		    <p class="card-description">${majorName} 지도학생 ${studentsInMajor.size()}명</p>
		
		    <c:forEach var="student" items="${studentsInMajor}">
		        <div class="student-item">
		            <div class="student-info">
		                <h4>${student.memberName}</h4>
		                <div class="student-meta">
		    				${student.memberNumber} · ${student.currentYear}학년 · 누적 ${student.memberCredit}학점 · ${student.memberCondition}
						</div>
						<div class="student-email-phone" style="font-size: 14px;">
						    ${student.memberEmail} &nbsp; · &nbsp; ${student.memberPhone}
						</div>
		                <div class="student-courses" style="font-size: 14px;">
		                    <c:forEach var="grade" items="${enrollGradeList}">
		                        <c:if test="${grade.memberNumber == student.memberNumber}">
		                            <span>강의명 : ${grade.courseName}(학점 : ${grade.enrollGrade})</span>
		                        </c:if>
		                    </c:forEach>
		                </div>
		            </div>
		        </div>
		    </c:forEach>
		</c:forEach>
		    </div>
		</div>
    </div>
  </main>
>>>>>>> chattingTest2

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
<<<<<<< HEAD
    let eventSource = null; // SSE 연결 객체
	// 페이지 로드 시 실행
=======
    let eventSource = null;

>>>>>>> chattingTest2
    document.addEventListener('DOMContentLoaded', function() {
      const memberNumber = '${MEMBER_NUMBER}';
      
      if (memberNumber) {
<<<<<<< HEAD
        connectSSE(memberNumber);	// SSE 연결 시작
     	// 브라우저 알림 권한 요청
=======
        connectSSE(memberNumber);
        
>>>>>>> chattingTest2
        if (Notification.permission === "default") {
          Notification.requestPermission();
        }
      }
    });
<<<<<<< HEAD
 	// SSE 서버 연결
    function connectSSE(memberNumber) {
      eventSource = new EventSource('/attendance/professor/connect/' + memberNumber);
		// 연결 성공 이벤트      
      eventSource.addEventListener('connected', function(e) {
        console.log('✅ SSE 연결 성공:', e.data);	
      });
   		// 새 증빙서류 제출 이벤트
      eventSource.addEventListener('newDocument', function(e) {
        const document = JSON.parse(e.data);	// JSON 파싱
        console.log('📄 새 증빙서류:', document);
        
        showBrowserNotification(document);	// 브라우저 알림
        showToast(document.memberName + '님이 증빙서류를 제출했습니다');	// 토스트 메시지
     	// 출석 탭이 활성화되어 있으면 UI 업데이트
=======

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
        
>>>>>>> chattingTest2
        if (document.getElementById('attendance-tab').classList.contains('active')) {
          addNewDocumentToUI(document);
        }
      });
      
<<<<<<< HEAD
   		// 연결 오류 처리 및 자동 재연결
=======
>>>>>>> chattingTest2
      eventSource.onerror = function(error) {
        console.error('❌ SSE 연결 오류:', error);
        eventSource.close();
        
<<<<<<< HEAD
     	// 5초 후 재연결 시도
=======
>>>>>>> chattingTest2
        setTimeout(() => {
          console.log('🔄 SSE 재연결 시도...');
          connectSSE(memberNumber);
        }, 5000);
      };
    }
<<<<<<< HEAD
 	// 브라우저 데스크톱 알림 표시
=======

>>>>>>> chattingTest2
    function showBrowserNotification(document) {
      if (Notification.permission === "granted") {
        new Notification("새 증빙서류 제출", {
          body: document.memberName + '님이 ' + document.courseName + ' 증빙서류를 제출했습니다.',
          icon: '/images/notification-icon.png'
        });
      }
    }
<<<<<<< HEAD
 	// 화면 우측 상단 토스트 메시지 표시
    function showToast(message) {
    	// 토스트 컨테이너 생성 또는 찾기
=======

    function showToast(message) {
>>>>>>> chattingTest2
      let toastContainer = document.querySelector('.toast-container');
      if (!toastContainer) {
        toastContainer = document.createElement('div');
        toastContainer.className = 'toast-container';
        toastContainer.style.cssText = 'position:fixed; top:20px; right:20px; z-index:10000;';
        document.body.appendChild(toastContainer);
      }
<<<<<<< HEAD
   		// 토스트 메시지 생성 토스트(Toast) = 알림 메시지 창 
=======
      
>>>>>>> chattingTest2
      const toast = document.createElement('div');
      toast.className = 'toast';
      toast.style.cssText = 'background:#323232; color:white; padding:16px 24px; border-radius:8px; margin-bottom:10px; box-shadow:0 4px 12px rgba(0,0,0,0.3);';
      toast.textContent = message;
      toastContainer.appendChild(toast);
<<<<<<< HEAD
      // 3초 후 자동 제거
=======
      
>>>>>>> chattingTest2
      setTimeout(() => {
        toast.style.opacity = '0';
        toast.style.transition = 'opacity 0.3s';
        setTimeout(() => toast.remove(), 300);
      }, 3000);
    }
<<<<<<< HEAD
 	// 새 증빙서류 항목을 UI에 추가
    function addNewDocumentToUI(document) {
      const container = document.querySelector('#attendance-tab .card');
      if (!container) return;
   		// 새 항목 HTML 생성 (노란색 하이라이트)
=======

    function addNewDocumentToUI(document) {
      const container = document.querySelector('#attendance-tab .card');
      if (!container) return;
      
>>>>>>> chattingTest2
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
<<<<<<< HEAD
     // 목록 맨 위에 삽입
      const cardHeader = container.querySelector('.card-header');
      cardHeader.insertAdjacentHTML('afterend', newItemHTML);
   		// 3초 후 하이라이트 제거
=======
      
      const cardHeader = container.querySelector('.card-header');
      cardHeader.insertAdjacentHTML('afterend', newItemHTML);
      
>>>>>>> chattingTest2
      setTimeout(() => {
        const newItem = cardHeader.nextElementSibling;
        if (newItem) {
          newItem.style.background = '';
          newItem.style.borderLeft = '';
        }
      }, 3000);
    }// SSE 코드 종료
    
<<<<<<< HEAD
    
=======
>>>>>>> chattingTest2
    //증빙서류제출에 따른 처리시 제출 서류 화면 미리보기 (함수가 호출될 때 전달받은 attendId)
 	function attendFilePreview(attendId){	
		//console.log("1. 받은 attendId:", attendId);
		 		    
		// JSP가 파싱 못하게 이스케이프
		const url = "/previewAttendFile?attendId=" + attendId;  // 
		console.log("2. 만들어진 URL:", url);
		
		//화면 크기
		window.open(url, 'AttendFilePreview', 
		`width=1200,height=800,left=300,top=300,resizable=yes,scrollbars=yes`);
    }		

  </script>
</body>
</html>
