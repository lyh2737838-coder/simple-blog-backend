package com.blog.simpleblogbackend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data  // Lombok：自动生成getter/setter/toString
@TableName("users")  // MyBatis-Plus：指定对应数据库表名（表名users）
public class User {
    @TableId(type = IdType.AUTO)  // 主键自增（和数据库一致）
    private Integer id;

    private String username;  // 对应表中username字段（驼峰自动匹配）
    private String email;
    private String password;
    private String nickname;
    private String avatar;
    private Integer status = 1;  // 默认正常状态

    // 数据库字段是created_at，驼峰转换为createdAt
    private LocalDateTime createdAt;
}