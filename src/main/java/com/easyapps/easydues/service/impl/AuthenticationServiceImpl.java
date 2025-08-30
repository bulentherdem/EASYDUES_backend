package com.easyapps.easydues.service.impl;

import com.easyapps.easydues.dto.ApiResponseDTO;
import com.easyapps.easydues.dto.AuthResponseDTO;
import com.easyapps.easydues.dto.UserDTO;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.logging.AuditLogger;
import com.easyapps.easydues.logging.ErrorLogger;
import com.easyapps.easydues.logging.enums.AuditAction;
import com.easyapps.easydues.logging.enums.ErrorType;
import com.easyapps.easydues.mapper.UserMapper;
import com.easyapps.easydues.model.User;
import com.easyapps.easydues.model.enums.RecordStatus;
import com.easyapps.easydues.repository.UserRepository;
import com.easyapps.easydues.security.JwtUtil;
import com.easyapps.easydues.service.AuthenticationService;
import com.easyapps.easydues.service.EmailService;
import com.easyapps.easydues.util.ApiResponseHelper;
import com.easyapps.easydues.util.Constants;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final ErrorLogger errorLogger;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    private final AuditLogger auditLogger;
    private final ApiResponseHelper apiResponseHelper;

    @Override
    public ApiResponseDTO signIn(String email, String password) throws ApiRequestException {
        try {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new ApiRequestException(
                            "USER_NOT_FOUND",
                            "User is not found!",
                            HttpStatus.BAD_REQUEST
                    ));

            if (user.getRecStatusCode() == RecordStatus.PENDING.getCode()) {
                String newToken = UUID.randomUUID().toString();
                user.setActivationToken(newToken);
                userRepository.saveAndFlush(user);

                String activationLink = Constants.ACTIVATION_BASE_URL + "?token=" + newToken;
                emailService.sendActivationEmail(user.getEmail(), activationLink);

                throw new ApiRequestException(
                        "USER_NOT_ACTIVE",
                        "User is not active!",
                        HttpStatus.BAD_REQUEST
                );
            }

            if (!passwordEncoder.matches(password, user.getPassword())) {
                throw new ApiRequestException(
                        "INVALID_USER_OR_PASSWORD",
                        "Invalid user or password!",
                        HttpStatus.BAD_REQUEST
                );
            }

            user.setLastLoginAt(Instant.now());
            userRepository.save(user);

            String token = jwtUtil.generateToken(email);
            AuthResponseDTO dto = new AuthResponseDTO(token, user.getUserType().name());

            return apiResponseHelper.buildSuccess(
                    "USER_SIGNIN_SUCCESS",
                    "User signed in successfully",
                    Collections.singletonList(dto)
            );

        } catch (ApiRequestException ex) {
            errorLogger.log(ErrorType.AUTHENTICATION, "AuthenticationServiceImpl::signIn", "SignIn Error: {}", ex);
            throw ex;
        } catch (Exception ex) {
            errorLogger.log(ErrorType.UNKNOWN, "AuthenticationServiceImpl::signIn", "Unknown SignIn Error: {}", ex);
            throw new ApiRequestException(
                    "USER_SIGNIN_FAILED",
                    "Sign-in failed. Please try again!",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public ApiResponseDTO signUp(User user, String lang, String requestPath) throws ApiRequestException {
        try {
            user.setActivationToken(UUID.randomUUID().toString());

            Optional<User> checkUser = userRepository.findByEmail(user.getEmail());
            if (checkUser.isPresent()) {
                throw new ApiRequestException(
                        "EMAIL_ALREADY_REGISTERED",
                        "This email is already in use.",
                        HttpStatus.BAD_REQUEST
                );
            }

            User savedUser = userRepository.save(user);
            String activationLink = Constants.ACTIVATION_BASE_URL + "?token=" + savedUser.getActivationToken();
            emailService.sendActivationEmail(savedUser.getEmail(), activationLink);

            auditLogger.log(savedUser.getUserType(), AuditAction.CREATE_USER, "Created user: " + savedUser.getEmail());

            UserDTO userDto = UserMapper.INSTANCE.toDTO(savedUser);

            return apiResponseHelper.buildSuccess(
                    "USER_REGISTRATION_SUCCESS",
                    "Registration successful. Please check your email to activate your account.",
                    Collections.singletonList(userDto)
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "USER_REGISTRATION_FAILED",
                    "Registration could not be completed. Please try again!",
                    HttpStatus.BAD_REQUEST
            );
        }
    }

    @Override
    public ApiResponseDTO resetPasswordAndRespond(String email, String newPassword) {
        try {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new ApiRequestException(
                            "USER_NOT_FOUND",
                            "User is not found!",
                            HttpStatus.BAD_REQUEST
                    ));

            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);

            emailService.clearCode(email);

            return apiResponseHelper.buildSuccess(
                    "PASSWORD_RESET_SUCCESS",
                    "Your password has been successfully reset.",
                    Collections.emptyList() // null yerine boş liste
            );

        } catch (ApiRequestException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ApiRequestException(
                    "RESET_PASSWORD_ERROR",
                    "An unexpected error occurred while resetting the password.",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
