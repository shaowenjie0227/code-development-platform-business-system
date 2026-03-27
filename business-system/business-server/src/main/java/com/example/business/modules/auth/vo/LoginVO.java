package com.example.business.modules.auth.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginVO {

    private String token;
    private String tokenType;
    private Long expireSeconds;
    private Long id;
    private String username;
    private String realName;
    private String loginType;
}
