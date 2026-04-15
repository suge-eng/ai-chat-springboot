package com.ai.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    // 秘钥（自己可以改）
    private static final String SECRET = "12345678901234567890123456789012";

    // 过期时间：7 天（单位：毫秒）
    private static final long EXPIRATION = 7 * 24 * 60 * 60 * 1000L;

    // 生成 Token
    public static String generateToken(String username) {
        SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

        return Jwts.builder()
                .setSubject(username)           // 存储用户名
                .setIssuedAt(new Date())        // 签发时间
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION)) // 过期时间
                .signWith(key)                  // 签名
                .compact();
    }

    // 从 Token 里获取用户名
    public static String getUsernameFromToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }
}