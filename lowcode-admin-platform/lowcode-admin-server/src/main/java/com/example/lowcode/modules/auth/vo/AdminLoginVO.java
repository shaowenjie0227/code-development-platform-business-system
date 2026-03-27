package com.example.lowcode.modules.auth.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AdminLoginVO {

    private String token;
    private String tokenType;
    private Long expireSeconds;
    private Long adminId;
    private String username;
    private String realName;
}
