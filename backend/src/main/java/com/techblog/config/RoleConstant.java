
package com.techblog.config;

public class RoleConstant {
    public static final int ADMIN = 1;
    public static final int USER = 0;

    public static boolean isAdmin(Integer role) {
        return role != null && role == ADMIN;
    }
}
