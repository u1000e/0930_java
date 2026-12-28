package com.kh.semi.member.model.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.exception.CustomAuthenticationException;
import com.kh.semi.exception.DuplicateIdException;
import com.kh.semi.exception.FailInsertMemberException;
import com.kh.semi.member.model.dao.MemberMapper;
import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.dto.UpdatePasswordDto;
import com.kh.semi.member.model.vo.Member;
import com.kh.semi.noti.EmailSender;
import com.kh.semi.noti.KakaoSender;
import com.kh.semi.noti.SmsSender;
import com.kh.semi.notifier.Notifier;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {
	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	private final List<Notifier> notifires;
	
	private final EmailSender emailSender;
	private final SmsSender smsSender;
	private final KakaoSender kakaoSender;
	
	// 좋은 점 
	// 1. 추적이 쉽다 : 값이 정해지는 곳이 생성자 한 군데
	// 2. 만들다 만 객체가 없음 : final 필드는 생성자에서 채워줘야 컴파일이 가능 구동시점에 문제를 파악할 수 있음
	// 3. 다른곳에 넘겨줘도 안전함
	// 4. 동시에 써도 안전함
	@Transactional // 이 메소드 안의 SQL문은 전부 성공하거나 전부 취소 => 원자성 보장
	public void insertMember(MemberDto member) {
		
		int count = memberMapper.countByMemberId(member.getMemberId());
		
		if(count > 0) {
			throw new DuplicateIdException("이미 존재하는 아이디 입니다.");
		}
		
		/*
		Member m = Member.builder()
						 .memberId(member.getMemberId())
						 .memberPwd(passwordEncoder.encode(member.getMemberPwd()))
						 .memberName(member.getMemberName())
						 .role("ROLE_USER")
						 .build();
		*/
		Member m = Member.create(member.getMemberId(), 
								 passwordEncoder.encode(member.getMemberPwd()), 
								 member.getMemberName());
		/*
		 * 일					어디서				이유
		 * -------------------------------------------------------------------------
		 * 아이디 중복검사			Service				DB를 다녀와야 알 수 있음
		 * -------------------------------------------------------------------------
		 * 비밀번호 암호화			Service				PasswordEncoder는 스프링 빈이라 Member가 가질 수 없음
		 * -------------------------------------------------------------------------
		 * 새 회원은 ROLE_USER	Domain				자기 값으로만 정해지는 규칙
		 * -------------------------------------------------------------------------
		 */
		
		int result = memberMapper.insertMember(m);
		/*
		 * @Transactional 없이 실행 : 예외가 발생해도 DB에 회원이 저장
		 * @Transactional 붙이고 실행 : 예외가 발생했을 때 DB에 회원이 저장 X => Rollback
		 */
		
		/*
		 * 1. 발생한 예외가 RuntimeException일 때만 롤백됨
		 * 2. try - catch로 삼키면 롤백이 안됨
		 * 3. 같은 클래스 안에서 부르면 안먹힘
		 */
		if(result < 1) {
			throw new FailInsertMemberException("일부러 낸 예외");
		}
		
		// 회원가입할 때 이메일보내고 어떤 아이디로 보냈는지 로그 찍어주세요.
		// 2주뒤
		// 회원가입할 때 문자도 보내고 어떤 아이디로 보냈는지 로그 찍어주세요.
		// 한달뒤
		// 회원가입할 때 카카오톡 보내고 어떤 아이디로 보냈는지 로그 찍어주세요.
		
		// 이메일을 보내는코드
		//log.info("메일 발송완료 아이디 : {}", member.getMemberId());
		/*
		emailSender.sendMail(member.getMemberId()); // 이메일발송
		smsSender.sendSms(member.getMemberId());
		kakaoSender.sendKakao(member.getMemberId());
		*/
		
		notifires.forEach(n -> n.send(member.getMemberId()));
	}
	
	@Transactional
	public void changePassword(CustomUserDetails user, UpdatePasswordDto upd) {
		// 1. upd => 변경 전 비밀번호, 변경 후 비밀번호, user => DB에서 조회해온 사용자의 정보
		// 2. 비밀번호값에 대한 유효성 검증	=> @Valid
		// 3. 현재 요청을 보낸 사용자가 입력한 기존의 비밀번호가 DB에 저장된 비밀번호와 매칭이 잘 되는지 확인
		String memberPwd = upd.getMemberPwd();
		String encodedPwd = user.getPassword();
		/*
		log.info("딱히 문제가 없는데??");
		if(!passwordEncoder.matches(memberPwd, encodedPwd)) {
			throw new CustomAuthenticationException("비밀번호가 일치하지 않습니다.");
		}
		*/
		matchingPassword(memberPwd, encodedPwd);
		// 4. 새로 입력한 비밀번호에 대한 encoding을 진행
		String newPassword = passwordEncoder.encode(upd.getUpdatePwd());
		// 5. Mapper로 PK및 새 비밀번호를 전달하여 UPDATE 작업
		memberMapper.changePassword(user.getUsername(), newPassword);
	}

	public void deleteByPassword(CustomUserDetails user, String password) {
		matchingPassword(password, user.getPassword());
		memberMapper.deleteByPassword(user.getUsername());
	}
	
	private void matchingPassword(String rawPassword, String encodedPassword) {
		if(!passwordEncoder.matches(rawPassword, encodedPassword)) {
			throw new CustomAuthenticationException("비밀번호가 일치하지 않습니다.");
		}
	}
	
	/*
	 * SOLID원칙
	 * 
	 * Single Responsibility Principle		==>		단일 책임 원칙
	 * 한 클래스(메소드)는 한 가지 이유로만 바뀐다
	 * 
	 * TokenUtil			토큰을 만드는 방식이 바뀔 때
	 * TokenService			토큰 발급, 저장 정책이 바뀔 때
	 * AuthService			로그인 절차가 바뀔 때
	 * 
	 * Dependency Inversion Principle		==>		의존관계 역전 원칙
	 * 구현체가 아니라 인터페이스에 의존해라
	 * 
	 * Open Closed Principle				==>		개방 폐쇄 원칙
	 * 확장에는 열려있어야하고 수정에는 닫혀있어야한다.
	 * 기능을 추가는 할 수 있어야하고 단, 잘돌아가던 코드는 고치지 않아야 한다.
	 * 
	 * Liskov Substitution Principle			==>		리스코프 치환 원칙
	 * 부모클래스에 정의된 약속 지키자
	 * 
	 * Interface Segregation Principle		==> 	인터페이스 분리 원칙
	 * 딱 필요한 만큼만 만들자
	 */
	
	// 평가유형 -> 포트폴리오유형
	//
	// 1월 5일 평가 문항 공개
	/*
	 * 기간 : 12/23(수) ~ 1/5(화)
	 * 발표 : 12/24(주제발표), 12/30(중간점검), 1/5(화)
	 * 주제, 기술스택 : 수업시간에 배운내용안에서는 완전 자유 -> 안 배운내용으로는 X
	 * AI 활용 : 가능
	 * 
	 * [ 최소 조건 ]
	 * - 로그인
	 * - 핵심 기능 1개의 CRUD
	 * 
	 * 참고사항 : 기능이 많다고 추가점수 안줌
	 * 
	 * [ 발표 ]
	 * 1인당 최대 5분
	 * 시연 + 핵심기능의 흐름 설명 1개만		
	 * 
	 * 질의응답 => 채점기준			=> 좋은 질문 가산점
	 * 공통 질문
	 * 1. 이 기능의 요청이 들어와서 응답이 나갈때까지 설명해보세요.
	 * 2. 이 기술을 왜 골랐고 다른 선택지는 없었나요?
	 * 
	 * 발표금지어 -> 다들 아시는것처럼, 수업시간에 한대로
	 * 답변금지어 -> AI가 해줬어요. 수업시간에 이렇게 했어요.
	 * 
	 * 사용자가 해야할 딱 한가지의 행동만 정하기
	 * 
	 * 문장으로 정의 => 나의 서비스는 누가 + 무슨 불편 + 어떻게 해결한다.
	 * 
	 * 프로세스 생각하기 => 회원가입 -> 로그인 -> 전체보기 -> 인풋요소 검색 -> 상세보기
	 * 
	 * 딱 필요한거만 고르기 => 인풋요소 검색 -> 상세보기
	 * 
	 */
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
