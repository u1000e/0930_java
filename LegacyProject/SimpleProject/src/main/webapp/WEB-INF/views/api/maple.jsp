<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<jsp:include page="../include/header.jsp" />
	
	
	<div class="content">
		<div class="innerOuter">
			<h2 style="margin-bottom:80px;">메이플 스토리~</h2>
			
			<input type="text" id="name" />
			<button id="btn">조회</button>
			
			<div id="result" style="display:none;">
				<img id="img" alt="캐릭터이미지" />
				<p>이름 : <span id="character_name"></span></p>
				<p>길드명 : <span id="guild"></span> </p>
				<p>레벨 : <span id="level"></span></p>
			</div>
	
	
			
			<script>
				$('#btn').click(function() {
					$.ajax({
						url : '/spring/api/maple',
						data : {
							name : $('#name').val()
						},
						success : result => {
							//console.log(result);		
							$('#img').attr('src', result.character_image);
							$('#character_name').text(result.character_name);
							$('#guild').text(result.character_guild_name || '없음');
							$('#level').text(result.character_level);
							$('#result').show();
						}
					});
				});
			</script>
			
			<hr>
			
			<button class="btn btn-lg btn-primary" id="notice">메이플 공지사항 보기</button>
			
			<script>
				$('#notice').click(() => {
					$.ajax({
						url : "/spring/api/maple/notice",				
						success : result => {
							// console.log(result);
							const notices = result.notice.map(n => `
															<div style="display:flex">
																<div style="flex : 1">\${n.notice_id}</div>
																<div style="flex : 3">\${n.title}</div>
																<div style="flex : 1">
																	<a href="\${n.url}" target="_blank">이동하기</a>
																</div>
															</div>
															`).join('');
							
							document.querySelector("#notice-list").innerHTML = notices;
						}
					});			
				});
			</script>
		
			<div id="notice-list">
			
			</div>
			
			<hr />
			
			<button id="board" class="btn btn-success">게시글 보기</button>
			
			<script>
				$("#board").click(() => {
					$.ajax({
						url : '/spring/api/boards?page=1',
						success : result => {
							console.log(result);
						}
					})
				})
			</script>
			
			<input type="text" id="detail" />
			<button id="board-detail">상세보기</button>
			
			<script>
				$("#board-detail").click(() => {
					const $num = $('#detail').val();
					$.ajax({
						url : `/spring/api/boards/\${$num}`,
						success : result => {
							console.log(result);
						}
					});
				});
			</script>
			
			
	
		</div>
	</div>
	
	<jsp:include page="../include/footer.jsp" />
	
</body>
</html>