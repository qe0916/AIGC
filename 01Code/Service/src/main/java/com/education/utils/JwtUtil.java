package com.education.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT工具类（从配置文件读取参数，Spring组件）
 */
@Component // 改为Spring组件，支持@Value注入
public class JwtUtil {
    private static final String CLAIM_USER_ID = "userId";
    private static final String CLAIM_ROLE = "role";

    // 从配置文件注入密钥
    @Value("${jwt.secret}")
    private String secret;

    // 从配置文件注入过期时间（秒）
    @Value("${jwt.expire-seconds:86400}")
    private long expireSeconds;

    // 从配置文件注入令牌前缀
    @Value("${jwt.token-prefix:Bearer}")
    private String tokenPrefix;

    // 从配置文件注入请求头名称
    @Value("${jwt.header:Authorization}")
    private String header;

    /**
     * 生成JWT令牌
     * @param id 用户id
     * @param role 用户角色
     * @return JWT令牌
     */
    public String generateToken(String id, String role) {
        // 转换过期时间为毫秒（配置是秒）
        long expirationTime = expireSeconds * 1000L;
        // 构建密钥（HS512算法）
        SecretKey secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        Map<String, Object> claims = new HashMap<>();
        claims.put(CLAIM_USER_ID, id);
        if (role != null) {
            claims.put(CLAIM_ROLE, role);
        }

        return Jwts.builder()
                .claims(claims)
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.now().plusMillis(expirationTime)))
                .signWith(secretKey, Jwts.SIG.HS512)
                .compact();
    }

    /**
     * 验证JWT令牌有效性（核心：过滤器用，校验是否过期/签名是否正确）
     */
    public boolean validateToken(String token) {
        try {
            // 解析Token时会自动校验签名和过期时间，抛异常则说明无效
            parseToken(token);
            return !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 从令牌中获取用户id（过滤器专用）
     */
    public String extractUserId(String token) {
        return getUserId(token);
    }

    /**
     * 从令牌中获取用户角色（过滤器专用）
     */
    public String extractRole(String token) {
        return getRole(token);
    }

    /**
     * 检查Token是否过期
     */
    public boolean isTokenExpired(String token) {
        return getExpiration(token).before(new Date());
    }

    /**
     * 从令牌中获取用户id
     */
    public String getUserId(String token) {
        return parseToken(token).get(CLAIM_USER_ID, String.class);
    }

    /**
     * 从令牌中获取用户角色
     */
    public String getRole(String token) {
        return parseToken(token).get(CLAIM_ROLE, String.class);
    }

    /**
     * 获取令牌过期时间
     */
    public Date getExpiration(String token) {
        return parseToken(token).getExpiration();
    }

    /**
     * 解析JWT令牌（私有核心方法）
     */
    private Claims parseToken(String token) {
        SecretKey secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // ========== 新增：获取配置参数的方法（供过滤器/控制器使用） ==========
    public String getTokenPrefix() {
        return tokenPrefix;
    }

    public String getHeader() {
        return header;
    }

    // 兼容旧版静态方法（如果有代码依赖静态调用，可保留，否则删除）
    @Deprecated
    public static String getToken(String username) {
        // 静态方法无法注入配置，建议替换为依赖注入方式调用
        throw new UnsupportedOperationException("请使用Spring注入的JwtUtil实例调用generateToken方法");
    }

    @Deprecated
    public static String getUsernameByToken(String token) {
        throw new UnsupportedOperationException("请使用Spring注入的JwtUtil实例调用extractUserId方法");
    }
}