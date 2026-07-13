package com.intership.config;

import com.intership.interceptor.AdminJwtInterceptor;
import com.intership.interceptor.UserJwtInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer
{
    private final AdminJwtInterceptor adminJwtInterceptor;

    private final UserJwtInterceptor userJwtInterceptor;

    public WebConfig(AdminJwtInterceptor adminJwtInterceptor, UserJwtInterceptor userJwtInterceptor)
    {
        this.adminJwtInterceptor = adminJwtInterceptor;
        this.userJwtInterceptor = userJwtInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry)
    {
        registry.addInterceptor(adminJwtInterceptor)
                .addPathPatterns("/admin/**")
                .excludePathPatterns("/admin/login");
        registry.addInterceptor(userJwtInterceptor)
                .addPathPatterns("/user/**")
                .excludePathPatterns("/user/login", "/user/registry");
    }
}