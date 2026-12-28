package com.kh.semi.board.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BoardRequestDto {
	@NotBlank
	private String boardTitle;
	@NotBlank
	private String boardContent;
}
