package com.education.teacher.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. 先开启CORS（关键：必须在csrf、authorize之前配置）
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                // 关闭CSRF（跨域请求伪造保护，开发阶段可关）
                .csrf(csrf -> csrf.disable())
                // 放行所有请求，不需要认证
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()
                )
                // 关闭HTTP Basic认证
                .httpBasic(httpBasic -> httpBasic.disable())
                // 关闭Session认证（如果不需要）
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                );
        return http.build();
    }

    // 2. 配置CORS规则
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        // 允许前端域名（localhost:3000）跨域
        config.setAllowedOrigins(Arrays.asList("http://localhost:3000"));
        // 允许携带Cookie（如需前端传递凭证，如token）
        config.setAllowCredentials(true);
        // 允许所有HTTP方法（GET/POST/PUT/DELETE等）
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        // 允许所有请求头
        config.setAllowedHeaders(Arrays.asList("*"));
        // 暴露响应头（如需前端获取自定义头，如token）
        config.setExposedHeaders(Arrays.asList("Authorization", "Content-Type"));
        // 预检请求缓存时间（单位：秒），减少OPTIONS请求次数
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对所有接口生效
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}