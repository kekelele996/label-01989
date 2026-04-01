package com.techblog.controller;

import com.techblog.common.RequireAdmin;
import com.techblog.common.UserContext;
import com.techblog.config.OpLog;
import com.techblog.dto.LoginRequest;
import com.techblog.dto.R;
import com.techblog.dto.RegisterRequest;
import com.techblog.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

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
        return R.ok(authService.getMe(UserContext.getUserId()));
    }

    // ========== Admin: User Management ==========

    @GetMapping("/users")
    @RequireAdmin
    public R<?> listUsers(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "20") int size) {
        return R.ok(authService.listUsers(page, size));
    }

    @OpLog("更新用户角色")
    @PutMapping("/users/{id}/role")
    @RequireAdmin
    public R<?> updateRole(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        authService.updateRole(id, body.get("role"));
        return R.ok();
    }

    @OpLog("禁用/启用用户")
    @PutMapping("/users/{id}/status")
    @RequireAdmin
    public R<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        authService.updateStatus(id, body.get("status"));
        return R.ok();
    }

    @OpLog("删除用户")
    @DeleteMapping("/users/{id}")
    @RequireAdmin
    public R<?> deleteUser(@PathVariable Long id) {
        if (id.equals(UserContext.getUserId())) throw new com.techblog.config.BizException("不能删除自己");
        authService.deleteUser(id);
        return R.ok();
    }

    @OpLog("编辑用户信息")
    @PutMapping("/users/{id}")
    @RequireAdmin
    public R<?> updateUser(@PathVariable Long id, @RequestBody Map<String, String> body) {
        authService.updateUser(id, body.get("nickname"), body.get("email"));
        return R.ok();
    }
}
