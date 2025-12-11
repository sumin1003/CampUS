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
    e.preventDefault();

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
    e.preventDefault();

    $.ajax({
      type: "POST",
      url: "/mypage/updateLoginInfo",
      data: $(this).serialize(),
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
  
  // ⭐ 회원 탈퇴 버튼 클릭
  $("#deleteAccountBtn").on("click", function() {
    // 확인 대화상자
    if (!confirm("정말로 탈퇴하시겠습니까?\n\n탈퇴 시 다음 데이터가 처리됩니다:\n- 친구 관계 및 채팅 메시지 삭제\n- 개인정보 영구 삭제\n\n이 작업은 되돌릴 수 없습니다.")) {
      return;
    }
    
    // 재확인
    if (!confirm("마지막 확인입니다.\n정말로 회원 탈퇴를 진행하시겠습니까?")) {
      return;
    }
    
    $.ajax({
      type: "POST",
      url: "/mypage/delete",
      success: function(result) {
        if (result === "SUCCESS") {
          alert("회원 탈퇴가 완료되었습니다.\n그동안 이용해 주셔서 감사합니다.");
          window.location.href = "/login?withdrawal=success";
        } else if (result === "NOT_LOGIN") {
          alert("로그인이 필요합니다.");
          window.location.href = "/login";
        } else if (result === "NO_MEMBER") {
          alert("회원 정보를 찾을 수 없습니다.");
          window.location.href = "/login";
        } else if (result === "ALREADY_DELETED") {
          alert("이미 탈퇴한 회원입니다.");
          window.location.href = "/login";
        } else {
          alert("회원 탈퇴 중 오류가 발생했습니다.\n잠시 후 다시 시도해주세요.");
        }
      },
      error: function() {
        alert("서버 오류가 발생했습니다.\n잠시 후 다시 시도해주세요.");
      }
    });
  });
});