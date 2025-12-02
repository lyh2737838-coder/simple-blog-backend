package com.blog.simpleblogbackend.service.serviceimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.simpleblogbackend.entity.ArticleTag;
import com.blog.simpleblogbackend.mapper.ArticleMapper; // 新增导入
import com.blog.simpleblogbackend.mapper.ArticleTagMapper;
import com.blog.simpleblogbackend.service.ArticleTagService;
import com.blog.simpleblogbackend.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleTagServiceImpl extends ServiceImpl<ArticleTagMapper, ArticleTag> implements ArticleTagService {

    private final ArticleTagMapper articleTagMapper;
    // 移除 ArticleService 依赖，替换为 ArticleMapper
    private final ArticleMapper articleMapper;
    private final TagService tagService;

    @Override
    public boolean bindTag(Integer articleId, Integer tagId) {
        // 改动：用 articleMapper.selectById 替代 articleService.getById
        if (articleMapper.selectById(articleId) == null || tagService.getById(tagId) == null || isBindExists(articleId, tagId)) {
            return false;
        }
        ArticleTag articleTag = new ArticleTag();
        articleTag.setArticleId(articleId);
        articleTag.setTagId(tagId);
        return save(articleTag);
    }

    @Override
    @Transactional
    public boolean batchBindTags(Integer articleId, List<Integer> tagIds) {
        // 改动：用 articleMapper.selectById 替代 articleService.getById
        if (articleMapper.selectById(articleId) == null || tagIds == null || tagIds.isEmpty()) {
            return false;
        }
        for (Integer tagId : tagIds) {
            if (tagService.getById(tagId) != null && !isBindExists(articleId, tagId)) {
                ArticleTag articleTag = new ArticleTag();
                articleTag.setArticleId(articleId);
                articleTag.setTagId(tagId);
                save(articleTag);
            }
        }
        return true;
    }

    @Override
    public List<Integer> getTagIdsByArticleId(Integer articleId) {
        return articleTagMapper.selectTagIdsByArticleId(articleId);
    }

    @Override
    public List<Integer> getArticleIdsByTagId(Integer tagId) {
        return articleTagMapper.selectArticleIdsByTagId(tagId);
    }

    @Override
    public boolean unbindTag(Integer articleId, Integer tagId) {
        if (!isBindExists(articleId, tagId)) {
            return false;
        }
        LambdaQueryWrapper<ArticleTag> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ArticleTag::getArticleId, articleId).eq(ArticleTag::getTagId, tagId);
        return remove(wrapper);
    }

    @Override
    @Transactional
    public boolean batchUnbindTags(Integer articleId, List<Integer> tagIds) {
        // 改动：用 articleMapper.selectById 替代 articleService.getById
        if (articleMapper.selectById(articleId) == null || tagIds == null || tagIds.isEmpty()) {
            return false;
        }
        LambdaQueryWrapper<ArticleTag> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ArticleTag::getArticleId, articleId).in(ArticleTag::getTagId, tagIds);
        return remove(wrapper);
    }

    @Override
    @Transactional
    public void deleteByArticleId(Integer articleId) {
        articleTagMapper.deleteByArticleId(articleId);
    }

    @Override
    @Transactional
    public void deleteByTagId(Integer tagId) {
        articleTagMapper.deleteByTagId(tagId);
    }

    @Override
    public boolean isBindExists(Integer articleId, Integer tagId) {
        return articleTagMapper.checkBindExists(articleId, tagId) > 0;
    }
}