package cn.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT工具类
 *
 */
public class JwtUtil {
    
    private static final String SECRET_KEY = "bookshop_secret_key_2024";
    private static final long EXPIRE_TIME = 24 * 60 * 60 * 1000; // 24小时

    private static final String CLAIM_USER_TYPE = "userType";
    
    /**
     * 生成Token
     */
    public static String generateToken(String username, Integer userType) {
        long nowMillis = System.currentTimeMillis();
        Date now = new Date(nowMillis);
        Date exp = new Date(nowMillis + EXPIRE_TIME);

        SecretKey key = getSigningKey();
        return Jwts.builder()
                .setSubject(username)
                .claim(CLAIM_USER_TYPE, userType)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
    
    /**
     * 验证Token并返回用户信息
     */
    public static Map<String, Object> verifyToken(String token) {
        try {
            if (token == null || token.isEmpty()) {
                return null;
            }
            
            // 移除 "Bearer " 前缀
            if (token.startsWith("Bearer ")) {
                token = token.substring(7);
            }

            SecretKey key = getSigningKey();
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            String username = claims.getSubject();
            Object userTypeObj = claims.get(CLAIM_USER_TYPE);
            Integer userType = null;
            if (userTypeObj instanceof Integer) {
                userType = (Integer) userTypeObj;
            } else if (userTypeObj instanceof Number) {
                userType = ((Number) userTypeObj).intValue();
            } else if (userTypeObj instanceof String) {
                userType = Integer.parseInt((String) userTypeObj);
            }

            if (username == null || username.isEmpty() || userType == null) {
                return null;
            }

            Map<String, Object> result = new HashMap<>();
            result.put("username", username);
            result.put("userType", userType);
            return result;

        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }
    
    /**
     * 从Token中获取用户名
     */
    public static String getUsernameFromToken(String token) {
        Map<String, Object> info = verifyToken(token);
        return info != null ? (String) info.get("username") : null;
    }
    
    /**
     * 从Token中获取用户类型
     */
    public static Integer getUserTypeFromToken(String token) {
        Map<String, Object> info = verifyToken(token);
        return info != null ? (Integer) info.get("userType") : null;
    }
    
    /**
     * 检查是否是管理员
     */
    public static boolean isAdmin(String token) {
        Integer userType = getUserTypeFromToken(token);
        return userType != null && userType == 1;
    }

    private static SecretKey getSigningKey() {
        // HS256 至少需要 256-bit key，这里用 SHA-256(SECRET_KEY) 派生出固定 32 bytes
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] keyBytes = digest.digest(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
            return Keys.hmacShaKeyFor(keyBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 not available", e);
        }
    }
}
