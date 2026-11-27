package com.kh.member.model.service;

import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.common.Template;
import com.kh.member.model.dao.MemberDao;
import com.kh.member.model.dto.MemberDto;

public class MemberService {
	
	private MemberDao md = new MemberDao();
	
	public int insertMember(MemberDto member) {
		
		SqlSession session = Template.getSqlSession();
		
		int result = md.insertMember(session, member);
		
		if(result > 0) {
			session.commit();
		}
		
		session.close();
		
		return result;
	}
	
	public MemberDto login(MemberDto member) {
		/*
		if(member == null || member.getMemberId() == null || member.getMemberId().trim().isEmpty()) {
			throw new RuntimeException("예외발생 아이디값머시기~~");
		}
		String pattern = "^[a-zA-Z0-9]{8,30}$";
		if(!member.getMemberId().matches(pattern)) {
			throw new RuntimeException("너 감히 한글일 입~~");
		}
		
		md.selectEmailByEmail()
		*/
		SqlSession session = Template.getSqlSession();
		
		MemberDto loginMember = md.login(session, member);
		
		session.close();
		
		return loginMember;
	}
	
	public int updateMember(Map<String, String> map) {
		
		SqlSession session = Template.getSqlSession();
		
		int result = md.updateMember(session, map);
		
		if(result > 0) {
			session.commit();
		}
		
		session.close();
		
		return result;
	}
	
	public int deleteMember(MemberDto member) {
		
		
		
		
		
		SqlSession session = Template.getSqlSession();
		int result = md.deleteMember(session, member);
		if(result > 0) {
			session.commit();
		}
		session.close();
		return result;
	}
	
	
	
	
	
	
	
	
	
	
	

}
