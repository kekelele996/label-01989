package com.techblog.config;

public final class UserContext {

    public static final int ROLE_ADMIN = 1;

    private static final ThreadLocal<Long> USER_ID = new ThreadLocal<>();
    private static final ThreadLocal<Integer> ROLE = new ThreadLocal<>();

    private UserContext() {
    }

    public static void set(Long userId, Integer role) {
        USER_ID.set(userId);
        ROLE.set(role);
    }

    public static Long getUserId() {
        return USER_ID.get();
    }

    public static Integer getRole() {
        return ROLE.get();
    }

    public static boolean isAdmin() {
        Integer role = getRole();
        return role != null && role == ROLE_ADMIN;
    }

    public static void clear() {
        USER_ID.remove();
        ROLE.remove();
    }
}
