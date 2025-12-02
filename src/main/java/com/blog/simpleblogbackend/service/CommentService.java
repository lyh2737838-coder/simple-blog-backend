package com.blog.simpleblogbackend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.simpleblogbackend.entity.Comment;
import java.util.List;

public interface CommentService extends IService<Comment> {
    // 根据文章ID查询评论
    List<Comment> getByArticleId(Integer articleId);
    
    // 添加评论（自动填充时间和校验）
    boolean addComment(Comment comment);
    
    // 删除评论（校验权限）
    boolean deleteComment(Integer id, Integer userId);
}