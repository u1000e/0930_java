package com.kh.semi.comment.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommentRequestDto {
	@NotBlank
	private String commentContent;
	@NotNull
	private Long refBoardNo;
}
