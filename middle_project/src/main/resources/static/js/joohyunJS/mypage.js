// mypage.jsp JavaScript
function showTab(tabName) {
  // 모든 탭 숨기기
  document.querySelectorAll('.tab-content').forEach(tab => {
    tab.classList.remove('active');
  });
  document.querySelectorAll('.tab-button').forEach(btn => {
    btn.classList.remove('active');
  });

  // 선택된 탭 보이기
  document.getElementById(tabName + '-tab').classList.add('active');
  event.target.classList.add('active');
}

// jQuery ready
$(document).ready(function() {
  // 비밀번호 변경 폼 제출
  $("#passwordForm").on("submit", function(e){
    e.preventDefault(); // 기존 submit 막기

    $.ajax({
      type: "POST",
      url: "/mypage/updatePassword",
      data: $(this).serialize(),
      success: function(result){
        if (result === "SUCCESS") {
          $("#passwordMessage").css("color", "green").text("비밀번호가 성공적으로 변경되었습니다.");
        } else if (result === "NOT_MATCH") {
          $("#passwordMessage").css("color", "red").text("현재 비밀번호가 올바르지 않습니다.");
        } else if (result === "NOT_SAME") {
          $("#passwordMessage").css("color", "red").text("새 비밀번호와 확인이 일치하지 않습니다.");
        } else if (result === "NO_CHANGE") {
          $("#passwordMessage").css("color", "red").text("기존 비밀번호와 동일합니다.");    
        } else if (result === "NOT_LOGIN") {
          $("#passwordMessage").css("color", "red").text("로그인이 필요합니다.");                  
        } else {
          $("#passwordMessage").css("color", "red").text("오류가 발생했습니다.");
        }
      },
      error: function(){
        $("#passwordMessage")
          .css("color", "red")
          .text("서버 오류가 발생했습니다.");
      }
    });
  });
  
  // 로그인 정보 수정 폼 제출
  $("#LoginInfoForm").on("submit", function (e) {
    e.preventDefault(); // 기존 submit 막기

    $.ajax({
      type: "POST",
      url: "/mypage/updateLoginInfo",
      data: $(this).serialize(), // form 데이터를 그대로 전송
      success: function(result){
        if (result === "SUCCESS") {
          $("#updateMessage").css("color", "green").text("회원정보가 수정되었습니다.");
        } else if (result === "NO_CHANGE") {
          $("#updateMessage").css("color", "red").text("변경된 내용이 없습니다.");
        } else if (result === "DUPLICATE") {
          $("#updateMessage").css("color", "red").text("이미 사용 중인 이메일 또는 전화번호입니다.");    
        } else if (result === "NOT_LOGIN") {
          $("#updateMessage").css("color", "red").text("로그인이 필요합니다.");
        } else {
          $("#updateMessage").css("color", "red").text("오류가 발생했습니다.");
        }
      },
      error: function(){
        $("#updateMessage").css("color", "red").text("서버 오류가 발생했습니다.");
      }
    });
  });
});