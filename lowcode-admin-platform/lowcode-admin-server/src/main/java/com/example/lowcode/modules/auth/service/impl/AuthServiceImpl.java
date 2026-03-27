package com.example.lowcode.modules.auth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.lowcode.common.constant.CommonConstants;
import com.example.lowcode.common.exception.BusinessException;
import com.example.lowcode.common.result.ResultCode;
import com.example.lowcode.common.security.JwtProperties;
import com.example.lowcode.common.security.JwtTokenService;
import com.example.lowcode.common.security.LoginAdmin;
import com.example.lowcode.common.security.LoginUserContext;
import com.example.lowcode.common.security.RedisSessionService;
import com.example.lowcode.modules.auth.dto.AdminLoginRequest;
import com.example.lowcode.modules.auth.service.AuthService;
import com.example.lowcode.modules.auth.vo.AdminLoginVO;
import com.example.lowcode.modules.system.entity.SysAdmin;
import com.example.lowcode.modules.system.mapper.SysAdminMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final SysAdminMapper sysAdminMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;
    private final RedisSessionService redisSessionService;
    private final JwtProperties jwtProperties;

    public AuthServiceImpl(SysAdminMapper sysAdminMapper,
                           PasswordEncoder passwordEncoder,
                           JwtTokenService jwtTokenService,
                           RedisSessionService redisSessionService,
                           JwtProperties jwtProperties) {
        this.sysAdminMapper = sysAdminMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
        this.redisSessionService = redisSessionService;
        this.jwtProperties = jwtProperties;
    }

    @Override
    public AdminLoginVO login(AdminLoginRequest request) {
        SysAdmin admin = sysAdminMapper.selectOne(new LambdaQueryWrapper<SysAdmin>()
                .eq(SysAdmin::getUsername, request.getUsername())
                .eq(SysAdmin::getDeleted, CommonConstants.DELETED_NO));
        if (admin == null || !passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new BusinessException(ResultCode.LOGIN_ERROR);
        }
        if (!CommonConstants.STATUS_ENABLED.equals(admin.getStatus())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "账号已被禁用");
        }

        LoginAdmin loginAdmin = new LoginAdmin();
        loginAdmin.setAdminId(admin.getId());
        loginAdmin.setUsername(admin.getUsername());
        loginAdmin.setRealName(admin.getRealName());
        loginAdmin.setLoginTime(System.currentTimeMillis());

        String token = jwtTokenService.createToken(loginAdmin);
        redisSessionService.saveAdminSession(token, loginAdmin);
        return AdminLoginVO.builder()
                .token(token)
                .tokenType(CommonConstants.TOKEN_PREFIX.trim())
                .expireSeconds(jwtProperties.getExpireSeconds())
                .adminId(admin.getId())
                .username(admin.getUsername())
                .realName(admin.getRealName())
                .build();
    }

    @Override
    public void logout(String authorization) {
        if (StringUtils.isBlank(authorization) || !authorization.startsWith(CommonConstants.TOKEN_PREFIX)) {
            return;
        }
        String token = authorization.substring(CommonConstants.TOKEN_PREFIX.length());
        redisSessionService.removeAdminSession(token);
    }

    @Override
    public LoginAdmin getCurrentLoginAdmin() {
        LoginAdmin loginAdmin = LoginUserContext.get();
        if (loginAdmin == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return loginAdmin;
    }
}
