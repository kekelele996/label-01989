package com.techblog.config;

import com.techblog.common.RoleConstant;
import com.techblog.common.UserContext;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AdminAuthorizationAspect {

    @Pointcut("@annotation(com.techblog.common.RequireAdmin)")
    public void requireAdminMethod() {
    }

    @Pointcut("@within(com.techblog.common.RequireAdmin)")
    public void requireAdminClass() {
    }

    @Before("requireAdminMethod() || requireAdminClass()")
    public void checkAdminRole() {
        if (!RoleConstant.isAdmin(UserContext.getRole())) {
            throw new BizException(403, "仅管理员可操作");
        }
    }
}
