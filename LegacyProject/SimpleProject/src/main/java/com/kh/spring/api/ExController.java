package com.kh.spring.api;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;

@RequestMapping("/maplestory/v1")
@RestController
public class ExController {
	
	
	@GetMapping("/id")
	public String getId(@RequestParam("x-nxopen-api-key") String apiKey,
						@RequestParam("name") String name) {
		// 대충 서비스 -> DAO -> DB 에서 name을 가지고 id를 조회해오는 코드
		
		Map<String, String> res = Map.of("ocid", "1231231");
		
		if(apiKey.equals("abc") && name.equals("홍길동")) {
			return new Gson().toJson(res);
		} else {
			return "실패했다잉~";
		}
		
	}

}
