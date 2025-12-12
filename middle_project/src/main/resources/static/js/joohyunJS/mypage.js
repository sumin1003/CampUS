// ====================================================================
// ⭐ 탭 전환
// ====================================================================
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



// ====================================================================
// ⭐ 아코디언 토글 (수정)
// ====================================================================
function setupAccordionToggle(headerSelector, containerSelector, deleteButtonId, ajaxFunction) {
    
    console.log('🔧 아코디언 설정:', headerSelector, containerSelector);
    
    $(headerSelector).off('click').on('click', function (e) {
        e.preventDefault();
        
        console.log('📌 아코디언 클릭됨:', headerSelector);

        const $item = $(this).closest('.accordion-item');
        const isActive = $item.hasClass('active');

        // 모든 아코디언 닫기
        $('.accordion-item').removeClass('active');

        // 클릭한 아코디언이 닫혀있었다면 열기
        if (!isActive) {
            console.log('✅ 아코디언 열기');
            $item.addClass('active');

            const $container = $(containerSelector);
            
            console.log('📦 컨테이너 발견:', $container.length > 0);

            // 데이터가 로드되지 않았으면 AJAX 호출
            if ($container.find('table').length === 0) {
                console.log('🔄 AJAX 호출 시작');
                ajaxFunction($container, deleteButtonId);
            } else {
                console.log('✅ 이미 로드된 데이터 있음');
            }
        } else {
            console.log('❌ 아코디언 닫기');
        }
    });
}



// ====================================================================
// ⭐ 게시글 AJAX
// ====================================================================
function fetchPosts($container, deleteButtonId) {

    console.log('📡 게시글 AJAX 요청 시작');
    
    $container.html('<p style="text-align:center; color:#666; padding:20px;">게시글 목록을 불러오는 중...</p>');
    $(deleteButtonId).hide();

    $.ajax({
        type: "GET",
        url: "/mypage/myPost",
        dataType: "json",
        success: function (postList) {
            
            console.log('✅ 게시글 응답 받음:', postList);
            
            $container.empty();

            if (!postList || postList === null) {
                $container.html('<p style="color:red; text-align:center; padding:20px;">로그인이 필요합니다.</p>');
                return;
            }

            if (postList.length === 0) {
                $container.html('<p style="color:#666; text-align:center; padding:20px;">작성한 게시글이 없습니다.</p>');
                return;
            }

            let html = `
                <table class="table table-hover">
                    <thead>
                      <tr>
                        <th style="width:50px;"><input type="checkbox" id="checkAllPosts"></th>
                        <th style="width:80px;">번호</th>
                        <th>제목</th>
                        <th style="width:120px;">작성일</th>
                        <th style="width:80px;">조회수</th>
                      </tr>
                    </thead>
                    <tbody>
            `;

            $.each(postList, function (index, post) {
                let postDate = post.POST_DATE;
                if (postDate) {
                    postDate = new Date(postDate).toISOString().split('T')[0];
                }
                
                html += `
                    <tr>
                        <td><input type="checkbox" name="postId" value="${post.POST_ID}"></td>
                        <td>${index + 1}</td>
                        <td><a href="/post_detail?post_id=${post.POST_ID}">${post.POST_TITLE || '제목 없음'}</a></td>
                        <td>${postDate || '-'}</td>
                        <td>${post.POST_VIEW || 0}</td>
                    </tr>
                `;
            });

            html += "</tbody></table>";
            $container.html(html);

            console.log('✅ 게시글 테이블 렌더링 완료');
            
            $(deleteButtonId).show();
            attachPostDeleteHandler();
        },
        error: function (xhr, status, error) {
            console.error("❌ 게시글 조회 오류:", error);
            console.error("상태:", status);
            console.error("응답:", xhr.responseText);
            
            $container.html('<p style="color:red; text-align:center; padding:20px;">게시글을 불러오는 중 오류가 발생했습니다.</p>');
            $(deleteButtonId).hide();
        }
    });
}



