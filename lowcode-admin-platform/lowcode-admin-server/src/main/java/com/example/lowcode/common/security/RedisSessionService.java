package com.example.lowcode.common.security;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.lowcode.common.exception.BusinessException;
import com.example.lowcode.common.result.ResultCode;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RedisSessionService {

    private final StringRedisTemplate stringRedisTemplate;
    private final ObjectMapper objectMapper;
    private final RedisSessionProperties redisSessionProperties;
    private final JwtProperties jwtProperties;

    public RedisSessionService(StringRedisTemplate stringRedisTemplate,
                               ObjectMapper objectMapper,
                               RedisSessionProperties redisSessionProperties,
                               JwtProperties jwtProperties) {
        this.stringRedisTemplate = stringRedisTemplate;
        this.objectMapper = objectMapper;
        this.redisSessionProperties = redisSessionProperties;
        this.jwtProperties = jwtProperties;
    }

    public void saveAdminSession(String token, LoginAdmin loginAdmin) {
        try {
            stringRedisTemplate.opsForValue().set(
                    buildAdminTokenKey(token),
                    objectMapper.writeValueAsString(loginAdmin),
                    Duration.ofSeconds(jwtProperties.getExpireSeconds()));
        } catch (JsonProcessingException ex) {
            throw new BusinessException(ResultCode.SYSTEM_ERROR, "会话序列化失败");
        }
    }

    public LoginAdmin getAdminSession(String token) {
        String json = stringRedisTemplate.opsForValue().get(buildAdminTokenKey(token));
        if (json == null) {
            return null;
        }
        try {
            return objectMapper.readValue(json, LoginAdmin.class);
        } catch (JsonProcessingException ex) {
            throw new BusinessException(ResultCode.SYSTEM_ERROR, "会话反序列化失败");
        }
    }

    public void refreshAdminSession(String token, LoginAdmin loginAdmin) {
        saveAdminSession(token, loginAdmin);
    }

    public void removeAdminSession(String token) {
        stringRedisTemplate.delete(buildAdminTokenKey(token));
    }

    private String buildAdminTokenKey(String token) {
        return redisSessionProperties.getAdminTokenKeyPrefix() + token;
    }
}
