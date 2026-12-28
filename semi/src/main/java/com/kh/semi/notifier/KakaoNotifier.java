package com.kh.semi.notifier;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class KakaoNotifier implements Notifier {

	@Override
	public void send(String memberId) {
		log.info("카카오 문자발송 : {}", memberId);

	}

}
