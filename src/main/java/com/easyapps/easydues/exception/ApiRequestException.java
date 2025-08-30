package com.easyapps.easydues.exception;

import org.springframework.http.HttpStatus;

public class ApiRequestException extends RuntimeException {

    private static final long serialVersionUID = 1L;
	
	private final String messageCode;
    private final HttpStatus httpStatus;

    public ApiRequestException(String messageCode, String messageTxt, HttpStatus httpStatus) {
        super(messageTxt);
        this.messageCode = messageCode;
        this.httpStatus = httpStatus;
    }

    public String getMessageCode() {
        return messageCode;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

}
