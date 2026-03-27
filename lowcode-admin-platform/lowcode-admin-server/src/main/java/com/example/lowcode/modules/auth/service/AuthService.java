package com.example.lowcode.modules.auth.service;

import com.example.lowcode.common.security.LoginAdmin;
import com.example.lowcode.modules.auth.dto.AdminLoginRequest;
import com.example.lowcode.modules.auth.vo.AdminLoginVO;

public interface AuthService {

    AdminLoginVO login(AdminLoginRequest request);

    void logout(String authorization);

    LoginAdmin getCurrentLoginAdmin();
}
