package com.kh.spring.api.service;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.google.gson.JsonParser;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MapleServiceVerObject {
	
	private static final String BASE_URL = "https://open.api.nexon.com/maplestory/v1";
	private final RestTemplate restTemplate = new RestTemplate();
	
	
	public MapleServiceVerObject(@Value("${nexon.api.key}") String apiKey) {
		restTemplate.getInterceptors().add((request, body, execution) -> {
			request.getHeaders().set("x-nxopen-api-key", apiKey);
			return execution.execute(request, body);
		});
	}
	
	public String findId(String name) {
		
		String response = restTemplate.getForObject(BASE_URL + "/id?character_name={name}", String.class, name);
		
		String ocid = JsonParser.parseString(response)
							    .getAsJsonObject()
							    .get("ocid")
							    .getAsString();
	
		return restTemplate.getForObject(BASE_URL + "/character/basic?ocid={ocid}", String.class, ocid);
	}
	
	
	
	
	

}
