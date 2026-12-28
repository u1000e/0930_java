package com.kh.semi.comment.model.vo;

import java.sql.Date;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Comment {
	private Long commentNo;
	private String commentWriter;
	private String commentContent;
	private Date createDate;
	private String status;
	private Long refBoardNo;
	
	public static Comment of(String commentWriter, String commentContent, Long boardNo) {
		return Comment.builder()
					  .commentContent(commentContent)
					  .commentWriter(commentWriter)
					  .refBoardNo(boardNo)
					  .build();
	}
}
