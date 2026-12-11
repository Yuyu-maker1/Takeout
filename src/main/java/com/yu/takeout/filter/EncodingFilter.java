package com.yu.takeout.filter;


import jakarta.servlet.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
@Order(2)
public class EncodingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println("EncodingFilter start");
        request.setCharacterEncoding(StandardCharsets.UTF_8);
        response.setCharacterEncoding(StandardCharsets.UTF_8);
        response.setContentType("application/json");
        chain.doFilter(request, response);
        System.out.println("EncodingFilter end");
    }
}
