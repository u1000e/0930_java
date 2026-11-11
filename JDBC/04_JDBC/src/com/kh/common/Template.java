package com.kh.common;

import java.io.IOException;
import java.io.InputStream;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class Template {
	
	// Connection 객체를 생성 하지않고
	// SqlSession 객체를 반환하는 메소드를 구현할 것!
	
	public static SqlSession getSqlSession() {
		String config = "mybatis-config.xml";
		
		try {
			InputStream stream = Resources.getResourceAsStream(config);
			
			// 1. SqlSessionFactoryBuilder 만들기 => 기본 생성자를 호출한다.
			// 2. SqlSessionFactory 만들기 -> Builder를 참조해서 메소드를 호출한다.
			// 3. SqlSession 만들기 -> Factory를 참조해서 메소드를 호출한다.
			SqlSession sqlSession = new SqlSessionFactoryBuilder().build(stream).openSession();
			
			return sqlSession;
		} catch (IOException e) {
			e.printStackTrace();
		}
		 return null;
	}
	

}
