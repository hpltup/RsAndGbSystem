package com.intership.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig
{
    @Bean
    public OpenAPI customOpenAPI()
    {
        return new OpenAPI()
                .info(new Info()
                        .title("Course 8-4 API 文档")
                        .version("1.0")
                        .description("Spring Boot 3.x 集成 SpringDoc OpenAPI 示例")
                        .contact(new Contact().name("ZXW").email("zxw@example.com"))
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")));
    }
}
