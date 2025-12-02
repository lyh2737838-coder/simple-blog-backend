package com.blog.simpleblogbackend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("articles")
public class Article {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String title;
    private Integer userId;  // 外键：作者ID（对应users表id）
    private Integer categoryId;  // 外键：分类ID（对应categories表id）
    private String cover;
    private String content;
    private String status;  // 状态：draft/published
    private Integer viewCount = 0;
    private Integer commentCount = 0;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}