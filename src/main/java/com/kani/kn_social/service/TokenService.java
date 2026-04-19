package com.kani.kn_social.service;

import java.time.Duration;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class TokenService {
     private final StringRedisTemplate redis;

    private static final long REFRESH_EXPIRE = 7 * 24 * 60 * 60; // 7 days

    public void save(String refreshToken, String email) {

        String key = getKey(email);

        redis.opsForValue().set(key, refreshToken, Duration.ofSeconds(REFRESH_EXPIRE));
    }

    public String get(String email) {
        return redis.opsForValue().get(getKey(email));
    }

    public void delete(String email) {
        redis.delete(getKey(email));
    }

    private String getKey(String email) {
        return "auth:refresh:" + email;
    }
}
