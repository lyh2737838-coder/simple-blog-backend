package com.blog.simpleblogbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.simpleblogbackend.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    // 基础CRUD（增删改查）已通过BaseMapper实现，无需手写

    // 自定义查询：根据用户名查询用户（MyBatis-Plus自动生成SQL）
    @Select("SELECT id, username,password, email, nickname, avatar, status, created_at AS createdAt FROM users WHERE username = #{username}")
    User selectByUsername(@Param("username") String username);

    // 自定义查询：根据邮箱查询用户
    User selectByEmail(@Param("email") String email);
}