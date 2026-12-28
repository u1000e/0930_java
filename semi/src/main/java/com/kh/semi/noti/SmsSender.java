package com.kh.semi.noti;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class SmsSender {
	
	public void sendSms(String memberId) {
		// SMS보내는 코드~~~
		log.info("문자 발송 완료 아이디 : {}", memberId);
	}

}
