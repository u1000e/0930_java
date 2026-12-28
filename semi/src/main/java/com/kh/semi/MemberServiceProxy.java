package com.kh.semi;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.kh.semi.member.model.dao.MemberMapper;
import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.service.MemberService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class MemberServiceProxy /*extends MemberService*/{
/*
	private final MemberService target;
	private final PasswordEncoder passwordEncoder;

	public MemberServiceProxy(MemberMapper memberMapper, PasswordEncoder passwordEncoder) {
		super(memberMapper, passwordEncoder);
	}
	
	@Override
	public void insertMember(MemberDto member) {
		long start = System.currentTimeMillis();
		target.insertMember(member);
		log.info("{}ms", System.currentTimeMillis() - start);
	}
	*/

}
