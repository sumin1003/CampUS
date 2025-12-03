<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header class="header">
  <div class="header-content">
    <%-- 로고 (역할별 대시보드 링크) --%>
    <a href="
      <c:choose>
        <c:when test='${SESSION_MEMBER.member_role eq "STUDENT"}'>/student/dashboard</c:when>
        <c:when test='${SESSION_MEMBER.member_role eq "PROFESSOR"}'>/professor/professor_dashboard</c:when>
        <c:when test='${SESSION_MEMBER.member_role eq "ADMIN"}'>/admin/admin_dashboard</c:when>
        <c:otherwise>/dashboard</c:otherwise>
      </c:choose>
    " class="logo">CampUS</a>
    
    <link rel="stylesheet" href="<c:url value='/css/dashboard_style.css' />">
    <link rel="stylesheet" href="<c:url value='/css/common.css' />">

    <%-- 네비게이션 메뉴 (역할별로 다름) --%>
    <nav>
      <ul class="nav-menu">
        <c:choose>
          <%-- 학생 메뉴 --%>
          <c:when test="${SESSION_MEMBER.member_role eq 'STUDENT'}">
            <li><a href="/student/student_dashboard">대시보드</a></li>
            <li><a href="/student/timetable">시간표</a></li>
            <li><a href="/student/courses">강의조회</a></li>
            <li><a href="/student/community">커뮤니티</a></li>
            <li><a href="/student/attendance">출석관리</a></li>
            <li><a href="/student/graduation">졸업관리</a></li>
            <li><a href="/student/chat">채팅</a></li>
          </c:when>
          
          <%-- 교수 메뉴 (비어있음) --%>
          <c:when test="${SESSION_MEMBER.member_role eq 'PROFESSOR'}">
            <li></li>
          </c:when>
          
          <%-- 관리자 메뉴 (비어있음) --%>
          <c:when test="${SESSION_MEMBER.member_role eq 'ADMIN'}">
            <li></li>
          </c:when>
        </c:choose>
      </ul>
    </nav>
    
    <div class="user-menu">
      <%-- 로그인 상태 --%>
      <c:if test="${not empty SESSION_MEMBER}">
        <div class="user-info">
          <%-- 사용자 이름 표시 --%>
          <div class="user-name">
            <c:choose>
              <c:when test="${not empty member_name}">
                ${member_name}
              </c:when>
              <c:otherwise>
                회원
              </c:otherwise>
            </c:choose>
          </div>

          <%-- 역할 표시 (역할별로 다름) --%>
          <div class="user-role">
            <c:choose>
              <%-- 학생: SNS 로그인 여부 표시 --%>
              <c:when test="${SESSION_MEMBER.member_role eq 'STUDENT'}">
                <c:choose>
                  <c:when test="${SNS_TYPE eq 'KAKAO'}">
                    카카오 로그인
                  </c:when>
                  <c:when test="${SNS_TYPE eq 'NAVER'}">
                    네이버 로그인
                  </c:when>
                  <c:when test="${SNS_TYPE eq 'GOOGLE'}">
                    구글 로그인
                  </c:when>
                  <c:otherwise>
                    일반 로그인
                  </c:otherwise>
                </c:choose>
              </c:when>
              
              <%-- 교수: 학과 표시 또는 "교수" --%>
              <c:when test="${SESSION_MEMBER.member_role eq 'PROFESSOR'}">
              	 교수
                <c:choose>
                  <c:when test="${not empty major_id}">
                    ${major_id}
                  </c:when>
                  <c:otherwise>
                    교수
                  </c:otherwise>
                </c:choose>
              </c:when>
              
              <%-- 관리자: "관리자" 표시 --%>
              <c:when test="${SESSION_MEMBER.member_role eq 'ADMIN'}">
                관리자
              </c:when>
            </c:choose>
          </div>
        </div>

        <%-- 버튼 표시 (역할별로 다름) --%>
        <c:choose>
          <%-- 학생만 마이페이지 + 로그아웃 --%>
          <c:when test="${SESSION_MEMBER.member_role eq 'STUDENT'}">
            <a href="/student/mypage" class="btn btn-outline" style="background-color: #5b7cfa; color: white">마이페이지</a>
            <a href="/logout" class="btn btn-outline">로그아웃</a>
          </c:when>
          
          <%-- 교수/관리자는 로그아웃만 --%>
          <c:otherwise>
            <a href="/logout" class="btn btn-outline">로그아웃</a>
          </c:otherwise>
        </c:choose>
      </c:if>

      <%-- 로그아웃 상태 --%>
      <c:if test="${empty SESSION_MEMBER}">
        <a href="/login" class="btn btn-outline" style="background-color: #5b7cfa; color: white">로그인</a>
        <a href="/signup_step1" class="btn btn-outline">회원가입</a>
      </c:if>
    </div>
  </div>
</header>