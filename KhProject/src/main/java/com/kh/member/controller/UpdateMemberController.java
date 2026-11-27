package com.kh.member.controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.member.model.dto.MemberDto;
import com.kh.member.model.service.MemberService;

@WebServlet("/update-member.do")
public class UpdateMemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public UpdateMemberController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		String memberName = request.getParameter("memberName");
		String email = request.getParameter("email");
		System.out.println(memberName);
		System.out.println(email);
		/*
		 * 이시점에 계획이 다 세워져있어야함!
		 * DB -> SQL문 실행 -> 무슨 SQL문을 쓰지??
		 * 
		 * UPDATE
		 *        TB_MEMBER
		 *    SET
		 *        MEMBER_NAME = #{memberName}
		 *      , EMAIL = #{email}
		 *  WHERE
		 *        MEMBER_ID = #{memberId}
		 * 순서 
		 * 1. 화면을 만든다.
		 * 2. SQL문을 짠다.
		 * 3. 코드를 짠다.
		 */
		// String memberId = ((MemberDto)request.getSession().getAttribute("loginMember")).getMemberId();
		
		
		MemberDto member = (MemberDto)request.getSession().getAttribute("loginMember");
		if(member == null) {
			
		}
		
		String memberId = member.getMemberId();
		
		// MemberDTO로 가는것이 좋음 => 회원정보수정을 만드시오.
		
		Map<String, String> map = Map.of("memberId", memberId,
										 "email", email,
										 "memberName", memberName);
		
		int result = new MemberService().updateMember(map);
		
		if(result > 0) {
			
			// response.sendRedirect(request.getContextPath());
			
			// Update를 성공했는데 session loginMember키값에는
			// 로그인 당시 값들이 담겨 있기 때문에 Update수행 전 값들이 마이페이지에서 출력됨
			/*
			MemberDto loginInfo = new MemberService().login(member);
			request.getSession().setAttribute("loginMember", loginInfo);
			request.getRequestDispatcher("/WEB-INF/views/member/mypage2.jsp")
			 	   .forward(request, response);
			*/
			response.sendRedirect(request.getContextPath() + "/mypage.do");
			
		} else {
			request.setAttribute("msg", "정보 수정에 실패했습니다. 잠시 후 다시 시도하세요.");
			request.getRequestDispatcher("/WEB-INF/views/common/result.jsp")
				   .forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
