package com.kh.plant.run;

import org.apache.ibatis.session.SqlSession;

import com.kh.common.Template;
import com.kh.plant.model.dao.PlantDao;
import com.kh.plant.view.PlantView;
import com.kh.snackfood.model.dto.FoodReviewDto;
import com.kh.snackfood.model.dto.SnackFoodDto;

public class Run {
	public static void main(String[] args) {
		
		
				
		
		new PlantView().mainMenu();
	}
}
