<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!-- CSS 포함 -->
<%-- <link rel="stylesheet" href="<c:url value='/css/common.css'/>"> --%>
<link rel="stylesheet" href="<c:url value='/css/dashboard_style.css'/>">

<!-- 헤더 구조 -->
<header class="header">
  <div class="header-content">
    <a href="<c:choose>
                <c:when test='${MEMBER_ROLE eq "STUDENT"}'>/student_dashboard</c:when>
                <c:when test='${MEMBER_ROLE eq "PROFESSOR"}'>/professor_dashboard</c:when>
                <c:when test='${MEMBER_ROLE eq "ADMIN"}'>/admin_dashboard</c:when>
                <c:otherwise>/dashboard</c:otherwise>
             </c:choose>" 
       class="logo">CampUS</a>

    <nav>
      <ul class="nav-menu">
        <c:choose>
          <c:when test="${MEMBER_ROLE eq 'STUDENT'}">
            <li><a href="/student_dashboard">대시보드</a></li>
            <li><a href="/timetable">시간표</a></li>
            <li><a href="/courses">강의조회</a></li>
            <li><a href="/community">커뮤니티</a></li>
            <li><a href="/attendance">출석관리</a></li>
            <li><a href="/graduation">졸업관리</a></li>
            <li><a href="/chat">채팅</a></li>
          </c:when>
          <c:when test="${MEMBER_ROLE eq 'PROFESSOR'}">
            <%-- 교수 메뉴 추가 가능 --%>
          </c:when>
          <c:when test="${MEMBER_ROLE eq 'ADMIN'}">
            <%-- 관리자 메뉴 추가 가능 --%>
          </c:when>
        </c:choose>
      </ul>
    </nav>

    <div class="user-menu">
      <c:if test="${not empty MEMBER_NUMBER}">
        <div class="user-info">
          <div class="user-name">
            <c:choose>
              <c:when test="${not empty member_name}">${member_name}</c:when>
              <c:otherwise>회원</c:otherwise>
            </c:choose>
          </div>
          <div class="user-role">
            <c:choose>
              <c:when test="${MEMBER_ROLE eq 'STUDENT'}">
                <c:choose>
                  <c:when test="${SNS_TYPE eq 'KAKAO'}">카카오 로그인</c:when>
                  <c:when test="${SNS_TYPE eq 'NAVER'}">네이버 로그인</c:when>
                  <c:when test="${SNS_TYPE eq 'GOOGLE'}">구글 로그인</c:when>
                  <c:otherwise>일반 로그인</c:otherwise>
                </c:choose>
              </c:when>
              <c:when test="${MEMBER_ROLE eq 'PROFESSOR'}">
                <c:choose>
                  <c:when test="${not empty major_id}">${major_id}</c:when>
                  <c:otherwise>교수</c:otherwise>
                </c:choose>
              </c:when>
              <c:when test="${MEMBER_ROLE eq 'ADMIN'}">관리자</c:when>
            </c:choose>
          </div>
        </div>

        <c:choose>
          <c:when test="${MEMBER_ROLE eq 'STUDENT'}">
            <a href="/mypage" class="btn btn-mypage">마이페이지</a>
            <a href="/logout" class="btn btn-outline">로그아웃</a>
          </c:when>
          <c:otherwise>
            <a href="/logout" class="btn btn-outline">로그아웃</a>
          </c:otherwise>
        </c:choose>
      </c:if>

      <c:if test="${empty MEMBER_NUMBER}">
        <a href="/login" class="btn btn-outline">로그인</a>
        <a href="/signup_step1" class="btn btn-outline">회원가입</a>
      </c:if>
    </div>
  </div>
</header>

<!-- JS 포함 -->
<script src="<c:url value='/js/header.js'/>"></script>
