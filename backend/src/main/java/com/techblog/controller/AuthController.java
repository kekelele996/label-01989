package com.techblog.controller;

import com.techblog.config.BizException;
import com.techblog.config.OpLog;
import com.techblog.config.RequireAdmin;
import com.techblog.config.UserContext;
import com.techblog.dto.LoginRequest;
import com.techblog.dto.R;
import com.techblog.dto.RegisterRequest;
import com.techblog.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public R<?> login(@Valid @RequestBody LoginRequest req) {
        return R.ok(authService.login(req));
    }

    @PostMapping("/register")
    public R<?> register(@Valid @RequestBody RegisterRequest req) {
        return R.ok(authService.register(req));
    }

    @GetMapping("/me")
    public R<?> me() {
        Long userId = UserContext.getUserId();
        return R.ok(authService.getMe(userId));
    }

    @RequireAdmin
    @GetMapping("/users")
    public R<?> listUsers(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "20") int size) {
        return R.ok(authService.listUsers(page, size));
    }

    @RequireAdmin
    @OpLog("更新用户角色")
    @PutMapping("/users/{id}/role")
    public R<?> updateRole(@PathVariable Long id, @RequestBody java.util.Map<String, Integer> body) {
        authService.updateRole(id, body.get("role"));
        return R.ok();
    }

    @RequireAdmin
    @OpLog("禁用/启用用户")
    @PutMapping("/users/{id}/status")
    public R<?> updateStatus(@PathVariable Long id, @RequestBody java.util.Map<String, Integer> body) {
        authService.updateStatus(id, body.get("status"));
        return R.ok();
    }

    @RequireAdmin
    @OpLog("删除用户")
    @DeleteMapping("/users/{id}")
    public R<?> deleteUser(@PathVariable Long id) {
        Long currentUserId = UserContext.getUserId();
        if (id.equals(currentUserId)) throw new BizException("不能删除自己");
        authService.deleteUser(id);
        return R.ok();
    }

    @RequireAdmin
    @OpLog("编辑用户信息")
    @PutMapping("/users/{id}")
    public R<?> updateUser(@PathVariable Long id, @RequestBody java.util.Map<String, String> body) {
        authService.updateUser(id, body.get("nickname"), body.get("email"));
        return R.ok();
    }
}
