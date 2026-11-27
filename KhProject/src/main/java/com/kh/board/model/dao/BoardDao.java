package com.kh.board.model.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.board.model.dto.AttachmentDto;
import com.kh.board.model.dto.BoardDto;

public class BoardDao {
	
	public int insertBoard(SqlSession session, BoardDto board) {
		return session.insert("boardMapper.insertBoard", board);
	}
	
	public int insertAttachment(SqlSession session, AttachmentDto at) {
		return session.insert("boardMapper.insertAttachment",at);
	}
	
	public int selectBoardCount(SqlSession session) {
		return session.selectOne("boardMapper.selectBoardCount");
	}
	
	public List<BoardDto> selectBoardList(SqlSession session, Map<String, Integer> pageInfo){
		return session.selectList("boardMapper.selectBoardList", pageInfo);
	}
	
	public int increaseCount(SqlSession session, Long boardNo) {
		return session.update("boardMapper.increaseCount", boardNo);
	}
	
	public BoardDto selectBoard(SqlSession session, Long boardNo) {
		return session.selectOne("boardMapper.selectBoard", boardNo);
	}
	
	public AttachmentDto selectAttachment(SqlSession session, Long boardNo) {
		return session.selectOne("boardMapper.selectAttachment", boardNo);
	}
	
	
	
	
	

}
