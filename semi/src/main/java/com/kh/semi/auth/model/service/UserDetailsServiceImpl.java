package com.kh.semi.auth.model.service;

import java.util.Collections;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kh.semi.auth.model.dao.AuthMapper;
import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
	
	private final AuthMapper authMapper;
	
	// 이 메소드는 회원을 찾아서 시큐리티 양식에 옮겨주는 역할
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// new Exception().printStackTrace();
		// log.info("username이 뭐지 : {}", username);
		
		Member user = authMapper.loadUser(username)
					.orElseThrow(() -> new UsernameNotFoundException("존재하지 않는 회원입니다."));
		
		/*
		if(user == null) {
			throw new UsernameNotFoundException("못찾겠다 꾀꼬리");
		}
		
		String role = user.getRole();
		GrantedAuthority authority = new SimpleGrantedAuthority(role);
		List<GrantedAuthority> authorities = Collections.singletonList(authority);
		*/
		
		return CustomUserDetails.builder()
								.username(user.getMemberId())
								.password(user.getMemberPwd())
								.memberName(user.getMemberName())
								.status(user.getStatus())
								.createDate(user.getCreateDate())
								.authorities(List.of(new SimpleGrantedAuthority(user.getRole())))
								.build();
	}

}
