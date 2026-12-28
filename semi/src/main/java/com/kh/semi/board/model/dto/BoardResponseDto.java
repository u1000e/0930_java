package com.kh.semi.board.model.dto;

import java.time.LocalDateTime;

import com.kh.semi.board.model.vo.Board;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BoardResponseDto {
	private Long boardNo;
	private String boardTitle;
	private String boardContent;
	private String boardWriter;
	private String fileUrl;
	private LocalDateTime createDate;
	
	public static BoardResponseDto from(Board board) {
		return BoardResponseDto.builder()
							   .boardNo(board.getBoardNo())
							   .boardTitle(board.getBoardTitle())
							   .boardContent(board.getBoardContent())
							   .boardWriter(board.getBoardWriter())
							   .fileUrl(board.getFileUrl())
							   .createDate(board.getCreateDate())
							   .build();
	}
	
}
