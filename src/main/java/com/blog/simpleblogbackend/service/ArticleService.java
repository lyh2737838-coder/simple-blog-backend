package com.blog.simpleblogbackend.service;

import com.blog.simpleblogbackend.entity.Article;
import java.util.List;

public interface ArticleService {
    /**
     * 查询所有文章（按创建时间倒序）
     */
    List<Article> getAll();

    /**
     * 根据ID查询文章
     * @param id 文章ID
     * @return 文章实体（不存在则返回null）
     */
    Article getById(Integer id);

    /**
     * 根据用户ID查询文章（预留方法，当前返回null，后续可扩展）
     * @param userId 用户ID（作者ID）
     * @return 该用户发布的文章列表
     */
    List<Article> getByUserId(Integer userId);

    /**
     * 添加文章（自动填充默认值和时间）
     * @param article 文章实体（需包含title、content、status、userId等必填字段）
     * @return true-添加成功，false-添加失败
     */
    boolean add(Article article);

    /**
     * 修改文章（自动更新时间）
     * @param article 文章实体（需包含id，可选修改其他字段）
     * @return true-修改成功，false-修改失败（文章不存在或参数无效）
     */
    boolean update(Article article);

    /**
     * 根据ID删除文章
     * @param id 文章ID
     * @return true-删除成功，false-删除失败（文章不存在）
     */
    boolean delete(Integer id);
}