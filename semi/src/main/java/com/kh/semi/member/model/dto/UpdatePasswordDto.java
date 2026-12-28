package com.kh.semi.member.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@Getter
@Setter
@ToString
public class UpdatePasswordDto {
	@Pattern(regexp="^[a-zA-Z0-9]*$", message="비밀번호는 영어 / 숫자만 사용가능합니다.")
	@Size(min=8, max=13, message="비밀번호는 8글자 이상 13글자 이하만 사용할 수 있습니다.")
	@NotBlank(message="비밀번호 값은 필수 입력사항입니다.")
	private String memberPwd;
	@Pattern(regexp="^[a-zA-Z0-9]*$", message="비밀번호는 영어 / 숫자만 사용가능합니다.")
	@Size(min=8, max=13, message="비밀번호는 8글자 이상 13글자 이하만 사용할 수 있습니다.")
	@NotBlank(message="비밀번호 값은 필수 입력사항입니다.")
	private String updatePwd;
}
