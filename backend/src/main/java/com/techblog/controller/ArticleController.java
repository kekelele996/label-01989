package com.techblog.controller;

import com.techblog.common.UserContext;
import com.techblog.config.OpLog;
import com.techblog.dto.ArticleRequest;
import com.techblog.dto.R;
import com.techblog.service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/article")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @GetMapping("/list")
    public R<?> list(@RequestParam(defaultValue = "1") int page,
                     @RequestParam(defaultValue = "10") int size,
                     @RequestParam(required = false) Long categoryId,
                     @RequestParam(required = false) String keyword,
                     @RequestParam(required = false) Integer status,
                     @RequestParam(required = false) Long authorId) {
        return R.ok(articleService.list(page, size, categoryId, keyword, status, authorId));
    }

    @GetMapping("/{id}")
    public R<?> getById(@PathVariable Long id) {
        return R.ok(articleService.getById(id));
    }

    @OpLog("创建文章")
    @PostMapping
    public R<?> create(@Valid @RequestBody ArticleRequest req) {
        return R.ok(articleService.create(req, UserContext.getUserId()));
    }

    @OpLog("更新文章")
    @PutMapping("/{id}")
    public R<?> update(@PathVariable Long id, @Valid @RequestBody ArticleRequest req) {
        return R.ok(articleService.update(id, req, UserContext.getUserId(), UserContext.getRole()));
    }

    @OpLog("删除文章")
    @DeleteMapping("/{id}")
    public R<?> delete(@PathVariable Long id) {
        articleService.delete(id, UserContext.getUserId(), UserContext.getRole());
        return R.ok();
    }
}
