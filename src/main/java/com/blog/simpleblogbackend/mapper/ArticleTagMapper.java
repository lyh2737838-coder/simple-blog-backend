package com.blog.simpleblogbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.simpleblogbackend.entity.ArticleTag;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArticleTagMapper extends BaseMapper<ArticleTag> {
    // 查文章关联的所有标签ID
    @Select("SELECT tag_id FROM article_tag WHERE article_id = #{articleId}")
    List<Integer> selectTagIdsByArticleId(@Param("articleId") Integer articleId);

    // 查标签关联的所有文章ID
    @Select("SELECT article_id FROM article_tag WHERE tag_id = #{tagId}")
    List<Integer> selectArticleIdsByTagId(@Param("tagId") Integer tagId);

    // 校验是否已绑定
    @Select("SELECT COUNT(*) FROM article_tag WHERE article_id = #{articleId} AND tag_id = #{tagId}")
    int checkBindExists(@Param("articleId") Integer articleId, @Param("tagId") Integer tagId);

    // 按文章ID删除所有关联
    @Delete("DELETE FROM article_tag WHERE article_id = #{articleId}")
    void deleteByArticleId(@Param("articleId") Integer articleId);

    // 按标签ID删除所有关联
    @Delete("DELETE FROM article_tag WHERE tag_id = #{tagId}")
    void deleteByTagId(@Param("tagId") Integer tagId);
}