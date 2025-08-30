package com.easyapps.easydues.service.impl;

import java.util.Collections;
import java.util.Random;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.http.HttpStatus;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.repository.UserRepository;
import com.easyapps.easydues.service.EmailService;
import com.easyapps.easydues.service.RedisService;
import com.easyapps.easydues.service.UserService;
import com.easyapps.easydues.util.ApiResponseHelper;
import com.easyapps.easydues.exception.ApiRequestException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;
    private final UserRepository userRepository;
    private final RedisService redisService;
    private final ApiResponseHelper apiResponseHelper;
    private final UserService userService;

    @Override
    public ApiResponseDTO sendActivationEmail(String toEmail, String activationLink) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Account Activation");
        message.setText("Hello,\n\nThank you for registering. Please activate your account by clicking the link below:\n"
                + activationLink + "\n\nThanks.");
        mailSender.send(message);
        
        return apiResponseHelper.buildSuccess(
                "ACTIVATION_EMAIL_SENT",
                "An activation email has been sent to your registered email address. Please check your inbox and follow the instructions to activate your account.",
                Collections.emptyList()
            );
    }

    @Override
    public ApiResponseDTO sendActivationCode(String toEmail, String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Your Activation Code");
        message.setText("Hello,\n\nThank you for registering.\n"
                + "Your activation code is: " + code + "\n\n"
                + "Please enter this code in the app to activate your account.\n\n"
                + "Thanks.");
        mailSender.send(message);

        return apiResponseHelper.buildSuccess(
                "ACTIVATION_CODE_SENT",
                "An activation code has been sent to your registered email. Please check your inbox and enter the code to activate your account.",
                Collections.emptyList()
            );
        
    }

    @Override
    public ApiResponseDTO sendHtmlPasswordResetEmail(String email) {
        try {
            userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiRequestException(
                    "USER_NOT_FOUND",
                    "User is not found!",
                    HttpStatus.BAD_REQUEST
                ));

            String code = String.format("%05d", new Random().nextInt(100000));
            redisService.saveCode(email, code);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(email);
            helper.setSubject("Your Password Reset Code");

            String htmlContent = "<!DOCTYPE html>"
                    + "<html lang='en'><head><meta charset='UTF-8'>"
                    + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
                    + "<style>"
                    + "body { font-family: Arial, sans-serif; background-color: #f4f4f4; margin: 0; padding: 0; }"
                    + ".container { max-width: 600px; margin: 40px auto; background-color: #fff; padding: 30px; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); text-align: center; }"
                    + ".header { font-size: 24px; font-weight: bold; color: #2E86C1; margin-bottom: 20px; }"
                    + ".code { font-size: 28px; font-weight: bold; color: #E74C3C; margin: 20px 0; letter-spacing: 3px; }"
                    + ".button { display: inline-block; padding: 12px 25px; background-color: #2E86C1; color: #fff; text-decoration: none; border-radius: 5px; margin-top: 20px; }"
                    + ".footer { font-size: 14px; color: #555; margin-top: 30px; }"
                    + "@media only screen and (max-width: 600px) { .container { padding: 20px; } .code { font-size: 24px; } }"
                    + "</style></head>"
                    + "<body><div class='container'>"
                    + "<div class='header'>Password Reset Request</div>"
                    + "<p>Hello,</p>"
                    + "<p>You requested to reset your password. Use the code below to proceed:</p>"
                    + "<div class='code'>" + code + "</div>"
                    + "<p>If you did not request a password reset, please ignore this email.</p>"
                    + "<a class='button' href='#'>Reset Password</a>"
                    + "<div class='footer'>© 2025 EasyDues. All rights reserved.</div>"
                    + "</div></body></html>";

            helper.setText(htmlContent, true);
            mailSender.send(message);

            return apiResponseHelper.buildSuccess(
                "RESET_CODE_SENT",
                "A verification code has been sent. Please check your email.",
                Collections.emptyList()
            );

        } catch (MessagingException e) {
            throw new ApiRequestException(
                "RESET_CODE_FAILED",
                "Failed to send password reset code. Please try again.",
                HttpStatus.BAD_REQUEST
            );
        }
    }

    @Override
    @Transactional
    public String getActivationHtmlResponse(String token) {
        boolean isActivated = userService.activateUserByToken(token);

        String message = isActivated
                ? "Tebrikler! Hesap kullanıma açıldı. Mobil uygulamanız üzerinden kullanmaya başlayabilirsiniz."
                : "Üzgünüm bir şeyler ters gitti. Lütfen uygulamanın geliştiricisi ile iletişime geçiniz, mail: aa@aa.com";

        return "<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'>"
                + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
                + "<title>Account Activation</title><style>"
                + "body { font-family: Arial, sans-serif; background-color: #f4f4f4; display: flex; justify-content: center; align-items: center; height: 100vh; }"
                + ".container { background-color: #fff; padding: 40px; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.2); text-align: center; max-width: 500px; }"
                + ".icon { font-size: 50px; margin-bottom: 20px; }"
                + ".success { color: green; }"
                + ".error { color: red; }"
                + "p { color: #555; font-size: 16px; }"
                + "</style></head><body>"
                + "<div class='container'>"
                + "<div class='icon'>" + (isActivated ? "&#9989;" : "&#10060;") + "</div>"
                + "<h2 class='" + (isActivated ? "success" : "error") + "'>" + message + "</h2>"
                + "<p>Thank you for using EasyDues.</p>"
                + "</div></body></html>";
    }

    @Override
    public ApiResponseDTO verifyResetCode(String email, String code) {
        try {
            boolean isValid = redisService.validateCode(email, code);

            if (!isValid) {
                throw new ApiRequestException(
                    "INVALID_VERIFICATION_CODE",
                    "Invalid verification code",
                    HttpStatus.INTERNAL_SERVER_ERROR
                );
            }

            return apiResponseHelper.buildSuccess(
                "VERIFICATION_CODE_SUCCESS",
                "Code verified successfully",
                Collections.emptyList()
            );

        } catch (Exception ex) {
            throw new ApiRequestException(
                "CODE_VERIFICATION_FAILED",
                "An error occurred during code verification. Please try again.",
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public void clearCode(String email) {
        redisService.deleteCode(email);
    }
}