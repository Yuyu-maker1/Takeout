package com.yu.takeout.filter;//package com.jessie.takeout.filter;
//
//import jakarta.servlet.*;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//import org.springframework.util.AntPathMatcher;
//
//import java.io.IOException;
//import java.util.Arrays;
//
//@Component
//@Order(4)
//public class LoginFilter implements Filter {
//
//    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();
//
//    static String[] WHITE_LIST = {"/login",
//            "/files/**"
//    };
//
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
//        System.out.println("LoginFilter start");
//        HttpServletRequest req = (HttpServletRequest) request;
//        HttpServletResponse res = (HttpServletResponse) response;
//        String token = req.getHeader("token");
//        String url = req.getRequestURI();
//        System.out.println("loginFilter start, URI: " + url);
//        // 判断是否在白名单中
////        boolean isWhite = Arrays.stream(WHITE_LIST).anyMatch(url::startsWith);
//        boolean isWhite = Arrays.stream(WHITE_LIST)
//                .anyMatch(pattern -> PATH_MATCHER.match(pattern, url));
//        if (isWhite) {
//            System.out.println(url+ "放行");
//            chain.doFilter(request, response);
//            return;
//        }
//        if (token == null || token.isEmpty()) {
////            res.setContentType("application/json;charset=UTF-8");
//            res.getWriter().write("请先登录");
//            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            return;
//        }
//        chain.doFilter(request, response);
//        System.out.println("LoginFilter end");
//    }
//}
