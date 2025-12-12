package com.education.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT工具类
 */
public class JwtUtil {
    private static final String CLAIM_USER_ID = "userId";
    private static final String CLAIM_ROLE = "role";

    // 过期时间(默认48小时/2天)
    private static final long EXPIRATION_TIME = 1000L * 60 * 60 * 48;

    // 安全提示：建议从配置中心读取密钥，不要硬编码
    private static final String SECRET = "+08d9Dl2qUAZolpqPM8ZNCXsr8SBmAOn+ydr7y5uyNtMTv+PyRu3rbJF4FNa1dtm161vNMmrlTCUCkngDxgYIg==";

    // 安全密钥(使用HS512算法需要至少64字节的密钥)
    private static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    /**
     * 生成JWT令牌
     * @param id 用户id
     * @param role 用户角色
     * @return JWT令牌
     */
    public static String generateToken(String id, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(CLAIM_USER_ID, id);
        if (role != null) {
            claims.put(CLAIM_ROLE, role);
        }

        return Jwts.builder()
                .claims(claims)
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.now().plusMillis(EXPIRATION_TIME)))
                .signWith(SECRET_KEY, Jwts.SIG.HS512)
                .compact();
    }

    /**
     * 验证JWT令牌有效性
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 从令牌中获取用户id
     */
    public static String getUserId(String token) {
        return parseToken(token).get(CLAIM_USER_ID, String.class);
    }

    /**
     * 从令牌中获取用户角色
     */
    public static String getRole(String token) {
        return parseToken(token).get(CLAIM_ROLE, String.class);
    }

    /**
     * 获取令牌过期时间
     */
    public static Date getExpiration(String token) {
        return parseToken(token).getExpiration();
    }

    /**
     * 解析JWT令牌
     */
    private static Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // 兼容旧版方法
    @Deprecated
    public static String getToken(String username) {
        return generateToken(username, null);
    }

    @Deprecated
    public static String getUsernameByToken(String token) {
        return getUserId(token);
    }
}
