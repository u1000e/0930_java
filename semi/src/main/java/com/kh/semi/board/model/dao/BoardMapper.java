package com.kh.semi.board.model.dao;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.kh.semi.board.model.vo.Board;
import com.kh.semi.board.model.vo.BoardSummary;

@Mapper
public interface BoardMapper {

	void save(Board of);

	List<BoardSummary> findAll(@Param("offset") int offset, @Param("size") int size);

	Optional<Board> findByBoardNo(Long boardNo);

	void updateBoard(@Param("board") Board updateBoard, @Param("boardNo") Long boardNo);

	void deleteByBoardNo(Long boardNo);

}
