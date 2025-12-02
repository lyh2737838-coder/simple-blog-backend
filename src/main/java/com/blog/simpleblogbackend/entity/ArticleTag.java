package com.blog.simpleblogbackend.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("article_tag")  // 中间表名
public class ArticleTag {
    private Integer articleId;  // 文章ID（联合主键之一）
    private Integer tagId;      // 标签ID（联合主键之一）
}