package com.easyapps.easydues.service;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.model.User;

public interface AuthenticationService {

	ApiResponseDTO resetPasswordAndRespond(String email, String newPassword);

	ApiResponseDTO signUp(User user, String acceptLanguage, String requestURI);

	ApiResponseDTO signIn(String email, String password) throws ApiRequestException;

}
