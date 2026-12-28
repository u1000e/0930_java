package com.kh.spring.api.service;

import java.net.URI;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.google.gson.JsonParser;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MapleService {
	
	private static final String BASE_URL = "https://open.api.nexon.com/maplestory/v1";
	private final RestTemplate restTemplate;
	
	@Value("${nexon.api.key}")
	private String apiKey;
	
	public MapleService() {
		this.restTemplate = new RestTemplate();
	}
	
	public String findId(String name) {
		
		URI idUri = UriComponentsBuilder.fromHttpUrl(BASE_URL + "/id")
										.queryParam("character_name", name)
										.encode(StandardCharsets.UTF_8)
										.build()
										.toUri();
		
		/*
		HttpHeaders headers = new HttpHeaders();
		headers.set("x-nxopen-api-key", apiKey);
		String response = 
		restTemplate.exchange(idUri, HttpMethod.GET, new HttpEntity<>(headers), String.class).getBody();
		*/
		String response = request(idUri);
		log.info("ocid값 : {}", response);
		
		// String value = response.substring(9, response.lastIndexOf("\""));
		// log.info("value : {}", value);
		
		String ocid = JsonParser.parseString(response)
							    .getAsJsonObject()
							    .get("ocid")
							    .getAsString();
		
		log.info("ocid값 : {}", ocid);
		
		URI basicUri = UriComponentsBuilder.fromHttpUrl(BASE_URL + "/character/basic")
										   .queryParam("ocid", ocid)
										   .build()
										   .toUri();
		return request(basicUri);
	}
	
	// 메이플 API 공통으로 사용
	private String request(URI uri) {
		
		HttpHeaders headers = new HttpHeaders();
		headers.set("x-nxopen-api-key", apiKey);
		
		String response = 
		restTemplate.exchange(uri, HttpMethod.GET, new HttpEntity<>(headers), String.class).getBody();
		
		return response;
	}

	public String findNotice() {
		URI noticeUri = UriComponentsBuilder.fromHttpUrl(BASE_URL + "/notice")
											.build()
											.toUri();
		return request(noticeUri);
	}
	
	
	
	

}
