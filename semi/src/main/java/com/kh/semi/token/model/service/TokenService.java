package com.kh.semi.token.model.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.token.util.TokenUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TokenService {
	
	private final TokenUtil tokenUtil;
	
	public Map<String, String> getTokens(CustomUserDetails user) {
		//String accessToken = tokenUtil.getAccessToken(user);
		//log.info("생성된 JWT : {}", accessToken);
		
		return Map.of("accessToken", tokenUtil.getAccessToken(user),
					  "refreshToken", tokenUtil.getRefreshToken(user));
	}
	
	

}
