package com.kh.semi.auth.model.dao;

import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.semi.member.model.vo.Member;

@Mapper
public interface AuthMapper {
	
	@Select("""
				SELECT
				       MEMBER_ID
				     , MEMBER_PWD
				     , MEMBER_NAME
				     , ROLE
				     , STATUS
				     , CREATE_DATE
				  FROM
				       SEMI_MEMBER
				 WHERE
				       STATUS = 'N'
				   AND
				       MEMBER_ID = #{username}
			""")
	Optional<Member> loadUser(String username);

}
