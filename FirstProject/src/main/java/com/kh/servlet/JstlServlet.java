package com.kh.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/jstl.do")
public class JstlServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public JstlServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		request.setAttribute("redFruit", "apple");
		request.setAttribute("yellowFruit", "banana");
		
		// 응답된 객체라고 침
		List<Person> persons = List.of(new Person("홍길동", "한양"),
									   new Person("고길동", "마포"),
									   new Person("둘리", "마포"));
		
		request.setAttribute("list", persons);
		// request.removeAttribute("list");
		/*
		 * 숙제
		 * 
		 * Servlet 10개 만들고
		 * 
		 * jsp파일 10개 만들어서
		 * 
		 * a태그 / form태그 / JS 어떤방식이던간에 Servlet을 거쳐서 JSP포워딩응답이 돌아오도록 구현하시오.
		 */
		request.getRequestDispatcher("/WEB-INF/views/jstl.jsp").forward(request, response);
	
	}
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
