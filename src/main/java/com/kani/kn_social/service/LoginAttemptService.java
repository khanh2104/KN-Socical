package com.kani.kn_social.service;

import java.time.Duration;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoginAttemptService {
         private final StringRedisTemplate redis;

    private static final int MAX_ATTEMPT = 5;
    private static final Duration BLOCK_TIME = Duration.ofMinutes(15);
       private String getKey(String email, String ip) {
        return "login:attempt:" + email + ":" + ip;
    }

    public void loginFailed(String email, String ip) {
        String key = getKey(email, ip);

        Long attempts = redis.opsForValue().increment(key);

        if (attempts != null && attempts == 1) {
            redis.expire(key, BLOCK_TIME);
        }
    }

    public boolean isBlocked(String email, String ip) {
        String value = redis.opsForValue().get(getKey(email, ip));
        return value != null && Integer.parseInt(value) >= MAX_ATTEMPT;
    }

    public void loginSuccess(String email, String ip) {
        redis.delete(getKey(email, ip));
    }
}
