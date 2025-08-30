package com.easyapps.easydues.service;



public interface RedisService {

	void saveCode(String email, String code);

	String getCode(String email);

	void deleteCode(String email);

	boolean validateCode(String email, String code);

	

	
}
