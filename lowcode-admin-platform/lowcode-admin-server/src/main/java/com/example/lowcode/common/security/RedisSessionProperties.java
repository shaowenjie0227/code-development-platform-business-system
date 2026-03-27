package com.example.lowcode.common.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "lowcode.session")
public class RedisSessionProperties {

    private String adminTokenKeyPrefix = "lowcode:admin:token:";
}
