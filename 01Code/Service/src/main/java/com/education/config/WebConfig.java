//package com.education.config;
//
//import com.education.interceptors.JwtInterceptor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.*;
//
//@Configuration
//public class WebConfig implements WebMvcConfigurer {
//
//    @Autowired
//    private JwtInterceptor jwtInterceptor;
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(jwtInterceptor)
//                .addPathPatterns("/**") // 拦截所有请求
//
//                .excludePathPatterns(
//                        "/user/login",
//                        "/user/register",
//                        "/user/captcha/**", // 添加验证码相关路径
//                        "/error",
//                        "/swagger-ui/**",
//                        "/v3/api-docs/**"
//                );
//    }
//}