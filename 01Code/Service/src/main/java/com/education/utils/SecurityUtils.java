package com.education.utils;  // 注意：你在utils包中，不是common包

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpServletRequest;  // 使用jakarta.servlet

public class SecurityUtils {

    public static Long getCurrentUserId() {
        // 这里应该从JWT Token或Session中获取当前用户ID
        // 暂时返回固定值1用于测试
        return 1L;
    }

    public static HttpServletRequest getRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            return attributes.getRequest();
        }
        return null;
    }
}