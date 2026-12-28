package com.kh.semi.board.model.vo;

import java.time.LocalDateTime;

import com.kh.semi.board.model.dto.BoardRequestDto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Board {
	private Long boardNo;
	private String boardTitle;
	private String boardWriter;
	private String boardContent;
	private String fileUrl;
	private LocalDateTime createDate;
	private String status;
	/*
	 * create : 새로 만든다는걸 강조
	 * from   : 하나를 받아서 변환해서 만들 때
	 * of     : 여러 값을 모아서 하나로 만들 때
	 */
	public static Board of(BoardRequestDto board, String writer, String fileUrl) {
		// <, > => &lt;
		// List<String> 에 대해 공부해봅시다~
		// List&lt;String&gt;
		return Board.builder()
					.boardTitle(board.getBoardTitle().trim())
					.boardContent(board.getBoardContent())
					.boardWriter(writer)
					.fileUrl(fileUrl)
					.build();
		
		// 일반적으로 저장은 그대로 -> 방어는 출력할 때
	}
	
	
	

}
