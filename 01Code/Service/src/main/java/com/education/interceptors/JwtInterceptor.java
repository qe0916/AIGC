/*package com.education.interceptors;

import com.education.utils.JwtUtil;
import com.education.utils.ThreadLocalUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.HashMap;
import java.util.Map;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    // 关键：注入JwtUtil实例（替换静态调用）
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 如果是验证码请求，直接放行不处理
        if (request.getRequestURI().contains("/user/captcha/")) {
            return true;
        }

        // 1. 获取Token（兼容配置文件中的header名称，也可保留硬编码"Authorization"）
        String token = request.getHeader(jwtUtil.getHeader()); // 推荐：从配置读取header名称
        // 备用：如果不想改配置，保留原硬编码 → String token = request.getHeader("Authorization");

        // 2. 截取Bearer前缀
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7); // 去掉 Bearer 前缀
        }

        // 3. 验证Token（使用注入的实例调用，替换静态方法）
        if (token != null && jwtUtil.validateToken(token)) {
            String userId = jwtUtil.getUserId(token); // 替换 JwtUtil.getUserId
            String role = jwtUtil.getRole(token);     // 替换 JwtUtil.getRole
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("userId", userId);
            userInfo.put("role", role);
            ThreadLocalUtil.set(userInfo);
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        ThreadLocalUtil.remove(); // 防止内存泄漏
    }
}*/