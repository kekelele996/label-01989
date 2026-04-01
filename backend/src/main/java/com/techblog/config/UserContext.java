
package com.techblog.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class UserContext {

    public static Long getUserId() {
        HttpServletRequest request = getRequest();
        return (Long) request.getAttribute("userId");
    }

    public static Integer getRole() {
        HttpServletRequest request = getRequest();
        return (Integer) request.getAttribute("role");
    }

    public static boolean isAdmin() {
        return RoleConstant.isAdmin(getRole());
    }

    private static HttpServletRequest getRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            throw new BizException("无法获取当前请求上下文");
        }
        return attributes.getRequest();
    }
}
