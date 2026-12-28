package com.kh.semi.auth.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDto {
	private String memberId;
	private String memberName;
	private String role;
	private String accessToken;
	private String refreshToken;
}
