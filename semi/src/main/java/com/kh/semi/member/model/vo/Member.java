package com.kh.semi.member.model.vo;

import java.sql.Date;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Member {
	private String memberId;
	private String memberPwd;
	private String memberName;
	private String role;
	private String status;
	private Date createDate;
	
	// ???? => encode => 넓은의미로 다른 모양으로 바꾼다
	
	
	// 암호화 => encryption => 복호화
	// 비밀번호 => encryption X, hasing O
	// 해싱	=> Hashing
	
	public static Member create(String memberId, String hashedPwd, String memberName) {
		return Member.builder()
					 .memberId(memberId)
					 .memberPwd(hashedPwd)
					 .memberName(memberName)
					 .role("ROLE_USER")
					 .build();
		
	}

}
