package com.techblog.controller;

import com.techblog.config.OpLog;
import com.techblog.config.RequiresAdmin;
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

    @OpLog("创建标签")
    @RequiresAdmin
    @PostMapping
    public R<?> create(@Valid @RequestBody BlogTag tag) {
        return R.ok(tagService.create(tag));
    }

    @OpLog("删除标签")
    @RequiresAdmin
    @DeleteMapping("/{id}")
    public R<?> delete(@PathVariable Long id) {
        tagService.delete(id);
        return R.ok();
    }
}
