package com.kh.spring.member.model.service;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.kh.spring.exception.MemberIdNotFoundException;
import com.kh.spring.exception.PasswordNotMatchException;
import com.kh.spring.member.model.dao.MemberMapper;
import com.kh.spring.member.model.dto.MemberDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {
	/*
	 * 단일책임원칙
	 * Single Responsibility Principle
	 * SRP
	 * 
	 * 하나의 클래스(메소드)는 하나의 책임만을 가져야함
	 * => 이 클래스가 수정되는 이유는 오로지 단 한가지여야함
	 */
	
	// private final SqlSessionTemplate sqlSession;
	// private final MemberDao memberDao;
	private final PasswordEncoder passwordEncoder;
	private final MemberValidator memberValidator;
	private final MemberMapper memberMapper;
	/*
	@Autowired
	public MemberService(SqlSessionTemplate sqlSession, MemberDao memberDao) {
		this.sqlSession = sqlSession;
		this.memberDao = memberDao;
	}
	*/
	public MemberDto login(MemberDto member) {
		//return memberDao.login(sqlSession, member);
		MemberDto loginMember = memberMapper.login(member);
		/*
		if(loginMember == null) {
			throw new MemberIdNotFoundException("아이디 또는 비밀번호가 틀림");
		}
		// 아이디만 가지고 조회
		// 비밀번호 체크
		// 사용자가 입력한 비밀번호 평문 <=> DB에서 조회해온 암호화된 비밀번호 암호문
		if(passwordEncoder.matches(member.getMemberPwd(), loginMember.getMemberPwd())) {
			return loginMember;
		}
		return null;
		*/
		return validateLoginMember(loginMember, member.getMemberPwd());
	}
	
	private MemberDto validateLoginMember(MemberDto loginMember, String memberPwd) {
		findId(loginMember);
		return checkPwd(memberPwd, loginMember);
	}
	
	private void findId(MemberDto loginMember) {
		if(loginMember == null) {
			throw new MemberIdNotFoundException("아이디 또는 비밀번호가 틀림");
		}
	}
	
	private MemberDto checkPwd(String memberPwd, MemberDto loginMember) {
		if(passwordEncoder.matches(memberPwd, loginMember.getMemberPwd())) {
			return loginMember;
		}
		return null;
	}
	
	public void signUp(MemberDto member) {
		//System.out.println("사용자가 입력한 비밀번호 평문 : " + member.getMemberPwd() + ","sdf);
		//System.out.println("암호문 : " + passwordEncoder.encode(member.getMemberPwd()));
		
		//log.info("사용자가 입력한 비밀번호 평문 : {}", member.getMemberPwd());
		//log.info("암호화된 암호문 : {}", passwordEncoder.encode(member.getMemberPwd()));
		/*
		 * trace : 세밀하게추적할 때 debug보다 더 세밀하게 필요할 때 반복문 돌려볼 때
		 * debug : 개발 중 세밀한 로그확인이 필요할 때
		 * info  : 그냥 일반적으로 로그찍을 때
		 * warn  : 당장 오류는 아닌데 주의가 필요하다
		 * error : 예외 발생, 요청 처리 실패
		 */
		// 유효값 검증
		memberValidator.validatedMember(member);
		member.setMemberPwd(passwordEncoder.encode(member.getMemberPwd()));
		//memberDao.signUp(sqlSession, member);
		memberMapper.signUp(member);
	}

	public void update(MemberDto member, HttpSession session) {
		/*
		 * 실제 DB에 존재하는 ID인가?
		 * 
		 * MEMBER_NAME컬럼에 넣을 값이 컬럼의 크기보다 크지 않은가?
		 * 
		 * EMAIL컬럼에 넣을 값이 컬럼의 크기보다 크지않은가?
		 * 
		 * 둘 다 빈문자열이거나 NULL값이 아닌가?
		 * 
		 * EMAIL값이 EMAIL형식에 부합하는가?
		 */
		MemberDto loginMember = ((MemberDto)session.getAttribute("loginMember"));
		member.setMemberId(loginMember.getMemberId());
		int result = memberMapper.update(member);
		
		if(result != 1) {
			throw new RuntimeException("정보 수정에 실패했습니다. 관리자에게 문의하세요.");
		}
		// 갱신한 회원의 정보를 SessionScope에 존재하는 loginMember 키값의 MemberDto객체의 필드값으로 갱신하기
		loginMember.setMemberName(member.getMemberName());
		loginMember.setEmail(member.getEmail());
	}

	public void delete(HttpSession session, String memberPwd) {
		
		MemberDto loginMember = (MemberDto)session.getAttribute("loginMember");
		
		if(loginMember == null) {
			throw new RuntimeException("로그인부터해라~~~");
		}
		
		if(!passwordEncoder.matches(memberPwd, loginMember.getMemberPwd())) {
			throw new PasswordNotMatchException("비밀번호가 일치하지 않습니다.");
		}
		
		int result = memberMapper.delete(loginMember.getMemberId());
		
		if(result != 1) {
			throw new MemberIdNotFoundException("관리자에게 문의하세요.");
		}
		
		session.removeAttribute("loginMember");
	}
	
	
	
	
	
	
	
	
	
	
	

}
