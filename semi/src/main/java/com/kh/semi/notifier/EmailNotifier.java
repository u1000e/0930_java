package com.kh.semi.notifier;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class EmailNotifier implements Notifier {

	@Override
	public void send(String memberId) {
		log.info("이메일 발송 : {}", memberId);
	}

}
