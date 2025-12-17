package com.education.config;

import com.education.entity.User.User;
import com.education.service.UserService;
import com.education.utils.JwtUtil;
import com.education.utils.ThreadLocalUtil;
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
        // ========== 核心：直接放行注册/登录接口（适配/api上下文路径） ==========
        String requestUri = request.getRequestURI();
        log.info("当前请求URI：{}", requestUri);

        // 放行注册、登录接口
        if (requestUri.contains("/api/auth/register") || requestUri.contains("/api/auth/password-login")) {
            log.info("放行无需Token的接口：{}", requestUri);
            filterChain.doFilter(request, response);
            return;
        }

        // ========== 原有Token校验逻辑（仅对其他接口生效） ==========
        String authHeader = request.getHeader(jwtUtil.getHeader());
        if (StringUtils.isEmpty(authHeader) || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":401,\"msg\":\"请先登录并携带有效Token\"}");
            return;
        }
        String token = authHeader.substring(7);

        try {
            String userId = jwtUtil.extractUserId(token);
            if (StringUtils.isNotEmpty(userId) && SecurityContextHolder.getContext().getAuthentication() == null) {
                User user = userService.getById(userId);
                if (user == null) {
                    throw new UsernameNotFoundException("用户不存在");
                }

                Map<String, Object> userInfo = new HashMap<>();
                userInfo.put("userId", userId);
                userInfo.put("role", user.getUserType().toString());
                ThreadLocalUtil.set(userInfo);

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

        try {
            filterChain.doFilter(request, response);
        } finally {
            ThreadLocalUtil.remove();
        }
    }
}