// ====================================================================
// ⭐ 댓글 AJAX
// ====================================================================
function fetchComments($container, deleteButtonId) {

    console.log('📡 댓글 AJAX 요청 시작');
    
    $container.html('<p style="text-align:center; color:#666; padding:20px;">댓글 목록을 불러오는 중...</p>');
    $(deleteButtonId).hide();

    $.ajax({
        type: "GET",
        url: "/mypage/myComments",
        dataType: "json",
        success: function (commentList) {
            
            console.log('✅ 댓글 응답 받음:', commentList);
            
            $container.empty();

            if (!commentList || commentList === null) {
                $container.html('<p style="color:red; text-align:center; padding:20px;">로그인이 필요합니다.</p>');
                return;
            }

            if (commentList.length === 0) {
                $container.html('<p style="color:#666; text-align:center; padding:20px;">작성한 댓글이 없습니다.</p>');
                return;
            }

            let html = `
                <table class="table table-hover">
                    <thead>
                        <tr>
                            <th style="width:50px;"><input type="checkbox" id="checkAllComments"></th>
                            <th style="width:80px;">번호</th>
                            <th>내용</th>
                            <th style="width:120px;">작성일</th>
                            <th style="width:200px;">게시글</th>
                        </tr>
                    </thead>
                    <tbody>
            `;

            $.each(commentList, function (index, c) {
                let commentDate = c.COMMENTS_DATE;
                if (commentDate) {
                    commentDate = new Date(commentDate).toISOString().split('T')[0];
                }
                
                let content = c.COMMENTS_CONTENT || '';
                if (content.length > 50) {
                    content = content.substring(0, 50) + '...';
                }
                
                html += `
                    <tr>
                        <td><input type="checkbox" name="commentId" value="${c.COMMENTS_ID}"></td>
                        <td>${index + 1}</td>
                        <td>${content}</td>
                        <td>${commentDate || '-'}</td>
                        <td><a href="/post_detail?post_id=${c.POST_ID}">${c.POST_TITLE || '삭제된 게시글'}</a></td>
                    </tr>
                `;
            });

            html += "</tbody></table>";
            $container.html(html);

            console.log('✅ 댓글 테이블 렌더링 완료');
            
            $(deleteButtonId).show();
            attachCommentDeleteHandler();
        },
        error: function (xhr, status, error) {
            console.error("❌ 댓글 조회 오류:", error);
            console.error("상태:", status);
            console.error("응답:", xhr.responseText);
            
            $container.html('<p style="color:red; text-align:center; padding:20px;">댓글을 불러오는 중 오류가 발생했습니다.</p>');
            $(deleteButtonId).hide();
        }
    });
}



// ====================================================================
// ⭐ 게시글 삭제
// ====================================================================
function attachPostDeleteHandler() {

    $("#checkAllPosts").off('click').on('click', function () {
        $('input[name="postId"]').prop('checked', $(this).prop('checked'));
    });

    $("#deleteSelectedPosts").off('click').on('click', function () {

        const ids = $('input[name="postId"]:checked').map(function () {
            return parseInt($(this).val());
        }).get();

        if (ids.length === 0) {
            alert("삭제할 게시글을 선택하세요.");
            return;
        }

        if (!confirm(ids.length + "개의 게시글을 삭제하시겠습니까?")) return;

        $.ajax({
            type: "POST",
            url: "/mypage/deletePosts",
            contentType: "application/json",
            data: JSON.stringify(ids),
            success: function (res) {

                if (res === "SUCCESS") {
                    alert("삭제 완료");
					fetchPosts($('#myPostsContainer'), '#deleteSelectedPosts');
                } else {
                    alert("오류: " + res);
                }
            },
            error: function () {
                alert("서버 오류");
            }
        });
    });
}



