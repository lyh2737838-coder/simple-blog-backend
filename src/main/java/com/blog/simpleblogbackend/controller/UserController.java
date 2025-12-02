package com.blog.simpleblogbackend.controller;



import com.blog.simpleblogbackend.entity.User;
import com.blog.simpleblogbackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")  // 所有接口路径前缀：/users
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 1. 用户注册（POST请求，接收JSON数据）
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        boolean success = userService.save(user);
        if (success) {
            return new ResponseEntity<>("注册成功！", HttpStatus.CREATED);
        } else {
            return ResponseEntity.badRequest().body("注册失败！");
        }
    }
    @GetMapping("/getByUsername")
    public ResponseEntity<User> getByUsername(@RequestParam String username) {
        User user = userService.getByUsername(username);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    // 2. 用户登录（GET请求，接收URL参数）
    @GetMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam String username,  // URL参数：?username=xxx
            @RequestParam String password   // URL参数：&password=xxx
    ) {
        boolean success = userService.login(username, password);
        return success ? ResponseEntity.ok("登录成功！") : ResponseEntity.badRequest().body("用户名或密码错误！");
    }

    // 3. 根据ID查询用户（GET请求，路径参数）
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Integer id) {
        User user = userService.getById(id);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    // 4. 查询所有用户（GET请求）
    @GetMapping("/list")
    public ResponseEntity<List<User>> listAll() {
        List<User> userList = userService.listAll();
        return ResponseEntity.ok(userList);
    }
}