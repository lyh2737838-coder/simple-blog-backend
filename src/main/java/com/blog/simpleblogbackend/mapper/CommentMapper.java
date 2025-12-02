package com.blog.simpleblogbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.blog.simpleblogbackend.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface CommentMapper extends BaseMapper<Comment> {
    // 自定义查询：根据文章ID查询所有评论
    List<Comment> selectByArticleId(@Param("articleId") Integer articleId);
}