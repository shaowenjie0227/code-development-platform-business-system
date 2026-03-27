package com.example.lowcode.common.security;

import lombok.Data;

import java.io.Serializable;

@Data
public class LoginAdmin implements Serializable {

    private Long adminId;
    private String username;
    private String realName;
    private Long loginTime;
}
