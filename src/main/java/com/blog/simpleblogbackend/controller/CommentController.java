package com.blog.simpleblogbackend.controller;

import com.blog.simpleblogbackend.entity.Comment;
import com.blog.simpleblogbackend.service.CommentService;
import com.blog.simpleblogbackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final UserService userService;

    // 根据文章ID查询评论
    @GetMapping("/article/{articleId}")
    public ResponseEntity<List<Comment>> getByArticleId(@PathVariable Integer articleId) {
        return ResponseEntity.ok(commentService.getByArticleId(articleId));
    }

    // 添加评论
    @PostMapping
    public ResponseEntity<String> addComment(@RequestBody Comment comment) {
        // 补充参数校验
        if (comment.getArticleId() == null) {
            return ResponseEntity.badRequest().body("文章ID不能为空");
        }
        if (comment.getUserId() == null) {
            return ResponseEntity.badRequest().body("用户ID不能为空");
        }
        if (comment.getContent() == null || comment.getContent().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("评论内容不能为空");
        }
        // 校验用户是否存在
        if (userService.getById(comment.getUserId()) == null) {
            return ResponseEntity.badRequest().body("用户不存在");
        }
        // 执行添加操作
        boolean success = commentService.addComment(comment);
        return success ? ResponseEntity.ok("评论成功") : ResponseEntity.badRequest().body("评论失败（系统错误）");
    }
    // 删除评论
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteComment(
            @PathVariable Integer id,
            @RequestParam Integer userId) {
        boolean success = commentService.deleteComment(id, userId);
        return success ? ResponseEntity.ok("删除成功") : ResponseEntity.badRequest().body("删除失败（无权限或评论不存在）");
    }
}