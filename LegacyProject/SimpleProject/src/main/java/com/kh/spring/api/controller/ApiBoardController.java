package com.kh.spring.api.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.google.gson.Gson;
import com.kh.spring.board.model.service.BoardService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping(value = "/api/boards", produces="application/json; charset=UTF-8")
@RequiredArgsConstructor
public class ApiBoardController {
	
	private final BoardService boardService;
	
	@ResponseBody
	@GetMapping
	public String findAll(@RequestParam("page") Long boardNo) {
		Map<String, Object> boards = boardService.findAll(boardNo);
		return new Gson().toJson(boards);
	}
	
	@ResponseBody
	@GetMapping("{boardNo}")
	public String detail(@PathVariable("boardNo") Long boardNo) {
		return new Gson().toJson(boardService.findByBoardNo(boardNo));
	}

}





