package com.example.lowcode.common.security;

public final class LoginUserContext {

    private static final ThreadLocal<LoginAdmin> HOLDER = new ThreadLocal<>();

    private LoginUserContext() {
    }

    public static void set(LoginAdmin loginAdmin) {
        HOLDER.set(loginAdmin);
    }

    public static LoginAdmin get() {
        return HOLDER.get();
    }

    public static Long getAdminId() {
        LoginAdmin loginAdmin = HOLDER.get();
        return loginAdmin == null ? null : loginAdmin.getAdminId();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
