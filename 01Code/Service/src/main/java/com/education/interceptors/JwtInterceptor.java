//package com.education.interceptors;
//
//import com.education.utils.JwtUtil;
//import com.education.utils.ThreadLocalUtil;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.HandlerInterceptor;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Component
//public class JwtInterceptor implements HandlerInterceptor {
//    @Override
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
//        // 如果是验证码请求，直接放行不处理
//        if (request.getRequestURI().contains("/user/captcha/")) {
//            return true;
//        }
//        String token = request.getHeader("Authorization");
//        if (token != null && token.startsWith("Bearer ")) {
//            token = token.substring(7); // 去掉 Bearer 前缀
//        }
//
//        if (token != null && JwtUtil.validateToken(token)) {
//            String userId = JwtUtil.getUserId(token);
//            String role = JwtUtil.getRole(token);
//            Map<String, Object> userInfo = new HashMap<>();
//            userInfo.put("userId", userId);
//            userInfo.put("role", role);
//            ThreadLocalUtil.set(userInfo);
//        }
//
//        return true;
//    }
//
//    @Override
//    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
//        ThreadLocalUtil.remove(); // 防止内存泄漏
//    }
//}
