package com.kh.board.model.vo;

import com.kh.board.model.dto.AttachmentDto;
import com.kh.board.model.dto.BoardDto;

public record BoardResponse(BoardDto board, AttachmentDto at) {

}
