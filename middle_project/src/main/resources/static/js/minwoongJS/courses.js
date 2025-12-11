$(document).ready(function() {
	//화면 실행 되었을 때 모든 강의 List 불러오기
	selectCourses({pageNum : 1});
	
	
	//검색 input Enter로 키워드 검색 했을 때
	$(".search-input-wrapper input").keyup(function(e) {
		if (e.keyCode == 13) {
			$(this).trigger("enterKey");
		}
	});

	$(".search-input-wrapper input").bind("enterKey", function(e) {
		let searchType = $(".form-select").find(":selected").val()
		let searchKey = $(".search-input-wrapper input").val().trim();
		
		if (searchType=="default") {
			alert("카테고리를 선택해주세요"); return;
		}
		if (searchKey=="") {
			alert("키워드를 입력해주세요"); return;
		}
		
		let param = {
			searchType : searchType
			, searchKey : searchKey
		}
		selectCourses(param);

	});
	
	//
	function selectCourses(param) {
		console.log(param);
		$.ajax ({
			type: 'get'
			, url: '/selectCourses'
			, data: param
			, success: function(result) {
				
			}
		})
	}

})