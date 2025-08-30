package com.easyapps.easydues.service;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.AuthResponseDTO;

public interface  EmailService {

	ApiResponseDTO sendActivationEmail(String toEmail, String activationLink);

	ApiResponseDTO sendActivationCode(String toEmail, String code);

	ApiResponseDTO sendHtmlPasswordResetEmail(String email);

	String getActivationHtmlResponse(String token);

	void clearCode(String email);

	ApiResponseDTO verifyResetCode(String email, String code);


	
}




