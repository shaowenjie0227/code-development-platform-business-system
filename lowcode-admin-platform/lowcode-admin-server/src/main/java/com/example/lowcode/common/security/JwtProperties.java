package com.example.lowcode.common.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "lowcode.jwt")
public class JwtProperties {

    private String secret = "ReplaceWithAtLeast32BytesSecretKey123";
    private Long expireSeconds = 7200L;
    private String issuer = "lowcode-admin-server";
}
