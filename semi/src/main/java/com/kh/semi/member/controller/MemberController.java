package com.kh.semi.member.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.dto.PasswordDto;
import com.kh.semi.member.model.dto.UpdatePasswordDto;
import com.kh.semi.member.model.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
	
	private final MemberService memberService;
	
	@PostMapping
	public ResponseEntity<Void> insertMember(@Valid @RequestBody MemberDto member){
		log.info("{}", memberService.getClass());
		memberService.insertMember(member);
		return ResponseEntity.status(201).build();
	}
	
	
	
	/*
	 * 로그인 -> 인증(Authentication)
	 * 
	 * 1. Client가 아이디랑 비밀번호를 입력해서 로그인 요청을 보냄
	 * 2. 서버는 DB까지 가서 사용자가 입력한 아이디가 테이블 컬럼에 존재하는지 검증
	 * 3. 아이디가 존재한다면 사용자의 정보를 조회해서 서비스로 반환
	 * 4. 사용자가 입력한 비밀번호 평문과 DB에서 조회해온 비밀번호 암호문을
	 *    PasswordEncoder.matches(평문, 암호문)
	 * 5. 일치하다면 사용자의 정보를 HttpSession(서버 메모리)에 저장
	 * 
	 * 서버는 응답 헤더의 Set-Cookie : JSESSIONID=123123~~를 클라이언트에게 응답
	 * 다음 요청부터 클라이언트는 같은 도메인이라면 Cookie:JSESSIONID=123123~~를 같이보냄
	 * 
	 * 1. 인증된 사용자의 다음 요청은 반드시 그 사용자의 세션이 살아있는 같은 서버 인스턴스로 다시 돌아온다.
	 * 2. 클라이언트는 쿠키를 자동으로 보관하고 자동으로 실어 보낼 능력이있다.
	 * 
	 * 1) 서버가 두 대로 늘어나면 무엇이 무너질까? => 스티키 세션(Sticky session)
	 * 1_1) 부하불균형
	 * 1_2) 인스턴스 장애에 대한 직접 노출
	 * 1_3) 무중단 배포도 어려움
	 * 
	 * 2) 브라우저가 아닌 클라이언트
	 * 2_1) 모바일앱(iOS/Android) : URLSession, OkHttp(CookieJar) -> 앱이 종료되거나 다시 설치되면 쿠키 저장소가 초기화
	 * 2_2) 분리 배포된 SPA(React, Vue) -> origin이 다름(프로토콜, 도메인, 포트가 모두 같음)
	 * 
	 * 
	 * 원인 : 서버가 클라이언트의 정보를 들고있음
	 * 
	 * 인증된 사용자의 정보를 서버에서 보관하지말자! => 모든 요청이 자기 스스로를 증명하게 만들자! => 토큰기반인증방식
	 * 
	 * 
	 * => JWT가 표준구현
	 * 
	 * 1. 표준 사양
	 * 2. 언어 중립
	 * 3. 내용이 자체 포함
	 * 4. JSON기반
	 * 
	 * --------------------------------------------
	 * 
	 * => 문제점
	 * 
	 * 1. 탈취 => 토큰의 만료시간을 굉장히 짧게
	 * 2. 갱신 => 토큰을 두 개 사용
	 * 3. 로그아웃
	 * 
	 * --------------------------------------------
	 * 
	 * 세션방식 <==> 토큰방식
	 * 
	 */
	/*
	 * 1. JwtFilter ===> 토큰 검증(TokenUtil) => 파싱(subject) => DB조회(UserDetailsService)
	 * 				  => CustomUserDetails 생성
	 * 
	 * 2. JwtFilter ===> Authentication에 넣어 SecurityContextHolder에 저장
	 * 
	 * 
	 * 3. 스프링      ===> Authentication에서 principal을 뽑으면 CustomUserDetails가 뽑힘
	 * 
	 * 
	 */
	@GetMapping("/me")
	public ResponseEntity<?> me(@AuthenticationPrincipal CustomUserDetails user){
		// 앞에서 JWT필터를 거쳐서 옴
		// 토큰의 주인 사용자의 정보 => SecurityContextHolder => Context => Authentication => principal
		//Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		//CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		log.info("user : {}", user);
		return ResponseEntity.ok(Map.of("memberId", user.getUsername(),
										"memberName", user.getMemberName(),
										"role", user.getAuthorities().iterator().next().getAuthority()));
	}
	
	//비밀번호 변경
	@PatchMapping
	public ResponseEntity<Void> changePassword(@RequestBody @Valid UpdatePasswordDto upd,
											   @AuthenticationPrincipal CustomUserDetails user){
		/*
		 * {
		 *   password : "12345678",
		 *   newPassword : "22222222"
		 * }
		 * 
		 * memberId
		 */
		// log.info("요청 보낸 사용자의 아이디 : {}", user.getUsername());
		memberService.changePassword(user, upd);
		return ResponseEntity.ok().build();
	}
	
	@DeleteMapping
	public ResponseEntity<Void> deleteByPassword(@AuthenticationPrincipal CustomUserDetails user,
												 @Valid @RequestBody PasswordDto password){
		//log.info("{}", password);
		/*
		 * 기호 1번 String 
		 *  {
			 "password" : "안뇽~~"
			}
			
		   기호 2번 Map
		   {password=안뇽~~}
		   
		   기호 3번 DTO
		   PasswordDto(password=안뇽~~)
		 */
		memberService.deleteByPassword(user, password.getPassword());
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
