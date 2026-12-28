package com.kh.semi.board.model.vo;

import java.sql.Date;

import lombok.Value;

@Value
public class BoardSummary {
	private Long boardNo;
	private String boardTitle;
	private String boardWriter;
	private Date createDate;
}
