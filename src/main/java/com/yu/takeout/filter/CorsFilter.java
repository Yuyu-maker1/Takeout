package com.yu.takeout.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(4)
public class CorsFilter implements Filter {
    @Override
    public void doFilter(ServletRequest res, ServletResponse req, FilterChain chain) throws IOException, ServletException {
        System.out.println("CorsFilter start");
        HttpServletResponse response = (HttpServletResponse) req;
        HttpServletRequest request = (HttpServletRequest) res;

        // 允许哪些源（域名）访问，* 代表允许所有（生产环境建议指定具体域名）
        response.setHeader("Access-Control-Allow-Origin", "*");
        // 允许哪些请求方法
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        // 允许哪些请求头
        response.setHeader("Access-Control-Allow-Headers", "authorization, content-type, token");
        // 预检请求缓存时间（秒），减少OPTIONS请求次数
        response.setHeader("Access-Control-Max-Age", "3600");
        // 是否允许发送Cookie
        response.setHeader("Access-Control-Allow-Credentials", "true");

        // 如果是OPTIONS预检请求，直接返回200，不进入后续逻辑
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return;
        }
        chain.doFilter(res, req);
        System.out.println("CorsFilter end");
    }
}
