package com.yu.takeout.config;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;

/**
 * 应用启动后实际连接一次 MySQL，打印连接成功日志，用于验证数据源配置是否正确。
 */
@Slf4j
@Component
public class DataSourceCheckRunner implements CommandLineRunner {
    @Resource
    private DataSource dataSource;
    @Override
    public void run(String... args) throws Exception {
        log.info("========== 开始检测 MySQL 数据库连接 ==========");
        try (Connection conn = dataSource.getConnection()) {
            DatabaseMetaData meta = conn.getMetaData();
            log.info("✅ MySQL 数据库连接成功！");
            log.info("   数据库地址 : {}", meta.getURL());
            log.info("   数据库产品 : {} {}", meta.getDatabaseProductName(), meta.getDatabaseProductVersion());
            log.info("   当前用户   : {}", meta.getUserName());
            log.info("   连接状态   : {}", conn.isClosed() ? "已关闭" : "正常");
            log.info("========== MySQL 数据库连接检测完成 ==========");
        } catch (Exception e) {
            log.error("❌ MySQL 数据库连接失败: {}", e.getMessage(), e);
        }
    }
}