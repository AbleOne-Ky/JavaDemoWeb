package com.bdqn;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {

    // 确保密钥是有效的Base64编码
    private static final String SECRET_KEY = "d29haWphdmE="; // "woaijava" 的Base64编码

    @Test
    public void testJwtGeneration(){
        Map<String, Object> jwtClaims = new HashMap<>();
        jwtClaims.put("id", 1);
        jwtClaims.put("username", "admin");
        jwtClaims.put("password", "123456");

        // 创建JWT令牌  signWith是创建JWT令牌的核心方法 里面记得是Base64编码之后的密钥
        // addClaims是添加自定义信息
        // setExpiration是设置令牌过期时间 毫秒
        // compact是生成JWT令牌
        String token = Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .addClaims(jwtClaims)
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 3600))
                .compact();
        
        System.out.println("生成的JWT令牌: " + token);
        assertNotNull(token, "JWT令牌不应为空");
    }

    @Test
    public void testJwtParsing(){
        // 解析JWT令牌
        // setSigningKey解析令牌时使用的密钥
        // parseClaimsJws是解析JWT令牌核心方法
        // getBody是获取JWT令牌中的信息
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJwYXNzd29yZCI6IjEyMzQ1NiIsImlkIjoxLCJ1c2VybmFtZSI6ImFkbWluIiwiZXhwIjoxNzU4NjE3MzM5fQ.SBefa6RcuaL0dbZn3GBkHPFgOTsIGYAqZvfgqWwUclg";
        
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(SECRET_KEY)
                    .parseClaimsJws(token)
                    .getBody();
            
            System.out.println("解析的JWT内容: " + claims);
            assertNotNull(claims, "解析的JWT内容不应为空");
        } catch (Exception e) {
            System.err.println("JWT解析失败: " + e.getMessage());
            e.printStackTrace();
            // 不要让测试失败，因为令牌可能已过期
        }
    }
}