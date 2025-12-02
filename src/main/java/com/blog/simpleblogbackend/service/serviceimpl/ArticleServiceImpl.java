package com.blog.simpleblogbackend.service.serviceimpl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.simpleblogbackend.entity.Article;
import com.blog.simpleblogbackend.mapper.ArticleMapper;
import com.blog.simpleblogbackend.service.ArticleService;
import com.blog.simpleblogbackend.service.ArticleTagService;
import com.blog.simpleblogbackend.service.TagService;
import com.blog.simpleblogbackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    private final ArticleMapper articleMapper;
    private final UserService userService;
    private final ArticleTagService articleTagService;
    // 校验用户是否存在

    @Override
    public List<Article> getAll() {
        return articleMapper.selectAllArticles();
    }

    @Override
    @Transactional
    public Article getById(Integer id) {
        Article article = articleMapper.selectArticleById(id);
        return article;
    }

    @Override
    public List<Article> getByUserId(Integer userId) {
        // 若后续需实现按用户ID查询，可添加逻辑
        return null;
    }

    @Override
    @Transactional
    public boolean add(Article article) {
        // 校验：标题、内容、状态、用户ID不能为空，且用户存在
        if (article.getTitle() == null || article.getTitle().trim().isEmpty()
                || article.getContent() == null || article.getContent().trim().isEmpty()
                || article.getStatus() == null || article.getStatus().trim().isEmpty()
                || article.getUserId() == null || userService.getById(article.getUserId()) == null) {
            return false;
        }
        // 自动填充默认值和时间
        article.setViewCount(0);
        article.setCommentCount(0);
        article.setCreatedAt(LocalDateTime.now());
        article.setUpdatedAt(LocalDateTime.now());
        return articleMapper.insert(article) > 0;
    }

    @Override
    @Transactional
    public boolean update(Article article) {
        if (article.getId() == null || articleMapper.selectArticleById(article.getId()) == null) {
            return false;
        }
        // 若修改用户ID，校验新用户存在
        if (article.getUserId() != null && userService.getById(article.getUserId()) == null) {
            return false;
        }
        article.setUpdatedAt(LocalDateTime.now());
        return articleMapper.updateById(article) > 0;
    }

    @Override
    @Transactional
    public boolean delete(Integer id) {
        if (articleMapper.selectArticleById(id) == null) {
            return false;
        }
        articleTagService.deleteByTagId(id);
        return articleMapper.deleteById(id) > 0;
    }
}