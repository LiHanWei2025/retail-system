package com.xinxuan.retail.common.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * ClassName: JwtUtil Package: com.xinxuan.retail.common.until
 * Createtime:2026-03-31
 */
@Component
public class JwtUtil {

    // token有效期 24小时
    private static final long EXPIRATION = 1000 * 60 * 60 * 24;

    // 密钥，生产环境放到配置文件里
    private static final String SECRET = "xinxuan-retail-system-secret-key-2024";

    // 生成token
    public String generateToken(Long userId, String username) {
        return Jwts.builder()
                .setSubject(String.valueOf(userId))
                .claim("username", username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
                .compact();
    }


    // 从token中获取用户ID
    public Long getUserId(String token) {
        return Long.valueOf(getClaims(token).getSubject());
    }

    // 从token中获取用户名
    public String getUsername(String token) {
        return getClaims(token).get("username", String.class);
    }

    // 验证token是否有效
    public boolean validateToken(String token) {
        try {
            getClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // 解析token
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    // 生成密钥
    private SecretKey getSecretKey() {
        byte[] keyBytes = SECRET.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // 获取token剩余有效时间（毫秒）
    public long getExpiration(String token) {
        Date expiration = getClaims(token).getExpiration();
        return expiration.getTime() - System.currentTimeMillis();
    }


}
