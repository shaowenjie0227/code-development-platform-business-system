package com.example.business.modules.auth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.business.common.constant.CommonConstants;
import com.example.business.common.exception.BusinessException;
import com.example.business.common.result.ResultCode;
import com.example.business.common.security.JwtProperties;
import com.example.business.common.security.JwtTokenService;
import com.example.business.common.security.LoginContext;
import com.example.business.common.security.LoginPrincipal;
import com.example.business.common.security.RedisSessionService;
import com.example.business.modules.admin.entity.BizAdmin;
import com.example.business.modules.admin.mapper.BizAdminMapper;
import com.example.business.modules.auth.dto.LoginRequest;
import com.example.business.modules.auth.dto.UserRegisterRequest;
import com.example.business.modules.auth.service.AuthService;
import com.example.business.modules.auth.vo.LoginVO;
import com.example.business.modules.user.entity.BizUser;
import com.example.business.modules.user.mapper.BizUserMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {

    private static final String LOGIN_TYPE_USER = "USER";
    private static final String LOGIN_TYPE_ADMIN = "ADMIN";

    private final BizUserMapper bizUserMapper;
    private final BizAdminMapper bizAdminMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;
    private final RedisSessionService redisSessionService;
    private final JwtProperties jwtProperties;

    public AuthServiceImpl(BizUserMapper bizUserMapper,
                           BizAdminMapper bizAdminMapper,
                           PasswordEncoder passwordEncoder,
                           JwtTokenService jwtTokenService,
                           RedisSessionService redisSessionService,
                           JwtProperties jwtProperties) {
        this.bizUserMapper = bizUserMapper;
        this.bizAdminMapper = bizAdminMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
        this.redisSessionService = redisSessionService;
        this.jwtProperties = jwtProperties;
    }

    @Override
    public Long registerUser(UserRegisterRequest request) {
        BizUser exists = bizUserMapper.selectOne(new LambdaQueryWrapper<BizUser>()
                .eq(BizUser::getUsername, request.getUsername())
                .eq(BizUser::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (exists != null) {
            throw new BusinessException(ResultCode.REGISTER_ERROR, "用户名已存在");
        }
        LocalDateTime now = LocalDateTime.now();
        BizUser user = new BizUser();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setNickName(request.getNickName());
        user.setRealName(request.getRealName());
        user.setPhone(request.getPhone());
        user.setEmail(request.getEmail());
        user.setStatus(CommonConstants.STATUS_ENABLED);
        user.setRegisterTime(now);
        user.setCreateTime(now);
        user.setUpdateTime(now);
        user.setDeleted(CommonConstants.DELETED_NO);
        bizUserMapper.insert(user);
        return user.getId();
    }

    @Override
    public LoginVO userLogin(LoginRequest request) {
        BizUser user = bizUserMapper.selectOne(new LambdaQueryWrapper<BizUser>()
                .eq(BizUser::getUsername, request.getUsername())
                .eq(BizUser::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(ResultCode.LOGIN_ERROR);
        }
        if (!CommonConstants.STATUS_ENABLED.equals(user.getStatus())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "用户已被禁用");
        }
        updateUserLastLoginTime(user);
        return buildLoginVO(user.getId(), user.getUsername(), defaultRealName(user.getRealName(), user.getNickName()), LOGIN_TYPE_USER);
    }

    @Override
    public LoginVO adminLogin(LoginRequest request) {
        BizAdmin admin = bizAdminMapper.selectOne(new LambdaQueryWrapper<BizAdmin>()
                .eq(BizAdmin::getUsername, request.getUsername())
                .eq(BizAdmin::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (admin == null || !passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new BusinessException(ResultCode.LOGIN_ERROR);
        }
        if (!CommonConstants.STATUS_ENABLED.equals(admin.getStatus())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "管理员已被禁用");
        }
        updateAdminLastLoginTime(admin);
        return buildLoginVO(admin.getId(), admin.getUsername(), admin.getRealName(), LOGIN_TYPE_ADMIN);
    }

    @Override
    public void logout(String authorization) {
        if (StringUtils.isBlank(authorization) || !authorization.startsWith(CommonConstants.TOKEN_PREFIX)) {
            return;
        }
        String token = authorization.substring(CommonConstants.TOKEN_PREFIX.length());
        LoginPrincipal principal = LoginContext.get();
        if (principal == null) {
            return;
        }
        redisSessionService.removeSession(token, principal.getLoginType());
    }

    @Override
    public LoginPrincipal currentPrincipal() {
        LoginPrincipal principal = LoginContext.get();
        if (principal == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return principal;
    }

    private LoginVO buildLoginVO(Long id, String username, String realName, String loginType) {
        LoginPrincipal principal = new LoginPrincipal();
        principal.setId(id);
        principal.setUsername(username);
        principal.setRealName(realName);
        principal.setLoginType(loginType);
        principal.setLoginTime(System.currentTimeMillis());

        String token = jwtTokenService.createToken(principal);
        redisSessionService.saveSession(token, principal);
        return new LoginVO(token, CommonConstants.TOKEN_PREFIX.trim(), jwtProperties.getExpireSeconds(), id, username, realName, loginType);
    }

    private void updateUserLastLoginTime(BizUser user) {
        BizUser update = new BizUser();
        update.setId(user.getId());
        update.setLastLoginTime(LocalDateTime.now());
        update.setUpdateTime(LocalDateTime.now());
        bizUserMapper.updateById(update);
    }

    private void updateAdminLastLoginTime(BizAdmin admin) {
        BizAdmin update = new BizAdmin();
        update.setId(admin.getId());
        update.setLastLoginTime(LocalDateTime.now());
        update.setUpdateTime(LocalDateTime.now());
        bizAdminMapper.updateById(update);
    }

    private String defaultRealName(String realName, String nickName) {
        return StringUtils.isNotBlank(realName) ? realName : nickName;
    }
}
