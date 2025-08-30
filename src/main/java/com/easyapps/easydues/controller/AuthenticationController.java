package com.easyapps.easydues.controller;

import java.util.Map;
import javax.servlet.http.HttpServletRequest;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.AuthRequestDTO;
import com.easyapps.easydues.model.User;
import com.easyapps.easydues.service.AuthenticationService;
import com.easyapps.easydues.service.EmailService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value="/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final EmailService emailService;
    private final AuthenticationService authenticationService;

    /** Kullanıcı kaydı */
    @PostMapping("sign-up")
    public ResponseEntity<ApiResponseDTO> signUp(
            @RequestBody User user,
            @RequestHeader(value = "Accept-Language", required = false) String acceptLanguage,
            HttpServletRequest request) {

    	ApiResponseDTO responseDto = authenticationService.signUp(user, acceptLanguage, request.getRequestURI());

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Kullanıcı girişi */
    @PostMapping("sign-in")
    public ResponseEntity<ApiResponseDTO> signIn(@RequestBody AuthRequestDTO requestDto) {

    	ApiResponseDTO responseDto = authenticationService.signIn(requestDto.getEmail(), requestDto.getPassword());

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Kullanıcı aktivasyonu (HTML response) */
    @GetMapping("activate")
    public ResponseEntity<String> activateUser(@RequestParam("token") String token) {
        String htmlResponse = emailService.getActivationHtmlResponse(token);

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(htmlResponse);
    }

    /** Şifre sıfırlama kodu gönder */
    @PostMapping("send-reset-code")
    public ResponseEntity<ApiResponseDTO> sendResetCode(@RequestBody Map<String, String> request) {
        String email = request.get("email");

        ApiResponseDTO responseDto = emailService.sendHtmlPasswordResetEmail(email);

        
        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Kod doğrulama */
    @PostMapping("verify-code")
    public ResponseEntity<ApiResponseDTO> verifyCode(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String code = request.get("code");

        ApiResponseDTO responseDto = emailService.verifyResetCode(email, code);

        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }

    /** Şifre sıfırlama */
    @PostMapping("reset-password")
    public ResponseEntity<ApiResponseDTO> resetPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String newPassword = request.get("newPassword");

        ApiResponseDTO responseDto = authenticationService.resetPasswordAndRespond(email, newPassword);
      
        return ResponseEntity
                .status(responseDto.getHttpStatus())
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseDto);
    }
}
