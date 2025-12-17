package com.education.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC配置（移除JWT拦截器，仅保留跨域配置）
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    // ========== 补充跨域配置（从配置文件读取参数，保持和原有配置一致） ==========
    @Value("${cors.allowed-origins:http://localhost:3000,http://localhost:8081}")
    private String allowedOrigins;

    @Value("${cors.allowed-methods:GET,POST,PUT,DELETE,OPTIONS}")
    private String allowedMethods;

    @Value("${cors.allowed-headers:*}")
    private String allowedHeaders;

    @Value("${cors.allow-credentials:true}")
    private boolean allowCredentials;

    /**
     * 仅保留跨域配置（删除所有JWT拦截器相关代码）
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 所有接口允许跨域
                .allowedOriginPatterns(allowedOrigins.split(","))
                .allowedMethods(allowedMethods.split(","))
                .allowedHeaders(allowedHeaders.split(","))
                .allowCredentials(allowCredentials)
                .maxAge(3600); // 预检请求缓存时间，减少OPTIONS请求
    }

    // ========== 完全删除以下原拦截器注册代码 ==========
    // @Autowired
    // private JwtInterceptor jwtInterceptor;
    //
    // @Override
    // public void addInterceptors(InterceptorRegistry registry) {
    //     registry.addInterceptor(jwtInterceptor)
    //             .addPathPatterns("/**")
    //             .excludePathPatterns(
    //                     "/user/login",
    //                     "/user/register",
    //                     "/user/captcha/**",
    //                     "/error",
    //                     "/swagger-ui/**",
    //                     "/v3/api-docs/**"
    //             );
    // }
}