package com.kh.spring.member.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kh.spring.member.model.dto.MemberDto;
import com.kh.spring.member.model.service.MemberService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequiredArgsConstructor
public class MemberController {
	/*
	@RequestMapping("login")
	public void login() {
		System.out.println("바로나");
	}
	
	@RequestMapping("login")
	public String login(HttpServletRequest request) {
		// 사용자가 입력한 아이디와 비밀번호 겟 파라미터하기
		String id = request.getParameter("id");
		String pwd = request.getParameter("pwd");
		
		System.out.printf("id : %s, pwd : %s", id, pwd);
		
		return "main";
	}
	@RequestMapping("login")
	public String login(@RequestParam(value="id") String id,
						@RequestParam(value="pwd") String pwd) {
		System.out.printf("id : %s, pwd : %s", id, pwd);
		return "main";
	}
	@RequestMapping("login")
	public String login(String id, String pwd) {
		System.out.printf("id : %s, pwd : %s",id, pwd);
		MemberDto md = new MemberDto();
		md.setMemberId(id);
		md.setMemberPwd(pwd);
		return "main";
	}
	 */
	/*
	 * HandlerAdapter의 판단 방법
	 * 
	 * 1. 매개변수 자리에 기본타입(int, boolean, String, Date...)이 있거나
	 *    @RequestParam 애노테이션이 존재하는 경우 == request.getParameter로 인식 @RequestParam
	 * 
	 * 2. 매개변수 자리에 사용자 정의 클래스(MemberDto, BoardDto, ReplyDto...)이 있거나
	 *    @ModelAttribute애노테이션이 존재하는 경우 == 커맨드 객체 방식
	 *    
	 * 커맨드 객체 방식
	 * 
	 * 스프링에서 매개변수 타입의 객체를 기본생성자를 이용해서 생성한 후
	 * 내부적으로 setter 메소드를 찾아서 요청 시 전달값을 해당 필드에 대입해줌
	 * 
	 * 1. 매개변수 자료형에 반드시 기본생성자가 존재할 것
	 * 2. 전달되는 키 값과 객체의 필드명이 동일할 것
	 * 3. setter 메소드가 반드시 존재할 것
	 */
	// @Autowired // 비권장하는 방법
	// private MemService memberService;
	
	/*
	 * 의존성 주입(DI)
	 * 
	 * 객체가 의존해야하는 다른 객체를 직접 만들지 않고 외부에서 받아쓰는 방식
	 * 스프링에서는 스프링 컨테이너가 "외부"를 맡아 객체를 생성하고 주입해줌
	 * 
	 * - 결합도가 낮아짐 : 구현체르 바꿔도 사용하는 쪽 코드는 그대로(수정할 일이 없음)
	 * - 테스트가 쉬워짐 : 실제 객체 대신 가짜 객체를 넣을 수 있음
	 * - 객체 관리가 통일됨 : 객체 생성 및 생명주기를 스프링이 맡아서 기본적으로 싱글톤으로 하나를 여러곳에서 공유
	 * 
	 * 객체 생성의 주도권 개발자 코드 -> 스프링 == 제어의 역전(IoC)
	 * 
	 * DI는 IoC를 구현하는 대표적인 방법 중 하나
	 */
	
	// 필드 주입
	// @Autowired
	// private MemberService memberService;
	// 장점 : 코드가 가장 짧음
	// 단점 : final을 붙일 수 없어서 불변이 보장되지 않음
	//       의존성이 늘어나도 티가 안남 클래스에 코드가 길어짐
	
	// 세터 주입
	//private MemberService memberService;
	//@Autowired
	//public void setMemberService(MemberService memberService) {
	//	this.memberService = memberService;
	//}
	// 장점 : 실행 중 교체가 가능함
	// 단점 : final을 붙일 수 없고, public세터가 열러 있기 때문에 중간에 교체될 수 있음
	
	// 생성자주입(권장하는 방법)
	private final MemberService memberService;
	
	/*
	@Autowired
	public MemberController(MemberService memberService) {
		this.memberService = memberService;
	}
	*/
	// 장점 : final로 불변이 보장됨, 의존성이 빠지면 기동 시점에 바로 알아챌 수 있음
	
	@RequestMapping("login")
	public String login(MemberDto member, HttpSession session) {
		// System.out.printf("id : %s, pwd : %s", member.getMemberId(), member.getMemberPwd());
		// 로그인 => 사용자가 입력한 아이디, 비밀번호를 Service => DAO => DB서버로 SELECT를 해서
		//		=> 조회 결과를 반환 => DAO => Service => Controller
		//		=> 성공여부를 판별하고 => 성공 => 조회된 회원의 정보를 session에 저장 => 응답 뷰 반환
		//						  => 실패 => 화면상에 출력해줄 값을 session에 저장 => 응답 뷰 반환
		MemberDto userInfo = memberService.login(member);
		if(userInfo != null) { // 로그인에 성공
			// sessionScope에 로그인된 사용자의 정보를 setAttribute
			session.setAttribute("loginMember", userInfo);
			// localhost:8000/spring/
			return "redirect:/";
		} else {
			session.setAttribute("msg", "로그인에 실패했습니다.");
			// /WEB-INF/views/					.jsp
			//				  include/error_page
			return "include/error_page";
		}
	}
	
	/*
	@RequestMapping("join")
	public ModelAndView join(ModelAndView mv) {
		// /WEB-INF/views/member/join.jsp
		// /WEB-INF/views/		member/join		.jsp
		mv.setViewName("member/join");
		return mv;
	}
	*/
	
	@GetMapping("join")
	public String join() {
		return "member/join";
	}
	
	@PostMapping("members")
	public String signUp(MemberDto member, HttpServletRequest request) {
		/*
		try {
			request.setCharacterEncoding("UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		*/
		//System.out.println(member);
		
		memberService.signUp(member);
		
		return "redirect:/";
	}
	
	@GetMapping("logout")
	public String logout(HttpSession session) {
		session.removeAttribute("loginMember");
		return "redirect:/";
	}
	
	@GetMapping("mypage")
	public String mypage() {
		return "member/mypage";
	}
	
	@PostMapping("edit")
	public String update(MemberDto member, HttpSession session) {
		/*
		 * 404 : mapping 값을 잘 못 적었구나!
		 * 
		 * 405 : mapping 값까진 잘 썻구나! GET/POST를 잘못적었구나!
		 * 
		 * 값 확인 : name 속성 값 확인, 필드명 확인, 기본생성자 확인
		 */
		log.info("값 확인하기 : {}, {}", member.getMemberName(), member.getEmail());
		// 프로그래밍 언어 학습 방법 -> 문법공부 -> 문법사용
		// a, b, c, d...z -> 뭘 만들어봐야지~~~
		// 아 이걸 만들어야겠다 -> c, h, f
		/*
		 * 회원정보 수정
		 * 
		 * UPDATE TB_MEMBER SET MEMBER_NAME = 입력값, EMAIL = 입력값 WHERE MEMBER_ID = 아이디 AND STATUS = 'N'
		 * 
		 * Best Practice
		 * 
		 * 컨트롤러에서는 세션관리만을 담당
		 * 서비스에서 로직을 구현
		 */
		memberService.update(member, session);
		
		return "redirect:mypage";
	}
	
	@PostMapping("delete")
	public String delete(@RequestParam(value="memberPwd") String memberPwd, 
						 HttpSession session) {
		memberService.delete(session, memberPwd);
		return "redirect:/";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
}
