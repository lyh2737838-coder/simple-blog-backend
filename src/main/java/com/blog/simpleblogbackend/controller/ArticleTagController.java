package com.blog.simpleblogbackend.controller;

import com.blog.simpleblogbackend.service.ArticleTagService;
import com.blog.simpleblogbackend.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/article-tags")
@RequiredArgsConstructor
public class ArticleTagController {

    private final ArticleTagService articleTagService;
    private final TagService tagService;

    @PostMapping("/bind")
    public ResponseEntity<String> bindTag(@RequestBody Map<String, Integer> params) {
        Integer articleId = params.get("articleId");
        Integer tagId = params.get("tagId");
        if (articleId == null || tagId == null) {
            return ResponseEntity.badRequest().body("文章ID和标签ID不能为空");
        }
        boolean success = articleTagService.bindTag(articleId, tagId);
        return success ? ResponseEntity.ok("绑定成功") : ResponseEntity.badRequest().body("绑定失败（已绑定或资源不存在）");
    }

    @PostMapping("/batch-bind")
    public ResponseEntity<String> batchBindTags(@RequestBody Map<String, Object> params) {
        Integer articleId = (Integer) params.get("articleId");
        List<Integer> tagIds = (List<Integer>) params.get("tagIds");
        if (articleId == null || tagIds == null || tagIds.isEmpty()) {
            return ResponseEntity.badRequest().body("文章ID和标签ID列表不能为空");
        }
        boolean success = articleTagService.batchBindTags(articleId, tagIds);
        return success ? ResponseEntity.ok("批量绑定成功") : ResponseEntity.badRequest().body("批量绑定失败");
    }

    @DeleteMapping("/unbind")
    public ResponseEntity<String> unbindTag(@RequestBody Map<String, Integer> params) {
        Integer articleId = params.get("articleId");
        Integer tagId = params.get("tagId");
        // 校验参数是否为空
        if (articleId == null || tagId == null) {
            return ResponseEntity.badRequest().body("文章ID和标签ID不能为空");
        }
        boolean success = articleTagService.unbindTag(articleId, tagId);
        return success ? ResponseEntity.ok("解除成功") : ResponseEntity.badRequest().body("解除失败（未绑定）");
    }

    @GetMapping("/article/{articleId}")
    public ResponseEntity<List<Integer>> getTagIdsByArticleId(@PathVariable Integer articleId) {
        return ResponseEntity.ok(articleTagService.getTagIdsByArticleId(articleId));
    }

    @GetMapping("/article/{articleId}/names")
    public ResponseEntity<List<String>> getTagNamesByArticleId(@PathVariable Integer articleId) {
        List<Integer> tagIds = articleTagService.getTagIdsByArticleId(articleId);
        return ResponseEntity.ok(tagService.getNamesByIds(tagIds));
    }

    @GetMapping("/tag/{tagId}")
    public ResponseEntity<List<Integer>> getArticleIdsByTagId(@PathVariable Integer tagId) {
        return ResponseEntity.ok(articleTagService.getArticleIdsByTagId(tagId));
    }
}