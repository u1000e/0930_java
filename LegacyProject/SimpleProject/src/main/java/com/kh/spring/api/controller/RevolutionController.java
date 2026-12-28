package com.kh.spring.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.spring.board.model.dto.BoardDto;

@RestController	// @Controller + @ResponseBody
@RequestMapping(value = "/r", produces="application/json; charset=UTF-8")
public class RevolutionController {
	
	/*
	 * REST(Representational State Transfer)
	 * 
	 * HTTP Protocol을 활용한 아키텍쳐(스타일중 하나) ==> 제일 잘나감
	 * 
	 * 자원(Resource)중심의 URL구조 + 상태 없음(Stateless) 통신
	 * 
	 * GET		/boards				=> 게시글 목록 조회
	 * GET		/boards/19			=> 게시글들 중 19번인 게시글 조회
	 * GET		/boards/photo/19	=> 게시글들 중 카테고리가 사진게시글인 글들 중 19번인 게시글 조회
	 * POST		/boards				=> 새 게시글 작성
	 * PUT		/boards/19			=> 19번 게시글 전체 수정
	 * PATCH	/boards/19			=> 19번 게시글 부분 수정
	 * DELETE	/boards/19			=> 19번 게시글 삭제
	 * 
	 * HTTP 상태코드 활용
	 * 
	 * 200 OK 			  ==> 요청이 성공적으로 잘 이루어졌음
	 * 201 Created		  ==> 요청에 의해 데이터가 잘 만들어졌음
	 * 400 Bad Request	  ==> 잘못된 요청
	 * 401 Unauthorized   ==> 인증 실패
	 * 404 Not Found	  ==> 없음
	 * 500 Internal Error ==> 서버 터짐
	 */
	@GetMapping("/a")
	public ResponseEntity<BoardDto> a() {
		BoardDto a = new BoardDto();
		a.setBoardTitle("1");
		return ResponseEntity.ok(a);
	}
	
	

}
