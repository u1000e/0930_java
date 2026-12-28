package com.kh.semi.member.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PasswordDto {
	@Pattern(regexp="^[a-zA-Z0-9]*$", message="비밀번호는 영어 / 숫자만 사용가능합니다.")
	@Size(min=8, max=13, message="비밀번호는 8글자 이상 13글자 이하만 사용할 수 있습니다.")
	@NotBlank(message="비밀번호 값은 필수 입력사항입니다.")
	private String password;
}
