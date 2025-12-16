package com.education;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 1. 扫描Mapper接口（必须精准匹配包路径）
@MapperScan("com.education.teacher.mapper")
// 2. 扫描所有业务类（确保Controller/Service被扫描）
@SpringBootApplication(scanBasePackages = "com.education")
public class ServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ServiceApplication.class, args);
    }
}