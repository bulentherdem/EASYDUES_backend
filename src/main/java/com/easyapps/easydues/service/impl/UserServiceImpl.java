package com.easyapps.easydues.service.impl;

import java.time.Instant;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.easyapps.easydues.exception.ApiRequestException;
import com.easyapps.easydues.logging.ErrorLogger;
import com.easyapps.easydues.logging.enums.ErrorType;
import com.easyapps.easydues.model.User;
import com.easyapps.easydues.model.enums.RecordStatus;
import com.easyapps.easydues.repository.UserRepository;
import com.easyapps.easydues.service.UserService;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
@RequiredArgsConstructor
public class UserServiceImpl   implements UserService {

	private final UserRepository userRepository;
	
	
	private static final Logger logger = LoggerFactory.getLogger(AuthenticationServiceImpl.class);
	
	
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ErrorLogger errorLogger;    
    
    public void updateLastLogin(User user) {
        user.setLastLoginAt(Instant.now()); // UTC zaman
        userRepository.save(user);
    }    
    
   

    @Override
    @Transactional
    public User saveUser(User newUser) {
        try {
            // 1. Email kontrolü
            if (userRepository.findByEmail(newUser.getEmail()).isPresent()) {
                throw new ApiRequestException(
                    "EMAIL_ALREADY_REGISTERED",
                    "This email address is already registered. Please use a different email or log in.",
                    HttpStatus.BAD_REQUEST
                );
            }

            // 2. UserType kontrolü
            if (newUser.getUserType() == null) {
                throw new ApiRequestException(
                    "USER_TYPE_REQUIRED",
                    "You must choose a user type to continue with the registration.",
                    HttpStatus.BAD_REQUEST
                );
            }

            // 3. Kullanıcı bilgilerini hazırlama
            newUser.setRecStatusCode(RecordStatus.PENDING.getCode());
            newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));

            // 4. DB’ye kaydet
            User savedUser = userRepository.save(newUser);

            logger.info("User registered successfully: userId={}", savedUser.getId());

            return savedUser;

        } catch (ApiRequestException ex) {
            // Özel hatalar direkt fırlatılır
            errorLogger.log(ErrorType.VALIDATION, "UserService::saveUser", "ApiRequestException during user registration", ex);
            throw ex;
        } catch (Exception ex) {
            // Diğer beklenmedik hatalar ApiRequestException formatında fırlatılır
            errorLogger.log(ErrorType.UNKNOWN, "UserService::saveUser", "Unexpected error during user registration", ex);
            throw new ApiRequestException(
                "USER_REGISTRATION_UNEXPECTED_ERROR",
                "Unable to complete the request at this time. Please try again later",
                HttpStatus.BAD_REQUEST
            );
        }
    }


	@Override
	public Optional<User>  findByEmail(String email) {
		 return userRepository.findByEmail(email);
	}

	
	@Override
	@Transactional
	public boolean activateUserByToken(String token) {
	    try {
	        User user = userRepository.findByActivationToken(token)
	                .orElseThrow(() -> new ApiRequestException(
	                        "INVALID_ACTIVATION_TOKEN",
	                        "The activation link is invalid or has expired.",
	                        HttpStatus.BAD_REQUEST
	                ));

	        user.setRecStatusCode(RecordStatus.ACTIVE.getCode());
	        user.setActivationToken(null);
	        userRepository.save(user);

	        logger.info("User activated successfully: userId={}", user.getId());
	        return true;

	    } catch (ApiRequestException ex) {
	        errorLogger.log(ErrorType.VALIDATION, "UserService::activateUserByToken",
	                "Activation failed due to invalid token", ex);
	        return false;

	    } catch (Exception ex) {
	        errorLogger.log(ErrorType.UNKNOWN, "UserService::activateUserByToken",
	                "Unexpected error during user activation", ex);

	        return false;
	    }
	}


	
	
}
