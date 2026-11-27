package com.kh.member.controller;

public class Attribute {
	
	private String key;
	private Object value;
	
	public void setAttribute(String key, Object value) {
		this.key = key;
		this.value = value;
	}
	
	
	
	public Attribute() {
		super();
	}



	public Object getAttribute(String key) {
		return value;
	}
	
	public Attribute(String key, Object value) {
		super();
		this.key = key;
		this.value = value;
	}
	
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public Object getValue() {
		return value;
	}
	public void setValue(Object value) {
		this.value = value;
	}
	
	
	
	

}
