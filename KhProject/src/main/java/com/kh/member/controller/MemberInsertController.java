package com.kh.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.member.model.dto.MemberDto;
import com.kh.member.model.service.MemberService;

@WebServlet("/join.do")
public class MemberInsertController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public MemberInsertController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		// POST
		// 1) 인코딩 설정
		request.setCharacterEncoding("UTF-8");
		
		// 2) 요청 시 전달 값 (Request Parameter)
		String memberId = request.getParameter("memberId");
		String memberPwd = request.getParameter("memberPwd");
		String memberName = request.getParameter("memberName");
		String email = request.getParameter("email");
		
		// 3) 데이터 가공
		MemberDto member = new MemberDto();
		member.setMemberId(memberId);
		member.setMemberPwd(memberPwd);
		member.setMemberName(memberName);
		member.setEmail(email);
		
		// 4) 요청처리 => 서비스
		int result = new MemberService().insertMember(member);
		// 프로그램을 매 번 띄우지 말고 계속 떠 있는 JVM 안에서 Java객체가 요청을 처리하게 하자
		
		// 여기서 이제 뭐하지?
		// 회원가입에 성공했는지 실패했는지에 따라서 응답화면을 다르게 지정
		
		if(result > 0) { // 성공
			//request.getRequestDispatcher("/index.jsp")
			//       .forward(request, response);
			// sendRedirect방식
			response.sendRedirect("/kh");
			// sendRedirect : Client에게 URL을 다시 요청하게 함
			// response객체를 이용
			// response.sendRedirect("/다시 요청 보내게할 URL경로");
		} else { // 실패
			request.setAttribute("msg", "회원가입에 실패했습니다.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp")
				   .forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
