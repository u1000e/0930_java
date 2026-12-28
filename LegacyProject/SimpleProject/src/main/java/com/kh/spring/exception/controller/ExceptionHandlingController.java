package com.kh.spring.exception.controller;

import java.security.InvalidParameterException;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import com.kh.spring.exception.BusinessException;
import com.kh.spring.exception.MemberIdNotFoundException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class ExceptionHandlingController {
	
	private ModelAndView createErrorResponse(RuntimeException e) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("msg", e.getMessage()).setViewName("include/error_page");
		return mv;
	}
	
	
	/*
	@ExceptionHandler({InvalidParameterException.class,
					   MemberIdNotFoundException.class})
	*/
	@ExceptionHandler(BusinessException.class)
	public ModelAndView invalidIdError(BusinessException e) {
		
		log.info("{}", e);
		ModelAndView mv = new ModelAndView();
		mv.addObject("msg", e.getMessage()).setViewName("include/error_page");
		return mv;
		
		//return createErrorResponse(e);
	}
	@ExceptionHandler(RuntimeException.class)
	public ModelAndView runtimeError(RuntimeException e) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("msg", "잠시 후 다시 시도해주세요.").setViewName("include/error_page");
		return mv;
	}
	
	@ExceptionHandler(MemberIdNotFoundException.class)
	public ModelAndView idNotFoundError(MemberIdNotFoundException e) {
		log.info("발생 예외 : {}, {}", e, e.getMessage());
		ModelAndView mv = new ModelAndView();
		// /WEB-INF/views/			.jsp
		mv.addObject("msg", e.getMessage()).setViewName("include/error_page");
		// request.setAttribute("키", "밸류") == mv.addObject("키", "밸류")
		return mv;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
