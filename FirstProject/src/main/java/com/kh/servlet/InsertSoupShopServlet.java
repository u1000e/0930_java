package com.kh.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/soupShop.do")
public class InsertSoupShopServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public InsertSoupShopServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("여기서 작업");
		// INSERT 요청 -> Controller
		
		// POST방식일 경우 인코딩 설정 ISO-8859-1방식으로 바뀌기 때문에 글자가 깨짐
		// UTF-8
		
		request.setCharacterEncoding("UTF-8");
		
		// 사용자가 입력한 값 가져오기 -> HttpServletRequest
		String shopName = request.getParameter("shop-name");
		// System.out.println(shopName);
		
		String address = request.getParameter("address");
		
		//System.out.println(shopName);
		//System.out.println(address);
		
		// <h1>"사용자가 입력한 국밥집" 등록에 성공했습니다!!</h1>
		// <p>주소지는 : "사용자가 입력한 주소지" </p> 입니다.
		/*
		 * JSP(Java Server Page -> 2017년 까지,
		 * 	   Jakarta Server Page -> 2017년도 부터)
		 * 
		 * Java기반의 Server-Side 웹 페이지 생성 기술
		 * 특징 : 서버에서 실행되어 동적으로 웹 페이지를 생성할 수 있음 =>> PHP, ASP
		 */
		
		// 응답 데이터 생성과정을 JSP에게 위임
		
		// 위임 시 필요한 객체 : RequestDispatcher
		// request.getRequestDispatcher("JSP파일의 경로");
		
		request.setAttribute("shopName", shopName);
		request.setAttribute("address", address);
		
		// DB에서 SELECT를 해옴
		List<String> names = List.of("이승철", "홍길동", "고길동", "둘리", "짱구", "보노보노");
		request.setAttribute("names", names);
		
		request.getRequestDispatcher("/views/post.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//System.out.println("Post메소드 호출");
		doGet(request, response);
	}

}
