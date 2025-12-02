package com.blog.simpleblogbackend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  // 标识为REST接口，返回JSON
public class TestController {

    // GET请求，路径：/test
    @GetMapping("/test")
    public String test() {
        return "MyBatis+YML版博客后端启动成功！";
    }
}