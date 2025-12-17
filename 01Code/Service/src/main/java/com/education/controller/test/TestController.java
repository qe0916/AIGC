package com.education.controller.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")  // 统一前缀
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }

    @GetMapping("/test")
    public String test() {
        return "Test API is working!";
    }

    //testpushsjhgk
    @GetMapping("/")
    public String home() {
        return "琥珀AIGC教育平台后端服务已启动！";
    }
}
