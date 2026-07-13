package com.intership.interceptor;

import com.intership.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


@Component
public class AdminJwtInterceptor implements HandlerInterceptor
{

    private final JwtUtil jwtUtil;

    public AdminJwtInterceptor(JwtUtil jwtUtil)
    {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
    {
        // 从请求头获取 token
        String token = request.getHeader("token");

        if (token == null || !jwtUtil.verify(token))
        {
            response.setStatus(401);
            return false;
        }

        // 把管理员ID放入request，后续接口可用
        Long adminId = jwtUtil.getAdminId(token);
        request.setAttribute("adminId", adminId);
        return true;
    }
}