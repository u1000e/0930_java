package com.kh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/a")
public class MyFirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	// Servlet이 해야할일
	// init() => service() => doGet()/doPost() => destroy() => 서블릿 생명주기
	// 웹 서버가 요청을 받으면 외부 프로그램을 실행하고 출력값을 응답으로 보내줌
	// 소켓 연결, HTTP파싱, 스레드 관리, 서블릿의 생명주기 관리 => 톰캣 => 싱글톤패턴으로 객체 하나만만들어서 사용
	// --------------------------------------------------------------------
	// 웹 개발자의 하는일 : 컨테이너가 만들어준거가지고 doGet / doPost 채우기
       
    public MyFirstServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// System.out.println("Get방식으로 URL요청함");
		// 요청 보낸 쪽 => VIEW
		// URL => Get방식으로 요청 시 doGet()가 호출됨
		/*
		 * 첫 번째 매개변수 : HttpServletRequest 타입에는 요청 시 전달된 내용들이 담김
		 * => 요청 전송 방식, 요청 URL, 요청한 사용자의 정보, 사용자가 input요소에 입력한 값 등...
		 * 
		 * 두 번째 매개변수 : HttpServletResponse 타입은 요청 처리 후 응답할 때 사용하는 타입
		 */
		/*
		 * controller.methodName("사용자가입력한값");
		 * Request Parameter
		 */
		String value = request.getParameter("keyword");
		// System.out.println(value);
		
		// value == user01이라면
		// 뭔가 긴 데이터를 응답
		// value != user01이라면
		// 응답할게 없음
		
		// 데이터가공 => 요청 처리(비즈니스로직 / DB와의 상호작용 ==> JDBC/MyBatis)
		//			  보통의흐름 Controller에서 Service의 메소드를 호출하면서 값을 전달
		//			  -> DAO호출 -> DB SQL문(SELELCT)수행 -> 객체형태의 결과값을 반환
		//			  Member meber = new MemberController().selectUserId(value);
		//			 => 결과값 반환
		
		if("user01".equals(value)) {
			/* <html>
			 * 	<head>
			 * 		<title>회원 페이지</title>
			 * 	</head>
			 *  <body>
			 * 		<span>user01</span>님 환영합니다!
			 * 		<p>오늘의 날짜 : 2026 / 11 / 23</p>
			 *   </body>
			 * </html>
			 * 1997년도의 개발방식
			 */
			response.setContentType("text/html; charset=UTF-8");
			PrintWriter pw = response.getWriter();
			pw.println("<html>");
			pw.println("<head>");
			pw.println("<title>회원 페이지</title>");
			pw.println("<style>");
			pw.println(" body {");
			pw.println(" color : white;");
			pw.println(" background : black;");
			pw.println(" }");
			pw.println("</style>");
			pw.println("</head>");
			pw.println("<body>");
			pw.println("<span>" + value + "</span>님 환영합니다!");
			pw.println("<p>오늘의 날짜 : 2026 / 11 /23 </p>");
			pw.println("</body>");
			pw.println("</html>");
		}
	}
	
	
	
	
	
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
