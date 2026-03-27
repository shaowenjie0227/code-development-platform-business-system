package com.example.business.common.security;

public final class LoginContext {

    private static final ThreadLocal<LoginPrincipal> HOLDER = new ThreadLocal<>();

    private LoginContext() {
    }

    public static void set(LoginPrincipal principal) {
        HOLDER.set(principal);
    }

    public static LoginPrincipal get() {
        return HOLDER.get();
    }

    public static Long getLoginId() {
        LoginPrincipal principal = HOLDER.get();
        return principal == null ? null : principal.getId();
    }

    public static String getLoginType() {
        LoginPrincipal principal = HOLDER.get();
        return principal == null ? null : principal.getLoginType();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
