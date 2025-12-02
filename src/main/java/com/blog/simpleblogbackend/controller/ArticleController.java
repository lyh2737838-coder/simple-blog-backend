package com.blog.simpleblogbackend.controller;

import com.blog.simpleblogbackend.entity.Article;
import com.blog.simpleblogbackend.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @GetMapping
    public ResponseEntity<List<Article>> getAll() {
        return ResponseEntity.ok(articleService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Article> getById(@PathVariable Integer id) {
        Article article = articleService.getById(id);
        return article != null ? ResponseEntity.ok(article) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<String> add(@RequestBody Article article) {
        boolean success = articleService.add(article);
        return success ? ResponseEntity.ok("文章添加成功") : ResponseEntity.badRequest().body("添加失败（必填字段为空或用户不存在）");
    }

    @PutMapping
    public ResponseEntity<String> update(@RequestBody Article article) {
        boolean success = articleService.update(article);
        return success ? ResponseEntity.ok("文章修改成功") : ResponseEntity.badRequest().body("修改失败（文章不存在或用户无效）");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        boolean success = articleService.delete(id);
        return success ? ResponseEntity.ok("文章删除成功") : ResponseEntity.badRequest().body("删除失败（文章不存在）");
    }
}