package com.kh.spring.board.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.session.RowBounds;

import com.kh.spring.board.model.dto.BoardDto;

@Mapper
public interface BoardMapper {
	
	int save(BoardDto board);
	
	int selectTotalCount();
	
						   // OFFSET문법과의 차이점에 대해서
	List<BoardDto> findAll(RowBounds rowBounds);
	
	int increaseCount(Long boardNo);
	
	BoardDto findByBoardNo(Long boardNo);

}
