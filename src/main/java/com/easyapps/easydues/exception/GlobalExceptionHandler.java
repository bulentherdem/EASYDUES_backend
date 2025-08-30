package com.easyapps.easydues.exception;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.logging.ErrorLogger;
import com.easyapps.easydues.logging.enums.ErrorType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Collections;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private ErrorLogger errorLogger;

    @ExceptionHandler(ApiRequestException.class)
    public ResponseEntity<ApiResponseDTO> handleApiRequestException(ApiRequestException ex) {
        errorLogger.log(ErrorType.SYSTEM, "GlobalExceptionHandler", ex.getMessage(), ex);

        ApiResponseDTO response = new ApiResponseDTO(
                ex.getMessageCode(),
                ex.getMessage(),
                ex.getHttpStatus().value(),
                Collections.emptyList(),  // ✅ data hiçbir zaman null değil
                ZonedDateTime.now(ZoneOffset.UTC)
        );

        return new ResponseEntity<>(response, ex.getHttpStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseDTO> handleGenericException(Exception ex) {
        errorLogger.log(ErrorType.SYSTEM, "GlobalExceptionHandler", ex.getMessage(), ex);

        ApiResponseDTO response = new ApiResponseDTO(
                "UNEXPECTED_ERROR",
                "An unexpected error occurred.",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                Collections.emptyList(), // ✅ boş liste dönülüyor
                ZonedDateTime.now(ZoneOffset.UTC)
        );

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
