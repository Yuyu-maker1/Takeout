package com.yu.takeout.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.stp.StpUtil;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.ArrayList;
import java.util.List;

@Configuration
@AllArgsConstructor
public class SaTokenConfig implements WebMvcConfigurer {

    private final SecurityProperties securityProperties;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 确保登录接口始终放行，其他白名单从配置读取
        List<String> whiteList = new ArrayList<>();
        if (securityProperties.getWhiteList() != null) {
            whiteList.addAll(securityProperties.getWhiteList());
        }
        if (!whiteList.contains("/auth/login")) {
            whiteList.add("/auth/login");
        }
        if (!whiteList.contains("/auth/register")) {
            whiteList.add("/auth/register");
        }

        // SaInterceptor 同时开启注解鉴权（@SaCheckPermission / @SaCheckRole 等）
        registry.addInterceptor(new SaInterceptor(handler -> StpUtil.checkLogin()))
                .addPathPatterns("/**")
                .excludePathPatterns(whiteList.toArray(String[]::new));
    }
}
