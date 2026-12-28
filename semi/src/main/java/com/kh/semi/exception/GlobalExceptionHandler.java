package com.kh.semi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.semi.exception.model.dto.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(CustomAuthenticationException.class)
	public ResponseEntity<ErrorResponse> handleAuthenticationError(CustomAuthenticationException e){
		/*
		 * 1. 아이디가 존재하지 않음(404)
		 * 2. 비밀번호 틀림(401)
		 */
		return ResponseEntity.status(401).body(new ErrorResponse(401, e.getMessage(), null));
	}
	
	@ExceptionHandler(DuplicateIdException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateId(DuplicateIdException e){
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));
	}
	
	@ExceptionHandler(FailInsertMemberException.class)
	public ResponseEntity<ErrorResponse> handleFailInsertMember(FailInsertMemberException e){
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));
	}

}
