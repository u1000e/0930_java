package com.kh.spring.api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.kh.spring.api.service.MapleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = "api/maple", produces="application/json; charset=UTF-8")
@RequiredArgsConstructor
public class MapleController {
	
	private final MapleService mapleService;
	
	/*
	 * 반환하는 String타입의 값이 View의 정보가 아닌 응답데이터라는것을 명시해서 
	 * => MessageConverter라는 Bean으로 보내야함!!! 
	 */
	@ResponseBody
	@GetMapping
	public String findCharacter(@RequestParam(value="name") String name) {
		log.info("전달된 캐릭터명 : {}", name);
		String res = mapleService.findId(name);
		
		log.info("메이플 API서버가 보내준 캐릭터의 정보 : {}", res);
		return res;
	}
	
	@ResponseBody
	@GetMapping("/notice")
	public String findNotice() {
		return mapleService.findNotice();
	}

}










