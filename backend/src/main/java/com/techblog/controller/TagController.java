package com.techblog.controller;

import com.techblog.config.OpLog;
import com.techblog.config.RequireAdmin;
import com.techblog.dto.R;
import com.techblog.entity.BlogTag;
import com.techblog.service.TagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tag")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @GetMapping("/list")
    public R<?> list() {
        return R.ok(tagService.list());
    }

    @RequireAdmin
    @OpLog("创建标签")
    @PostMapping
    public R<?> create(@Valid @RequestBody BlogTag tag) {
        return R.ok(tagService.create(tag));
    }

    @RequireAdmin
    @OpLog("删除标签")
    @DeleteMapping("/{id}")
    public R<?> delete(@PathVariable Long id) {
        tagService.delete(id);
        return R.ok();
    }
}
