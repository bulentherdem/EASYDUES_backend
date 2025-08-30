package com.easyapps.easydues.service.impl;

import java.time.Duration;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.easyapps.easydues.service.RedisService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RedisServiceImpl implements RedisService {


    private final StringRedisTemplate redisTemplate;

    @Override
    public void saveCode(String email, String code) {
        try {
            redisTemplate.opsForValue().set(email, code, Duration.ofMinutes(5));
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new RuntimeException("Redis saveCode error: " + ex.getMessage());
        }
    }

    @Override
    public String getCode(String email) {
        try {
            return redisTemplate.opsForValue().get(email);
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new RuntimeException("Redis getCode error for email " + email + ": " + ex.getMessage());
        }
    }

    @Override
    public void deleteCode(String email) {
        try {
            redisTemplate.delete(email);
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new RuntimeException("Redis deleteCode error for email " + email + ": " + ex.getMessage());
        }
    }

    @Override
    public boolean validateCode(String email, String code) {
        try {
            String savedCode = getCode(email);
            return code != null && code.equals(savedCode);
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new RuntimeException("Redis validateCode error for email " + email + ": " + ex.getMessage());
        }
    }

	
}
