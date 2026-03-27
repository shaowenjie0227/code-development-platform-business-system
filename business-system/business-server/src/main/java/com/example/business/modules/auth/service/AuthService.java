package com.example.business.modules.auth.service;

import com.example.business.common.security.LoginPrincipal;
import com.example.business.modules.auth.dto.LoginRequest;
import com.example.business.modules.auth.dto.UserRegisterRequest;
import com.example.business.modules.auth.vo.LoginVO;

public interface AuthService {

    Long registerUser(UserRegisterRequest request);

    LoginVO userLogin(LoginRequest request);

    LoginVO adminLogin(LoginRequest request);

    void logout(String authorization);

    LoginPrincipal currentPrincipal();
}
