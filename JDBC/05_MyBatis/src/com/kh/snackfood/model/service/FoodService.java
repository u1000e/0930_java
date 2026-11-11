package com.kh.snackfood.model.service;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.common.Template;
import com.kh.snackfood.model.dao.FoodDao;
import com.kh.snackfood.model.dto.SnackFoodDto;

public class FoodService {
	private FoodDao fd = new FoodDao();
	
	public List<SnackFoodDto> selectFoodList() {
		SqlSession session = Template.getSqlSession();
		// 음식이름 : 바질떡볶이
		// 분류    : 떡볶이
		// 가격    : 15000
		// -------------------------
		// 후기
		// 바질떡볶이 완전 맛있어요
		// 바질 향이 이상해요
		// 초록색 웩
		
		// 음식이름 : 엽기떡볶이
		// 분류    : 떡볶이
		// 가격    : 14000
		// -------------------------
		// 후기
		// 엽떡 맛있어요~ 
		// 너무 매워요 ㅠㅠ
		// 쿼리 1번 - 음식 전체조회
		/*
		List<SnackFoodDto> foods = fd.selectFoods(session);
		
		// 쿼리 N번 - 각 음식에 대한 리뷰 조회
		for(SnackFoodDto f : foods) {
			List<FoodReviewDto> reviews = 
					fd.selectReviews(session, f.getFoodNo());
			 f.setReviews(reviews);
		}
		
		System.out.println("---- ResultMap 사용하기 이전 -----");
		for(SnackFoodDto f : foods) {
			System.out.println("음식의 정보 : " + f.getFoodName());
			System.out.println("음식의 가격 : " + f.getPrice());
			System.out.println("----------------------------");
			System.out.println(f.getReviews());
		}
		*/
		// 시간!! 얼마나 걸릴까??
		// 쿼리 실행시간 1ns
		// + 
		// 네트워크 왕복 시간 / 자바서버 / DB서버
		//					->
		//							<-
		//					0.5 ~ 2ms -> 수십ms..?
		// + 
		// SQL 파싱 + 실행 계획 수립 => DB가 받아서 분석하는 비용
		// 커넥션 점유 -> 쿼리가 전부 끝날때까지 커넥션을 계속 붙잡고 있어야함
		
		// 리뷰를 조회하려고 하는 유저 : 초당 10만명쯤?
		
		List<SnackFoodDto> foods = fd.selectFoodList(session);
		// System.out.println("ResultMap사용 이후~~~"); 
		
		session.close();
		
		return foods;
	}
	
	public List<SnackFoodDto> selectByCondition(Map<String, String> arguments){
		
		SqlSession session = Template.getSqlSession();
		/*
		switch(arguments.get("menuNo")) {
		case "1" : fd.selectFoodByFoodName(session, map); break;
		case "2" : fd.selectFoodByReviewWriter(session, map); break;
		case "3" : fd.selectFoodByReviewContent(session, map); break;
		}
		*/
		List<SnackFoodDto> foods = fd.selectByCondition(session, arguments);
		
		session.close();
		
		return foods;
	}
	
	
	
	
	
	
	
	
	

}
