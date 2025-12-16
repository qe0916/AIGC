package com.education.config;

import com.education.config.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security核心配置
 */
@Configuration
@EnableWebSecurity // 启用Web安全配置
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter; // 自定义JWT过滤器

    /**
     * 配置接口权限规则
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. 禁用CSRF（前后端分离项目无需）
                .csrf(csrf -> csrf.disable())
                // 2. 禁用session（JWT是无状态的，不需要session）
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // 3. 配置接口放行/认证规则
                .authorizeHttpRequests(auth -> auth
                        // 登录接口、文档接口完全放行
                        .requestMatchers("/auth/**", "/swagger-ui/**", "/v3/api-docs/**", "/actuator/**").permitAll()
                        // 其他所有接口都需要认证（携带有效JWT）
                        .anyRequest().authenticated()
                )
                // 4. 禁用默认的表单登录/HTTP Basic认证（用自定义JWT登录）
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                // 5. 添加自定义JWT过滤器（在UsernamePassword过滤器之前执行）
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * 密码加密器（后续替换明文密码时用）
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}