package com.kh.spring.member.model.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.kh.spring.member.model.dto.MemberDto;

@Mapper
public interface MemberMapper {
	
	@Select("""
				SELECT
				       MEMBER_ID
				     , MEMBER_PWD
				     , MEMBER_NAME
				     , EMAIL
				     , ENROLL_DATE
				  FROM
				       TB_MEMBER
				 WHERE
				       MEMBER_ID = #{memberId}
				   AND
				       STATUS = 'N'
			""")
	MemberDto login(MemberDto member);
	
	@Insert("INSERT INTO TB_MEMBER VALUES(#{memberId}, #{memberPwd}, #{memberName}, #{email}, SYSDATE, 'N')")
	void signUp(MemberDto member);

	@Update("UPDATE TB_MEMBER SET MEMBER_NAME = #{memberName}, EMAIL = #{email} WHERE MEMBER_ID = #{memberId}")
	int update(MemberDto member);
	
	@Update("UPDATE TB_MEMBER SET STATUS = 'Y' WHERE MEMBER_ID = #{memberId} AND STATUS = 'N'")
	int delete(String memberId);
	
	

}
