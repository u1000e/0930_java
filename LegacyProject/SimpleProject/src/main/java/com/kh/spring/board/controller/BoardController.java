package com.kh.spring.board.controller;

import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.kh.spring.board.model.dto.BoardDto;
import com.kh.spring.board.model.service.BoardService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("boards")
@RequiredArgsConstructor
public class BoardController {
	
	private final BoardService boardService;
	
	/*
	 * http://localhost:8000/spring/요청하는자원
	 * 
	 * http://localhost:8000/spring/boards
	 * 
	 * 					   HttpMethod
	 * 
	 * 작성 				== POST	== http://localhost:8000/spring/boards
	 * 전체조회			== GET  == http://localhost:8000/spring/boards
	 * 상세조회(단일 조회)	== GET  == http://localhost:8000/spring/boards/13
	 */
	@GetMapping
	public String findAll(@RequestParam(name="page", defaultValue="1") Long page,
						  Model model) {
		
		Map<String, Object> res = boardService.findAll(page);
		model.addAttribute("res", res);
		return "board/boards";
	}
	
	@PostMapping
	public String save(BoardDto board, MultipartFile file, HttpSession session) {
		log.info("게시글 정보 : {}, 파일 정보 : {}", board, file);
		
		boardService.save(board, file, session);
		
		return "redirect:boards";
	}
	
	@GetMapping("/{id}")
	public String findByBoardNo(@PathVariable(name="id") Long boardNo, Model model) {
		// log.info("게시글번호 : {}", boardNo);
		BoardDto board = boardService.findByBoardNo(boardNo);
		model.addAttribute("board", board);
		return "board/detail";
	}
	
	@GetMapping("/form")
	public String form() {
		return "board/form";
	}
	
}
