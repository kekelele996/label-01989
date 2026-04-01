package com.techblog.config;

import static com.techblog.config.UserContext.ROLE_ADMIN;

public final class SecurityUtils {

    private SecurityUtils() {
    }

    public static void checkAdmin() {
        if (!isAdmin()) {
            throw new BizException(403, "仅管理员可操作");
        }
    }

    public static boolean isAdmin() {
        Integer role = UserContext.getRole();
        return role != null && role == ROLE_ADMIN;
    }

    public static void checkPermissionOrAdmin(Long ownerId) {
        Long currentUserId = UserContext.getUserId();
        if (!isAdmin() && !ownerId.equals(currentUserId)) {
            throw new BizException(403, "无权操作此资源");
        }
    }
}
