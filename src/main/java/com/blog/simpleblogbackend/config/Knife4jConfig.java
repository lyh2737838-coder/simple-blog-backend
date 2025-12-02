package com.blog.simpleblogbackend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("简单博客后端 API 文档") // 文档标题
                        .version("1.0") // 版本
                        .description("基于 Spring Boot + MyBatis-Plus 的博客后端接口调试文档") // 描述
                );
    }
}