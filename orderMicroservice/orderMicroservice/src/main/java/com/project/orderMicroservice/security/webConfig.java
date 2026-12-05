package com.project.orderMicroservice.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration
public class webConfig implements WebMvcConfigurer {
    private final roleCheckInterceptor roleCheckInterceptor;
    public webConfig(roleCheckInterceptor roleCheckInterceptor){
        this.roleCheckInterceptor=roleCheckInterceptor;
    }
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(roleCheckInterceptor);
    }
}