// ====================================================================
// ⭐ 댓글 삭제
// ====================================================================
function attachCommentDeleteHandler() {

    $("#checkAllComments").off('click').on('click', function () {
        $('input[name="commentId"]').prop('checked', $(this).prop('checked'));
    });

    $("#deleteSelectedComments").off('click').on('click', function () {

        const ids = $('input[name="commentId"]:checked').map(function () {
            return parseInt($(this).val());
        }).get();

        if (ids.length === 0) {
            alert("삭제할 댓글을 선택하세요.");
            return;
        }

        if (!confirm(ids.length + "개의 댓글을 삭제하시겠습니까?")) return;

        $.ajax({
            type: "POST",
            url: "/mypage/deleteComments",
            contentType: "application/json",
            data: JSON.stringify(ids),
            success: function (res) {
                if (res === "SUCCESS") {
                    alert("삭제 완료");
                    fetchComments($('#myCommentsContainer'), '#deleteSelectedComments');
                } else {
                    alert("오류: " + res);
                }
            },
            error: function () {
                alert("서버 오류");
            }
        });
    });
}



// ====================================================================
// ⭐ DOM Ready - 이벤트 한 번만 바인딩
// ====================================================================
$(document).ready(function () {

    console.log('🚀 mypage.js 로드 완료');

    // 게시글 아코디언
    setupAccordionToggle('.myPosts-header', '#myPostsContainer', '#deleteSelectedPosts', fetchPosts);

    // 댓글 아코디언
    setupAccordionToggle('.myComments-header', '#myCommentsContainer', '#deleteSelectedComments', fetchComments);


    // ---------------------------
    // ⭐ 비밀번호 변경
    // ---------------------------
    $("#passwordForm").on("submit", function (e) {
        e.preventDefault();

        $.ajax({
            type: "POST",
            url: "/mypage/updatePassword",
            data: $(this).serialize(),
            success: function (r) {
                const msg = $("#passwordMessage");

                if (r === "SUCCESS") msg.css("color", "green").text("비밀번호 변경 완료");
                else if (r === "NOT_MATCH") msg.css("color", "red").text("현재 비밀번호가 맞지 않습니다.");
                else if (r === "NOT_SAME") msg.css("color", "red").text("새 비밀번호 확인이 일치하지 않습니다.");
                else if (r === "NO_CHANGE") msg.css("color", "red").text("기존 비밀번호와 동일합니다.");
                else msg.css("color", "red").text("오류 발생");
            },
            error: function () {
                $("#passwordMessage").css("color", "red").text("서버 오류");
            }
        });
    });



    // ---------------------------
    // ⭐ 로그인 정보 수정
    // ---------------------------
    $("#LoginInfoForm").on("submit", function (e) {
        e.preventDefault();

        $.ajax({
            type: "POST",
            url: "/mypage/updateLoginInfo",
            data: $(this).serialize(),
            success: function (r) {
                const msg = $("#updateMessage");

                if (r === "SUCCESS") msg.css("color", "green").text("수정 완료");
                else if (r === "NO_CHANGE") msg.css("color", "red").text("변경 사항 없음");
                else if (r === "DUPLICATE") msg.css("color", "red").text("중복된 정보입니다.");
                else msg.css("color", "red").text("오류 발생");
            },
            error: function () {
                $("#updateMessage").css("color", "red").text("서버 오류");
            }
        });
    });



    // ---------------------------
    // ⭐ 회원 탈퇴
    // ---------------------------
    $("#deleteAccountBtn").on("click", function () {

        if (!confirm("정말 탈퇴하시겠습니까?")) return;
        if (!confirm("정말로 진행하시겠습니까? 마지막 확인입니다.")) return;

        $.ajax({
            type: "POST",
            url: "/mypage/delete",
            success: function (r) {
                if (r === "SUCCESS") {
                    alert("탈퇴되었습니다.");
                    location.href = "/login?withdrawal=success";
                } else {
                    alert("오류: " + r);
                }
            },
            error: function () {
                alert("서버 오류");
            }
        });
    });

});