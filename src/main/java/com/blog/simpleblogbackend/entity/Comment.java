package com.blog.simpleblogbackend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("comments")
public class Comment {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer articleId;  // 外键：文章ID
    private Integer userId;     // 外键：评论者ID
    private String content;
    private LocalDateTime createdAt;
}