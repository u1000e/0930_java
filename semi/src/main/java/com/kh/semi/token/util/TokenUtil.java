package com.kh.semi.token.util;

import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.kh.semi.auth.model.vo.CustomUserDetails;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class TokenUtil {
	// 토큰을 만드는 기능, 토큰을 검증하는 기능
	
	// header, payload, sinature
	/*
	{
		Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();
		String headerJson = "{\"alg\":\"HS256\"}";
		String header = encoder.encodeToString(headerJson.getBytes(StandardCharsets.UTF_8));
	}
	*/
	@Value("${jwt.secret}")
	private String secretKey;
	private SecretKey key;
	
	@PostConstruct
	public void init() {
		byte[] arr = Base64.getDecoder().decode(secretKey);
		this.key = Keys.hmacShaKeyFor(arr);
	}
	
	public String getAccessToken(CustomUserDetails user) {
		/*
		Instant now = Instant.now();
		return Jwts.builder()
				   .subject(user.getUsername())
				   .issuedAt(Date.from(now))
				   //.expiration(Date.from(now.plus(Duration.ofMinutes(15))))
				   .expiration(Date.from(now.plus(Duration.ofDays(1))))
				   .claim("memberName", user.getMemberName())
				   .signWith(key)
				   .compact();
	   */
		return createToken(user, Duration.ofMinutes(15));
	}
	
	public String getRefreshToken(CustomUserDetails user) {
		return createToken(user, Duration.ofDays(1));
	}
	
	private String createToken(CustomUserDetails user, Duration duration) {
		Instant now = Instant.now();
		return Jwts.builder()
				   .subject(user.getUsername())
				   .issuedAt(Date.from(now))
				   .expiration(Date.from(now.plus(duration)))
				   .claim("memberName", user.getMemberName())
				   .signWith(key)
				   .compact();
	}
	
	public Claims parseJwt(String token) {
		return Jwts.parser()
				   .verifyWith(key)
				   .build()
				   .parseSignedClaims(token)
				   .getPayload();
		// 서명을 다시 계산해서 비교 + 만료여부 확인
	}
	
	
	
	
}
