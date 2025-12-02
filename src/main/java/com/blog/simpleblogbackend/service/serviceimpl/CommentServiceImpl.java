package com.blog.simpleblogbackend.service.serviceimpl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.simpleblogbackend.entity.Comment;
import com.blog.simpleblogbackend.mapper.CommentMapper;
import com.blog.simpleblogbackend.service.CommentService;
import com.blog.simpleblogbackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    private final CommentMapper commentMapper;
    private final UserService userService;

    @Override
    public List<Comment> getByArticleId(Integer articleId) {
        return commentMapper.selectByArticleId(articleId);
    }

    @Override
    @Transactional
    public boolean addComment(Comment comment) {
        // 校验必填字段
        if (comment.getArticleId() == null || comment.getUserId() == null 
                || comment.getContent() == null || comment.getContent().trim().isEmpty()) {
            return false;
        }
        
        // 校验用户是否存在
        if (userService.getById(comment.getUserId()) == null) {
            return false;
        }
        
        // 自动填充创建时间
        comment.setCreatedAt(LocalDateTime.now());
        return save(comment);
    }

    @Override
    @Transactional
    public boolean deleteComment(Integer id, Integer userId) {
        Comment comment = getById(id);
        if (comment == null || !comment.getUserId().equals(userId)) {
            return false;
        }
        return removeById(id);
    }
}