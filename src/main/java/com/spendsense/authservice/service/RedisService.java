package com.spendsense.authservice.service;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {
	 @Autowired
	    private StringRedisTemplate redisTemplate;

	    public void saveOtp(String key, String otp) {
	        redisTemplate.opsForValue().set(key, otp, Duration.ofMinutes(5)); // store OTP
	    }

	    public String getOtp(String key) {
	        return redisTemplate.opsForValue().get(key); // retrieve OTP
	    }
}
