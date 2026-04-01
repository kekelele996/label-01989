package com.techblog.config;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AdminPermissionAspect {

    @Before("@annotation(com.techblog.config.RequiresAdmin) || @within(com.techblog.config.RequiresAdmin)")
    public void checkAdminPermission() {
        SecurityUtils.checkAdmin();
    }
}
