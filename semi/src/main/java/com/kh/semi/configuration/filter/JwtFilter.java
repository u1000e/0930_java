package com.kh.semi.configuration.filter;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.kh.semi.token.util.TokenUtil;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {
	
	private final TokenUtil jwtUtil;
	private final UserDetailsService userDetailsService;
	
	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
		return request.getRequestURI().equals("/api/auth/login") ||
			   ("POST".equals(request.getMethod()) && request.getRequestURI().equals("/api/members"));
	}
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		//log.info("필터 지나가유 ~ {}", request.getRequestURI());
		// 요청 시 헤더에 포함된 필터를 추출해서 필터를 검증하는 작업
		
		String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
		
		if(authorization == null || !authorization.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		//log.info("토큰와용? > {}", authorization);
		
		// Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyMzAiLCJpYXQiOjE3OTc5MTcyNDAsImV4cCI6MTc5NzkxODE0MCwibWVtYmVyTmFtZSI6IuycoOyggDMwIn0.Uiz4yyPZnOb0JFRa5ZNxeGybt5flgJNPRY6CGghwA3A
		String token = authorization.substring(7);
		
		// 검증
		try {
			
			Claims claims = jwtUtil.parseJwt(token);
			String username = claims.getSubject();
			
			/* ---------------------------------------------------------------------------- */
			
			UserDetails user = 
					userDetailsService.loadUserByUsername(username);
			UsernamePasswordAuthenticationToken authentication
			= new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
			authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			SecurityContextHolder.getContext().setAuthentication(authentication);
		
		} catch(ExpiredJwtException e) {
			//new ErrorResponse(401, "만료된 토큰입니다", null);
			response.setStatus(401);
			response.setContentType("application/json; charset=UTF-8");
			response.getWriter()
				    .write("{\"code\":401,\"msg\":\"만료된토큰입니다\"}");
			return;
		} catch(JwtException | UsernameNotFoundException e) {
			response.setStatus(401);
			response.setContentType("application/json; charset=UTF-8");
			response.getWriter()
					.write("{\"code\":401,\"msg\":\"유효하지않은토큰입니다.\"}");
			return;
		}
		filterChain.doFilter(request, response);
	}
	
	
	
	

}
