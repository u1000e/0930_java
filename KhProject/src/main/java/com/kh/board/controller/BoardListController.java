package com.kh.board.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.service.BoardService;

@WebServlet("/boardlist.do")
public class BoardListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public BoardListController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// - 페이징처리 -
		int listCount;    // 현재 게시판의 총 게시글의 개수
		// => TB_BOARD테이블에서 COUNT(*) (STATUS = 'N') 조회
		int currentPage;  // 현재 사용자가 요청한 페이지
		// => request.getParameter("page")
		int pageLimit;   // 페이지 하단에 버튼을 몇 개 보여줄 것인지
		int boardLimit;  // 한 페이지에 보여질 게시글의 최대 개수
		
		int maxPage;     // 가장 마지막페이지(총 페이지의 개수)
		int startPage;   // 페이지 하단에 보여질 페이징바의 시작 값
		int endPage;     // 페이지 하단에 보여질 페이징바의 끝 값
		
		listCount = new BoardService().selectBoardCount();
		currentPage = Integer.parseInt(request.getParameter("page"));
		pageLimit = 3;
		boardLimit = 5;
		
		// * maxPage
		/*
		 * listCount, boardLimit에 영향을 받음
		 * 
		 * - 공식을 생각 => boardLimit이 10이라고 가정
		 * 
		 * 총 개수     한 페이지	 나누기		마지막페이지
		 *  100 		10		  10.0			10
		 *	106			10		  10.6			11
		 * 	113			10		  11.3			12
		 * 
		 * => 나눗셈의 결과를 올림처리하면 maxPage가 나옴!
		 * 
		 */
		maxPage = (int)Math.ceil((double)listCount / boardLimit);
		
		// * startPage : 하단에 보여지는 페이징 버튼의 시작 값
		/*
		 * currentPage, pageLimit에 영향을 받음
		 * 
		 * - 공식 구하기
		 *   단, pageLimit이 10이라고 가정
		 *   
		 * startPage : 1, 11, 21, 31.. => n * 10 + 1
		 * 
		 *   우리꺼 pageLimit이 3
		 * 
		 * startPage : 1, 4, 7, 10... => n * 3 + 1
		 * 
		 * startPage ==> n * pageLimit + 1
		 * 
		 * cPage		startPage
		 *   1				1
		 * 	 5				1
		 * 	10				1
		 *  11				11
		 *  13				11
		 *  15				11
		 *  19				11
		 *  20				11
		 *  21				21
		 *  31				31
		 * 
		 *  1 ~ 10	/	10	=> 0 ~ 1
		 * 11 ~ 20  /   10	=> 1 ~ 2
		 * 21 ~ 30  /   10  => 2 ~ 3
		 * 
		 *  ((1 ~ 10) - 1) / 10 => 0
		 * ((11 ~ 20) - 1) / 10 => 1
		 * ((21 ~ 30) - 1) / 10 => 2
		 * 
		 * n = (currentPage - 1) / pageLimit
		 * 
		 * startPage = (currentPage - 1) / pageLimit * pageLimit + 1;
		 */
		startPage = (currentPage - 1) / pageLimit * pageLimit + 1;
		
		// * endPage : 페이지 하단에 보여질 페이징 버튼의 끝 수
		/*
		 * startPage, pageLimit에 영향을 받음
		 * (maxPage도 영향을 끼침)
		 * 
		 * - 공식
		 *   단, pageLimit이 10이라고 가정
		 *   
		 * startPage : 1 => endPage : 10
		 * startPage : 31 => endPage : 40
		 */
		endPage = startPage + pageLimit - 1;
		if(endPage > maxPage) {
			endPage = maxPage;
		}
		
		int offset = (currentPage - 1) * boardLimit;
		
		Map<String, Integer> pageInfo = Map.of("listCount", listCount,
											   "currentPage", currentPage,
											   "pageLimit", pageLimit,
											   "boardLimit", boardLimit,
											   "startPage", startPage,
											   "endPage", endPage,
											   "maxPage", maxPage,
											   "offset", offset);
		
		List<BoardDto> boards = new BoardService().selectBoardList(pageInfo);
		
		request.setAttribute("boards", boards);
		request.setAttribute("pageInfo", pageInfo);
		request.getRequestDispatcher("/WEB-INF/views/board/board_list.jsp").forward(request, response);
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
