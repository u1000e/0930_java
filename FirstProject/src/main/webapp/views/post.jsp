<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
	// 이 구문은 스크립틀릿(scriptlet)이라고 함
	// 특 : 자바코드 걍 쓸 수 있음
	String shopName = (String)request.getAttribute("shopName");
	String address = (String)request.getAttribute("address");
	List<String> names = (List<String>)request.getAttribute("names");
	
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>국밥 등록 응답 페이지</title>
</head>
<body>

	response => items.map( e=> `<div>sddsfsdfsd</div>`);
	

	<h1><%= shopName %></h1>
	<p>주소지 : <%= address %>입니다.</p>
	<hr />
	
	<% if(names.isEmpty()) { %>
		<p style="color : red">이름이 존재하지 않습니다.</p>	
	<% } else { %>
		<ul>
			<% for(int i = 0; i < names.size(); i++) { %>
				<li><%= names.get(i) %></li>
			<% } %>
		</ul>
	<% } %>
	
	<h1>${ shopName }</h1>
	<p>주소지 : ${ address }입니다.</p>
	
	<c:forEach var="p" items="${names}" >
		<li>${ p }</li>
	</c:forEach>
	
	<pre>
		MVC Model 2
		
		(역할 나누기)
		
		JSP는 출력만해야지 					    => View
		
		Servlet은 요청을 받고 흐름을 제어        => Controller
		
		일반 Java 클래스는 로직과 데이터를 맡아야지 => Model
	
	
	</pre>
	
	
	
	
	
	
	
	
</body>
</html>