package com.kh.semi;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Aspect // 끼워넣을 코드 묶음
@Component
public class Test {
						// Pointcut : 어디에 끼울지
	@Around("execution(* com.kh.semi..service.*.*(..))")
	public Object measure(ProceedingJoinPoint joinPoint) throws Throwable {
		long start = System.currentTimeMillis();
		try {
			return joinPoint.proceed();
		} finally{
			long time = System.currentTimeMillis() - start;
			log.info("{} : {}ms", joinPoint.getSignature().toShortString(), time);
		}
	}

}










