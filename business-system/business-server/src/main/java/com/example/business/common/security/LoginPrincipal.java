package com.example.business.common.security;

import lombok.Data;

import java.io.Serializable;

@Data
public class LoginPrincipal implements Serializable {

    private Long id;
    private String username;
    private String realName;
    private String loginType;
    private Long loginTime;
}
