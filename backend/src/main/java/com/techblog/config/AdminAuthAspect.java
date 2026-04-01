
package com.techblog.config;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class AdminAuthAspect {

    @Before("@annotation(com.techblog.config.RequireAdmin)")
    public void checkAdmin() {
        if (!UserContext.isAdmin()) {
            throw new BizException(403, "仅管理员可操作");
        }
    }
}
