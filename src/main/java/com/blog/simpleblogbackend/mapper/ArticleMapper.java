package com.blog.simpleblogbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.blog.simpleblogbackend.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
    // 自定义查询：根据作者ID查询文章
    @Select("SELECT * FROM articles ORDER BY created_at DESC")
    List<Article> selectAllArticles();

    // 根据ID查询文章
    @Select("SELECT * FROM articles WHERE id = #{id}")
    Article selectArticleById(Integer id);
}