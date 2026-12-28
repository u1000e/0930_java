package com.kh.semi.auth.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LoginRequestDto {
	@Pattern(regexp="^[a-zA-Z0-9]*$", message="아이디는 영어 / 숫자만 사용가능합니다.")
	@Size(min=5, max=20, message="아이디는 5글자 이상 20글자 이하만 사용할 수 있습니다.")
	@NotBlank(message="아이디 값은 필수 입력사항입니다.")
	private String memberId;
	@Pattern(regexp="^[a-zA-Z0-9]*$", message="비밀번호는 영어 / 숫자만 사용가능합니다.")
	@Size(min=8, max=13, message="비밀번호는 8글자 이상 13글자 이하만 사용할 수 있습니다.")
	@NotBlank(message="비밀번호 값은 필수 입력사항입니다.")
	private String memberPwd;
}
