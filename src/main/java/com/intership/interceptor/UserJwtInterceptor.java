package com.intership.interceptor;

import com.intership.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


@Component
public class UserJwtInterceptor implements HandlerInterceptor
{

    private final JwtUtil jwtUtil;

    public UserJwtInterceptor(JwtUtil jwtUtil)
    {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
    {
        String token = request.getHeader("token");

        if (token == null || !jwtUtil.verify(token))
        {
            response.setStatus(401);
            return false;
        }
        String userId = jwtUtil.getUserId(token);
        request.setAttribute("userId", userId);
        return true;
    }
}