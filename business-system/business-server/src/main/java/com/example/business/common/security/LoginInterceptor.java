package com.example.business.common.security;

import com.example.business.common.constant.CommonConstants;
import com.example.business.common.exception.BusinessException;
import com.example.business.common.result.ResultCode;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    private final JwtTokenService jwtTokenService;
    private final RedisSessionService redisSessionService;

    public LoginInterceptor(JwtTokenService jwtTokenService, RedisSessionService redisSessionService) {
        this.jwtTokenService = jwtTokenService;
        this.redisSessionService = redisSessionService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String authorization = request.getHeader(CommonConstants.AUTHORIZATION_HEADER);
        if (StringUtils.isBlank(authorization) || !authorization.startsWith(CommonConstants.TOKEN_PREFIX)) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        String token = authorization.substring(CommonConstants.TOKEN_PREFIX.length());
        try {
            Claims claims = jwtTokenService.parseToken(token);
            String loginType = claims.get("loginType", String.class);
            LoginPrincipal principal = redisSessionService.getSession(token, loginType);
            if (principal == null) {
                throw new BusinessException(ResultCode.UNAUTHORIZED);
            }
            principal.setId(claims.get("id", Long.class));
            principal.setUsername(claims.get("username", String.class));
            principal.setLoginType(loginType);
            LoginContext.set(principal);
            redisSessionService.saveSession(token, principal);
            return true;
        } catch (JwtException ex) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        LoginContext.clear();
    }
}
