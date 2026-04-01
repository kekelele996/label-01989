package com.techblog.common;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class UserContext {

    private static final String USER_ID_ATTR = "userId";

    private static final String ROLE_ATTR = "role";

    public static Long getUserId() {
        HttpServletRequest request = getRequest();
        return (Long) request.getAttribute(USER_ID_ATTR);
    }

    public static Integer getRole() {
        HttpServletRequest request = getRequest();
        return (Integer) request.getAttribute(ROLE_ATTR);
    }

    public static boolean isAdmin() {
        return RoleConstant.isAdmin(getRole());
    }

    private static HttpServletRequest getRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            throw new IllegalStateException("当前不在请求上下文环境中");
        }
        return attributes.getRequest();
    }

    private UserContext() {
    }
}
