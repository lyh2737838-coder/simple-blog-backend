package com.blog.simpleblogbackend.controller;

import com.blog.simpleblogbackend.entity.Tag;
import com.blog.simpleblogbackend.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")  // 与你现有接口前缀风格一致（如 /users、/articles）
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    // 1. 查询所有标签（GET 请求，无需登录）
    @GetMapping
    public ResponseEntity<List<Tag>> getAllTags() {
        List<Tag> tags = tagService.getAllTags();
        return ResponseEntity.ok(tags); // 统一响应格式
    }

    // 2. 根据 ID 查询标签（GET 请求）
    @GetMapping("/{id}")
    public ResponseEntity<Tag> getTagById(@PathVariable Integer id) {
        Tag tag = tagService.getTagById(id);
        return tag != null ? ResponseEntity.ok(tag) : ResponseEntity.notFound().build();
    }

    // 3. 添加标签（POST 请求）
    @PostMapping
    public ResponseEntity<String> addTag(@RequestBody Tag tag) {
        // 简单参数校验（避免空名称）
        if (tag.getName() == null || tag.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("标签名称不能为空");
        }
        boolean success = tagService.addTag(tag);
        return success ? ResponseEntity.ok("标签添加成功") : ResponseEntity.badRequest().body("标签名称已存在");
    }

    // 4. 删除标签（DELETE 请求）
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTag(@PathVariable Integer id) {
        boolean success = tagService.deleteTag(id);
        return success ? ResponseEntity.ok("标签删除成功") : ResponseEntity.badRequest().body("标签不存在");
    }
}