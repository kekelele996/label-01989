package com.techblog.controller;

import com.techblog.config.OpLog;
import com.techblog.config.RequireAdmin;
import com.techblog.config.UserContext;
import com.techblog.dto.R;
import com.techblog.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/list")
    public R<?> list(@RequestParam(required = false) Long articleId,
                     @RequestParam(defaultValue = "1") int page,
                     @RequestParam(defaultValue = "20") int size) {
        boolean includeHidden = UserContext.isAdmin();
        return R.ok(commentService.list(articleId, page, size, includeHidden));
    }

    @OpLog("发表评论")
    @PostMapping
    public R<?> create(@RequestBody Map<String, Object> body) {
        Long articleId = Long.valueOf(body.get("articleId").toString());
        String content = (String) body.get("content");
        if (content == null || content.isBlank()) {
            return R.fail("评论内容不能为空");
        }
        Long userId = UserContext.getUserId();
        return R.ok(commentService.create(articleId, content, userId));
    }

    @OpLog("删除评论")
    @DeleteMapping("/{id}")
    public R<?> delete(@PathVariable Long id) {
        Long userId = UserContext.getUserId();
        Integer role = UserContext.getRole();
        commentService.delete(id, userId, role);
        return R.ok();
    }

    @RequireAdmin
    @OpLog("审核评论")
    @PutMapping("/{id}/status")
    public R<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        commentService.updateStatus(id, body.get("status"));
        return R.ok();
    }
}
