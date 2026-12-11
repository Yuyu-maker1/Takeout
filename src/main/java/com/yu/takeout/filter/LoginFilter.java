//package com.yu.takeout.filter;
//
//import com.yu.takeout.common.ResultVo;
//import com.yu.takeout.common.enums.CommonResponseEnum;
//import jakarta.servlet.*;
//import jakarta.servlet.http.HttpServletRequest;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//import org.springframework.util.AntPathMatcher;
//import tools.jackson.databind.ObjectMapper;
//
//import java.io.IOException;
//
//@Component
//@Order(3)
//@Slf4j
//public class LoginFilter implements Filter {
//
//    @Autowired
//    ObjectMapper objectMapper;
//
//    private static final String[] WHITE_LIST = {
//            "/info", "/files/**",
//            // 接口文档放行（Knife4j / Swagger / OpenAPI），方便查看生成的接口
//            "/doc.html", "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**",
//            "/webjars/**", "/favicon.ico", "/configuration/**", "/swagger-resources/**"
//    };
//
//    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();
//
//    public static boolean isWhiteList(String uri) {
//        for (String pattern : WHITE_LIST) {
//            if (PATH_MATCHER.match(pattern, uri)) {
//                return true;
//            }
//        }
//        return false;
//    }
//
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
//        HttpServletRequest httpRequest = (HttpServletRequest) request;
//        String uri = httpRequest.getRequestURI();
//        if (isWhiteList(uri)) {
//            log.info("{} 放行", uri);
//            chain.doFilter(request, response);
//            return;
//        }
//        String token = httpRequest.getHeader("token");
//        if (token == null || token.isEmpty()) {
////            response.setCharacterEncoding(StandardCharsets.UTF_8);
//            response.getWriter().write(objectMapper.writeValueAsString(
//                    ResultVo.error(CommonResponseEnum.UNAUTHORIZED)));
////            response.getWriter().write("请先登录！！！");
//            return;
//        }
//        chain.doFilter(request, response);
//    }
//}
