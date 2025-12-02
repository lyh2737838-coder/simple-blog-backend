package com.blog.simpleblogbackend.service;

import java.util.List;

public interface ArticleTagService {
    boolean bindTag(Integer articleId, Integer tagId);          // 单个绑定
    boolean batchBindTags(Integer articleId, List<Integer> tagIds); // 批量绑定
    List<Integer> getTagIdsByArticleId(Integer articleId);     // 文章→标签ID
    List<Integer> getArticleIdsByTagId(Integer tagId);         // 标签→文章ID
    boolean unbindTag(Integer articleId, Integer tagId);        // 单个解除
    boolean batchUnbindTags(Integer articleId, List<Integer> tagIds); // 批量解除
    void deleteByArticleId(Integer articleId);                 // 同步删除（文章）
    void deleteByTagId(Integer tagId);                         // 同步删除（标签）
    boolean isBindExists(Integer articleId, Integer tagId);    // 校验绑定
}