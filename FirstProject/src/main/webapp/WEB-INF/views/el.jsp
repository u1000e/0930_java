<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.kh.servlet.Person"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>EL 및 JSTL 공부하기</title>
</head>
<body>
	<h1>열심히 열심히 만들기</h1>
	<%
		Person student = (Person)request.getAttribute("student");
	%>
	
	<p>
		<label>학생의 이름 : <%= student.getName() %></label>
		<label>학생의 주소 : <%= student.getAddress() %></label>
	</p>
	
	<hr>
	
	<h3>EL구문 사용해보기</h3>
	
	학생의 이름 : ${ student.name } <br/>
	학생의 주소 : ${ student.address } <br/>
	<!-- 
		EL 구문의 동작 원리
		
		.name => getName()
		내부적으로 getter메소드를 찾아서 호출해서 값을 출력해주는 구조
		
		student => value가 Person타입 객체
		Person객체의 필드값을 출력하고자 할 때 키값.필드명을 작성하면
		해당 필드에 네이밍컨벤션에 부합하는 getter를 찾아서 호출해줌
	-->
	
	<button onclick="hwang();">황비홍 버튼</button>
	
	<script>
		function hwang(){
			const str = '점심밥';
			alert(`문자열은 : \${str}`);
		}
	</script>
	
	<% System.out.println(2); %>
	
	<p>없는 키값 출력하는경우</p>
	<%--
		<p>출력식을 씀 : <%= sdfjsfdiosfdij %></p>
	--%>
	<p>EL구문을 씀 : ${ sfdifsdiosfdijosfdio }</p>
	
	num : ${ num } <br>
	str : ${ str } <br>
	list : ${ list } <br>
	
	${ 1 + 2 } / ${ 2 - 3 } / ${ num * 10 } / ${ num / num } / ${ num % num } <br/>
	${ 2 > 1 } / ${ 2 < 1 } / ${ 3 >= 2 } / ${ 3 <= 4 }
	
	<hr>
	
	나눗셈 => ${ 10 / 3 } ==> ${ 10 div 3 } <br>
	모듈러 => ${ 10 % 3 } ==> ${ 10 mod 3 } <br>
	
	<h4>대소비교</h4>
	
	${ 10 > 3 } ==> ${ 10 gt 3 } <br>
	${ 10 < 3 } ==> ${ 10 lt 3 } <br>
	${ 10 >= 3} ==> ${ 10 ge 3 } <br>
	${ 10 <= 3 } ==> ${ 10 le 3 } <br>
	
	<h4>동등비교</h4>
	
	${ 10 == 3 } 또는 ${ 10 eq 3 } <br>
	${ 10 != 3 } 또는 ${ 10 ne 3 } <br>
	
	${ "안녕" eq '안녕' || false or true } 또는 ${ "안녕" == '안녕' && true and true }
	
	<hr>
	
	
	${ !empty list } <br>
	${ student ne null }
	
	
	
	
	
	
	
	
	
	
	
	

</body>
</html>