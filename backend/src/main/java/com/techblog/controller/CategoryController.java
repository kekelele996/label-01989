package com.techblog.controller;

import com.techblog.config.OpLog;
import com.techblog.config.RequiresAdmin;
import com.techblog.dto.R;
import com.techblog.entity.BlogCategory;
import com.techblog.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/list")
    public R<?> list() {
        return R.ok(categoryService.list());
    }

    @OpLog("创建分类")
    @RequiresAdmin
    @PostMapping
    public R<?> create(@Valid @RequestBody BlogCategory category) {
        return R.ok(categoryService.create(category));
    }

    @OpLog("更新分类")
    @RequiresAdmin
    @PutMapping("/{id}")
    public R<?> update(@PathVariable Long id, @Valid @RequestBody BlogCategory category) {
        return R.ok(categoryService.update(id, category));
    }

    @OpLog("删除分类")
    @RequiresAdmin
    @DeleteMapping("/{id}")
    public R<?> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return R.ok();
    }
}
