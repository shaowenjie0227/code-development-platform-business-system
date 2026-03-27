package com.example.lowcode.modules.auth.controller;

import com.example.lowcode.common.result.Result;
import com.example.lowcode.common.security.LoginAdmin;
import com.example.lowcode.modules.auth.dto.AdminLoginRequest;
import com.example.lowcode.modules.auth.service.AuthService;
import com.example.lowcode.modules.auth.vo.AdminLoginVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Result<AdminLoginVO> login(@Valid @RequestBody AdminLoginRequest request) {
        return Result.success(authService.login(request));
    }

    @PostMapping("/logout")
    public Result<Void> logout(@RequestHeader(value = "Authorization", required = false) String authorization) {
        authService.logout(authorization);
        return Result.success();
    }

    @GetMapping("/me")
    public Result<LoginAdmin> currentUser() {
        return Result.success(authService.getCurrentLoginAdmin());
    }
}
