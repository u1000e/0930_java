package com.kh.semi.board.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.board.model.dto.BoardRequestDto;
import com.kh.semi.board.model.dto.BoardResponseDto;
import com.kh.semi.board.model.service.BoardService;
import com.kh.semi.board.model.vo.BoardSummary;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {
	
	private final BoardService boardService;
	
	// 게시글 작성 - 파일첨부
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<Void> insertBoard(@Valid BoardRequestDto brd,
											@AuthenticationPrincipal CustomUserDetails user,
											@RequestParam(name="file", required=false) MultipartFile file){
		// 제목, 작성자, 내용, 파일
		/*
		log.info("게시글 정보 : {}, 파일정보 : {}, 사용자아이디 : {}", brd, 
				file != null ? file.getOriginalFilename() : "첨부파일없음", user.getUsername());
		*/
		boardService.save(brd, file, user);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	
	@GetMapping
	public ResponseEntity<List<BoardSummary>> findAll(@RequestParam(name="page", defaultValue="0") int page){
		return ResponseEntity.ok(boardService.findAll(page));
	}
	
	@GetMapping("/{boardNo}")
	public ResponseEntity<BoardResponseDto> findByBoardNo(@PathVariable(name="boardNo") Long boardNo){
		return ResponseEntity.ok(boardService.findByBoardNo(boardNo));
	}
	
	@PatchMapping("/{boardNo}")
	public ResponseEntity<Void> updateBoard(@Valid BoardRequestDto brd,
											@PathVariable(name="boardNo") Long boardNo,
											@RequestParam(name="file", required=false) MultipartFile file,
											@AuthenticationPrincipal CustomUserDetails user){
		// 제목, 내용, 번호, 첨부파일, 사용자
		boardService.updateBoard(brd, boardNo, file, user);
		return ResponseEntity.ok().build();
	}
	
	@DeleteMapping("/{boardNo}")
	public ResponseEntity<Void> deleteByBoardNo(@PathVariable(name="boardNo") Long boardNo,
												@AuthenticationPrincipal CustomUserDetails user){
		boardService.deleteByBoardNo(boardNo, user);
		return ResponseEntity.noContent().build();
	}
	
	
	
	
	
	
	
	
	

}
