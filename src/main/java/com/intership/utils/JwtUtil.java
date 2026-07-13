package com.intership.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil
{

    // 密钥
    private static final String KEY = "RsAndGbSys_2026_KEY";

    // 2小时过期
    private static final long EXPIRE = 1000 * 60 * 60 * 24;

    // 生成 管理员TOKEN
    public String createToken(Long adminId)
    {
        return JWT.create()
                //添加自定义数据
                .withClaim("adminId", adminId)
                //设置签发时间
                .withIssuedAt(new Date())
                //设置过期时间
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRE))
                //签名并生成最终字符串
                .sign(Algorithm.HMAC256(KEY));
    }

    // 用户 token
    public String createUserToken(String userId)
    {
        return JWT.create()
                .withClaim("userId", userId)
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRE))
                .sign(Algorithm.HMAC256(KEY));
    }


    // 验证 TOKEN 是否有效
    public boolean verify(String token)
    {
        try
        {
            JWT.require(Algorithm.HMAC256(KEY)).build().verify(token);
            return true;
        }
        catch (JWTVerificationException e)
        {
            return false;
        }
    }

    // 从 token 获取管理员 ID
    public Long getAdminId(String token)
    {
        return JWT.require(Algorithm.HMAC256(KEY))
                .build()
                .verify(token)
                .getClaim("adminId")
                .asLong();
    }

    // 获取用户ID
    public String getUserId(String token)
    {
        return JWT.require(Algorithm.HMAC256(KEY))
                .build()
                .verify(token)
                .getClaim("userId")
                .asString();
    }
}