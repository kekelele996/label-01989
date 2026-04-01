package com.techblog.common;

public class RoleConstant {

    public static final int ROLE_USER = 0;

    public static final int ROLE_ADMIN = 1;

    public static boolean isAdmin(Integer role) {
        return Integer.valueOf(ROLE_ADMIN).equals(role);
    }

    private RoleConstant() {
    }
}
