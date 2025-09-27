package com.bdqn.config;

import com.bdqn.interceptor.DemoInterceptor;
import com.bdqn.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 拦截器配置类
 */
//@Configuration
public class WebConfig implements WebMvcConfigurer {

    //@Autowired
    private TokenInterceptor tokenInterceptor;

    // 添加拦截器方法
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenInterceptor)   // 添加拦截器
                .addPathPatterns("/**") // 添加拦截路径
                .excludePathPatterns("/login");// 排除拦截路径
    }
}
