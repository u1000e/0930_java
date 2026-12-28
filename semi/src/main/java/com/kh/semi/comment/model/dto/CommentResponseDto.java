package com.kh.semi.comment.model.dto;

import java.sql.Date;

import com.kh.semi.comment.model.vo.Comment;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CommentResponseDto {
	private Long commentNo;
	private String commentContent;
	private String commentWriter;
	private Date createDate;
	
	public static CommentResponseDto from(Comment comment) {
		return CommentResponseDto.builder()
								 .commentNo(comment.getCommentNo())
								 .commentContent(comment.getCommentContent())
								 .commentWriter(comment.getCommentWriter())
								 .createDate(comment.getCreateDate())
								 .build();
	}		
	
}
