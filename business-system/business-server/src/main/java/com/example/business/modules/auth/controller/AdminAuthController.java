package com.example.business.modules.auth.controller;

import com.example.business.common.result.Result;
import com.example.business.common.security.LoginPrincipal;
import com.example.business.modules.auth.dto.LoginRequest;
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
@RequestMapping("/auth/admin")
public class AdminAuthController {

    private final AuthService authService;

    public AdminAuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginRequest request) {
        return Result.success(authService.adminLogin(request));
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
