package com.education.config;

import com.education.entity.User.User;
import com.education.service.UserService;
import com.education.utils.JwtUtil;
import com.education.utils.ThreadLocalUtil; // 新增导入
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        // 1. 获取Token
        String authHeader = request.getHeader(jwtUtil.getHeader());
        if (StringUtils.isEmpty(authHeader) || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        String token = authHeader.substring(7);

        try {
            // 2. 解析Token并查询用户
            String userId = jwtUtil.extractUserId(token);
            if (StringUtils.isNotEmpty(userId) && SecurityContextHolder.getContext().getAuthentication() == null) {
                User user = userService.getById(userId);
                if (user == null) {
                    throw new UsernameNotFoundException("用户不存在");
                }

                // ========== 新增：迁移ThreadLocal存储逻辑 ==========
                Map<String, Object> userInfo = new HashMap<>();
                userInfo.put("userId", userId);
                userInfo.put("role", user.getUserType().toString());
                ThreadLocalUtil.set(userInfo);

                // 3. 构建Security认证对象
                UserDetails userDetails = org.springframework.security.core.userdetails.User
                        .withUsername(user.getUserAccount())
                        .password(user.getPassword())
                        .roles(String.valueOf(user.getUserType()))
                        .build();

                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities()
                );
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        } catch (Exception e) {
            log.error("JWT Token校验失败", e);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":401,\"msg\":\"Token无效或已过期\"}");
            return;
        }

        // 4. 放行请求（请求结束后移除ThreadLocal）
        try {
            filterChain.doFilter(request, response);
        } finally {
            // ========== 新增：请求结束后清除ThreadLocal，防止内存泄漏 ==========
            ThreadLocalUtil.remove();
        }
    }
}