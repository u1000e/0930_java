package com.kh.semi.noti;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class KakaoSender {
	
	public void sendKakao(String memberId) {
		// 카톡 보내는 코드~~
		log.info("카카오톡 발송완료 아이디 : {}", memberId);
	}

}
