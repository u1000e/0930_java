package com.kh.semi.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.semi.auth.model.dto.LoginRequestDto;
import com.kh.semi.auth.model.dto.LoginResponseDto;
import com.kh.semi.auth.model.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
	
	private final AuthService authService;
	
	// 로그인
	
	// JWT프로세스
	
	// 1. 사용자 인증(서버)
	// 사용자는 아이디와 비밀번호를 입력하고 로그인 요청을 보냄
	// 인증에 성공하면 서버는 JWT를 만들어서 클라이언트에게 응답
	// 실패하면 서버는 예외를 발생시켜서 JSON예외 객체를 응답
	
	// 2. 클라이언트 입장(브라우저)
	// 클라이언트는 로그인에 성공했다면 응답받은 JWT를 저장소에 보관
	
	// 3. 클라이언트 입장(토큰 발급 이후 요청 시)
	// 요청을 할 때 마다 JWT를 헤더에 포함시켜서 서버에 전송
	
	// 4. 서버 입장(토큰 검증)
	// 클라이언트가 보낸 JWT의 서명을 검증하고 토큰의 유효성 검증(유효기간)
	// 유효성 검사를 통과하면 권한체크를 하고 요청 처리
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto lrd){
		LoginResponseDto res = authService.login(lrd);
		return ResponseEntity.ok(res);
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
