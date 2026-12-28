package com.kh.spring.api;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ForwardController {
	
	@GetMapping("maple")
	public String toMaple() {
		return "api/maple";
	}

}
