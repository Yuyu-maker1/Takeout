package com.yu.takeout.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(1)
public class LogFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        System.out.println("LogFilter start");
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        // 记录开始时间
        long startTime = System.currentTimeMillis();

        // 获取请求信息
        String uri = httpRequest.getRequestURI(); // 请求路径
        String method = httpRequest.getMethod();   // 请求方法
        String ip = httpRequest.getRemoteAddr();   // 客户端IP

        System.out.println(String.format("📘 LogFilter: 收到请求 -> IP: %s, Method: %s, URI: %s", ip, method, uri));

        // 放行请求
        chain.doFilter(request, response);

        // 计算耗时
        long duration = System.currentTimeMillis() - startTime;
        System.out.println(String.format("📘 LogFilter: 请求结束 -> URI: %s, 耗时: %d ms", uri, duration));
        System.out.println("LogFilter end");
    }
}
