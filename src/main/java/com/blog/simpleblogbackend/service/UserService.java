package com.blog.simpleblogbackend.service;

import com.blog.simpleblogbackend.entity.User;

import java.util.List;

public interface UserService {
    // 新增用户（注册）
    boolean save(User user);

    // 根据ID查询用户
    User getById(Integer id);

    // 查询所有用户
    List<User> listAll();

    // 根据用户名查询用户
    User getByUsername(String username);

    // 用户登录（验证用户名和密码）
    boolean login(String username, String password);
}