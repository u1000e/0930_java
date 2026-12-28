package com.kh.semi.noti;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class EmailSender {
	
	public void sendMail(String memberId) {
		// 이메일을 보내는코드~~
		log.info("이메일 발송 완료 발송아이디 : {}", memberId);
	}

}
