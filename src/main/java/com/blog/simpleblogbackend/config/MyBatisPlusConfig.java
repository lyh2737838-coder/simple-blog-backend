package com.blog.simpleblogbackend.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * 极简MyBatis-Plus配置类（仅保留必需项，避免冲突）
 */
@Configuration
// 核心：扫描Mapper接口（必须与你的Mapper包路径一致）
@MapperScan("com.blog.simpleblogbackend.mapper")
public class MyBatisPlusConfig {
    // 移除所有可能冲突的Bean配置，仅保留核心扫描
}