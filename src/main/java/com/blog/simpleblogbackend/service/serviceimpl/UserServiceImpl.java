package com.blog.simpleblogbackend.service.serviceimpl;

import com.blog.simpleblogbackend.entity.User;
import com.blog.simpleblogbackend.mapper.UserMapper;
import com.blog.simpleblogbackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service  // 标识为Spring服务，让Spring管理
@RequiredArgsConstructor  // Lombok：自动注入构造函数（替代@Autowired）
public class UserServiceImpl implements UserService {

    // 注入Mapper依赖（通过构造函数注入，更规范）
    @Autowired
    private UserMapper userMapper;

    @Override
    public boolean save(User user) {
        // 新增用户：调用Mapper的insert方法，返回影响行数（1=成功）
        return userMapper.insert(user) > 0;
    }

    @Override
    public User getById(Integer id) {
        // 根据ID查询：调用Mapper的selectById方法
        return userMapper.selectById(id);
    }

    @Override
    public List<User> listAll() {
        // 查询所有：调用Mapper的selectList方法（参数null=无条件）
        return userMapper.selectList(null);
    }


    @Override
    public User getByUsername(String username) {
        // 调用自定义的selectByUsername方法
        return userMapper.selectByUsername(username);
    }

    @Override
    public boolean login(String username, String password) {
        // 1. 根据用户名查询用户
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            return false;  // 用户名不存在
        }
        // 2. 验证密码（暂时明文对比，后续优化加密）
        return user.getPassword().equals(password);
    }
}