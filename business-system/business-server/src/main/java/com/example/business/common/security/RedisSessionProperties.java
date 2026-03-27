package com.example.business.common.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "business.session")
public class RedisSessionProperties {

    private String userTokenKeyPrefix = "business:user:token:";
    private String adminTokenKeyPrefix = "business:admin:token:";
}
