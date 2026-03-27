package com.example.business.modules.auth.controller;

import com.example.business.common.result.Result;
import com.example.business.common.security.LoginPrincipal;
import com.example.business.modules.auth.dto.LoginRequest;
import com.example.business.modules.auth.dto.UserRegisterRequest;
import com.example.business.modules.auth.service.AuthService;
import com.example.business.modules.auth.vo.LoginVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/auth/user")
public class UserAuthController {

    private final AuthService authService;

    public UserAuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public Result<Long> register(@Valid @RequestBody UserRegisterRequest request) {
        return Result.success(authService.registerUser(request));
    }

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginRequest request) {
        return Result.success(authService.userLogin(request));
    }

    @PostMapping("/logout")
    public Result<Void> logout(@RequestHeader(value = "Authorization", required = false) String authorization) {
        authService.logout(authorization);
        return Result.success();
    }

    @GetMapping("/me")
    public Result<LoginPrincipal> me() {
        return Result.success(authService.currentPrincipal());
    }
}
