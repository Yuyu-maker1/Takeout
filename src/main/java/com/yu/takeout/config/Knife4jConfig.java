package com.yu.takeout.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("后台管理系统API")
                        .version("1.0.0")
                        .description("Spring Boot 4.1.0 + Knife4j 接口文档")
                        .contact(new Contact()
                                .name("开发团队")
                                .email("dev@example.com")));
    }

//    // 定义接口分组
//    @Bean
//    public GroupedOpenApi adminApi() {
//        return GroupedOpenApi.builder()
//                .group("后台管理接口") // 左上角下拉框显示的名称
//                .pathsToMatch("/**") // 匹配的路径
//                .packagesToScan("com.jessie.takeout.controller") // 扫描的包路径
//                .build();
//    }
}
