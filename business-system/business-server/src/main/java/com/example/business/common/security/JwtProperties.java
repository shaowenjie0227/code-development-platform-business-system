package com.example.business.common.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "business.jwt")
public class JwtProperties {

    private String secret = "BusinessSystemSecretKeyAtLeast32Bytes!";
    private Long expireSeconds = 7200L;
    private String issuer = "business-server";
}
