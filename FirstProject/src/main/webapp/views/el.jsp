<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>요렇게??</h1>
	
	<!-- 뒷단에서 받아온 출력하고 싶은내용 -->
	<%= (String)request.getAttribute("test") %>
	
	

</body>
</html>