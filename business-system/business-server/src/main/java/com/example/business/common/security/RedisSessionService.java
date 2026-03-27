package com.example.business.common.security;

import com.example.business.common.exception.BusinessException;
import com.example.business.common.result.ResultCode;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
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

    public void saveSession(String token, LoginPrincipal principal) {
        try {
            String keyPrefix = "ADMIN".equals(principal.getLoginType())
                    ? redisSessionProperties.getAdminTokenKeyPrefix()
                    : redisSessionProperties.getUserTokenKeyPrefix();
            stringRedisTemplate.opsForValue().set(
                    keyPrefix + token,
                    objectMapper.writeValueAsString(principal),
                    Duration.ofSeconds(jwtProperties.getExpireSeconds()));
        } catch (JsonProcessingException ex) {
            throw new BusinessException(ResultCode.SYSTEM_ERROR, "会话序列化失败");
        }
    }

    public LoginPrincipal getSession(String token, String loginType) {
        String keyPrefix = "ADMIN".equals(loginType)
                ? redisSessionProperties.getAdminTokenKeyPrefix()
                : redisSessionProperties.getUserTokenKeyPrefix();
        String json = stringRedisTemplate.opsForValue().get(keyPrefix + token);
        if (json == null) {
            return null;
        }
        try {
            return objectMapper.readValue(json, LoginPrincipal.class);
        } catch (JsonProcessingException ex) {
            throw new BusinessException(ResultCode.SYSTEM_ERROR, "会话反序列化失败");
        }
    }

    public void removeSession(String token, String loginType) {
        String keyPrefix = "ADMIN".equals(loginType)
                ? redisSessionProperties.getAdminTokenKeyPrefix()
                : redisSessionProperties.getUserTokenKeyPrefix();
        stringRedisTemplate.delete(keyPrefix + token);
    }
}
