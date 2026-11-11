package com.kh.snackfood.model.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.snackfood.model.dto.FoodReviewDto;
import com.kh.snackfood.model.dto.SnackFoodDto;

public class FoodDao {
	
	public List<SnackFoodDto> selectFoods(SqlSession session) {
		return session.selectList("foodMapper.selectFoods");
	}
	
	public List<FoodReviewDto> selectReviews(SqlSession session, Long foodNo){
		return session.selectList("foodMapper.selectReviews", foodNo);
	}
	
	public List<SnackFoodDto> selectFoodList(SqlSession session){
		return session.selectList("foodMapper.selectFoodList");
	}
	
	public List<SnackFoodDto> selectByCondition(SqlSession session, 
												Map<String, String> arguments){
		return session.selectList("foodMapper.selectByCondition", arguments);
	}

}
