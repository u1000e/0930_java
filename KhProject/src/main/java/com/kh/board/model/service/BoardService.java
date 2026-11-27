package com.kh.board.model.service;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.board.model.dao.BoardDao;
import com.kh.board.model.dto.AttachmentDto;
import com.kh.board.model.dto.BoardDto;
import com.kh.board.model.vo.BoardResponse;
import com.kh.common.Template;

public class BoardService {
	
	private BoardDao bd = new BoardDao();
	
	public int insertBoard(BoardDto board, AttachmentDto at) {
		
		SqlSession session = Template.getSqlSession();
		
		// <scipr
		
		String newTitle = board.getBoardTitle().replaceAll("<", "&lt;");
		board.setBoardTitle(newTitle);
		
		
		int result = bd.insertBoard(session, board);
		
		if(at != null) {
			at.setRefBno(board.getBoardNo());
			result *= bd.insertAttachment(session, at);
		}
		
		// 트랜잭션 처리
		if(result > 0) {
			session.commit();
		} else {
			session.rollback();
		}
		
		session.close();
		
		return result;
	}
	
	public int selectBoardCount() {
		
		SqlSession session = Template.getSqlSession();
		
		int listCount = bd.selectBoardCount(session);
		
		session.close();
		
		return listCount;
	}
	
	public List<BoardDto> selectBoardList(Map<String, Integer> pageInfo){
		
		SqlSession session = Template.getSqlSession();
		
		List<BoardDto> boards = bd.selectBoardList(session, pageInfo);
		
		session.close();
		
		return boards;
	}
	
	public BoardResponse selectBoard(Long boardNo) {
		
		SqlSession session = Template.getSqlSession();
		BoardResponse br = null;
		
		// 최소 한 번 / 아니면 세 번
		// 상세조회임 => BOARD 조회, ATTACHMET 조회, BOARD UPDATE
		int result = bd.increaseCount(session, boardNo);
		
		if(result > 0) {
			session.commit();
			BoardDto board = bd.selectBoard(session, boardNo);
			AttachmentDto at = bd.selectAttachment(session, boardNo);
			br = new BoardResponse(board, at);
		}
		
		session.close();
		
		return br;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
