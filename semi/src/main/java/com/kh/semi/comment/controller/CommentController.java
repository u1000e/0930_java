package com.kh.semi.comment.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.comment.model.dto.CommentRequestDto;
import com.kh.semi.comment.model.dto.CommentResponseDto;
import com.kh.semi.comment.model.service.CommentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
	
	private final CommentService commentService;
	
	@PostMapping
	public ResponseEntity<Void> save(@Valid @RequestBody CommentRequestDto crd,
									 @AuthenticationPrincipal CustomUserDetails user){
		commentService.save(crd, user);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	
	
	@GetMapping
	public ResponseEntity<List<CommentResponseDto>> findByRefBoardNo(@RequestParam(name="boardNo") Long boardNo){
		List<CommentResponseDto> comments = commentService.findByRefBoardNo(boardNo);
		return ResponseEntity.ok(comments);
	}
	
	
	
	

}
