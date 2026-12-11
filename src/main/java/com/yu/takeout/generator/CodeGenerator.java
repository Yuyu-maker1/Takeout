package com.yu.takeout.generator;

import com.mybatisflex.codegen.Generator;
import com.mybatisflex.codegen.config.GlobalConfig;
import com.mybatisflex.codegen.config.JavadocConfig;
import com.mybatisflex.codegen.config.PackageConfig;
import com.mybatisflex.codegen.config.StrategyConfig;
import com.zaxxer.hikari.HikariDataSource;

/**
 * MyBatis-Flex 代码生成器
 * 运行 main 方法即可根据数据库表生成 Entity/Mapper/Mapper.xml/Service/ServiceImpl/Controller
 *
 * @author Yu
 */
public class CodeGenerator {

    // ==================== 学生需要修改的配置 ====================
    /** 数据库连接 URL（注意要加 useInformationSchema=true，否则拿不到表注释） */
    private static final String JDBC_URL =
            "jdbc:mysql://localhost:3306/meesh_db?useInformationSchema=true&useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true";

    /** 数据库用户名 */
    private static final String USERNAME = "root";

    /** 数据库密码 */
    private static final String PASSWORD = "123456";

    /** 项目根包（生成代码的 basePackage） */
    private static final String BASE_PACKAGE = "com.yu.takeout";

    /** 需要生成的表名（可写多个） */
    private static final String[] TABLES = {"orders"};

    /** 表前缀，生成实体类时会自动去掉（如表 tb_user → 实体 User） */
    private static final String TABLE_PREFIX = "";

    /** 作者名，生成 JavaDoc 用 */
    private static final String AUTHOR = "Yu";

    // ============================================================

    public static void main(String[] args) {
        // 1. 配置数据源
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(JDBC_URL);
        dataSource.setUsername(USERNAME);
        dataSource.setPassword(PASSWORD);

        // 2. 构建全局配置
        GlobalConfig globalConfig = buildGlobalConfig();

        // 3. 创建生成器并执行
        Generator generator = new Generator(dataSource, globalConfig);
        generator.generate();

        System.out.println("✅ 代码生成完成！请刷新项目查看生成的代码。");
    }

    /**
     * 构建全局配置（链式风格，推荐）
     */
    private static GlobalConfig buildGlobalConfig() {
        // 获取项目根路径
        String projectPath = System.getProperty("user.dir");
        // Java 源码目录
        String sourceDir = projectPath + "/gen/src/main/java";
        // Mapper.xml 输出目录
        String mapperXmlPath = projectPath + "/gen/src/main/resources/mapper";

        GlobalConfig globalConfig = new GlobalConfig();

        // ---------- 1. 包路径配置 ----------
        PackageConfig packageConfig = globalConfig.getPackageConfig();
        packageConfig
                .setSourceDir(sourceDir)          // Java 源码根目录
                .setBasePackage(BASE_PACKAGE)     // 根包：com.yu.takeout
                .setMapperXmlPath(mapperXmlPath);  // Mapper.xml 输出目录

        // ---------- 2. 生成策略配置 ----------
        StrategyConfig strategyConfig = globalConfig.getStrategyConfig();
        strategyConfig
                .setTablePrefix(TABLE_PREFIX)     // 去除表前缀
                .setGenerateTable(TABLES)          // 指定生成的表
                .setLogicDeleteColumn("is_deleted")  // 逻辑删除字段（没有可删掉此行）
                .setVersionColumn("version");     // 乐观锁字段（没有可删掉此行）

        // ---------- 3. JavaDoc 配置 ----------
        JavadocConfig javadocConfig = globalConfig.getJavadocConfig();
        javadocConfig
                .setAuthor(AUTHOR)                // 作者
                .setSince("1.0.0");               // 版本

        // ---------- 4. 启用各层代码生成（核心） ----------

        // 4.1 Entity（实体类）
        globalConfig.enableEntity()
                .setWithLombok(true)              // 启用 Lombok @Data
                .setJdkVersion(21)   ;           // JDK 版本
//                .setSuperClass(BaseEntity.class); // ⭐ 所有实体类继承 BaseEntity
//                .enableSwagger(true);
//                .setSwaggerEnable(false);         // 是否启用 Swagger 注解

        // 4.2 Mapper 接口
        globalConfig.enableMapper()
                .setMapperAnnotation(true);       // 添加 @Mapper 注解

        // 4.3 Mapper.xml
        globalConfig.enableMapperXml();            // 生成 Mapper.xml 文件

        // 4.4 Service 接口
        globalConfig.enableService();

        // 4.5 ServiceImpl
        globalConfig.enableServiceImpl();

        // 4.6 Controller
        globalConfig.enableController()
                .setRestStyle(true) ;              // @RestController 风格
//                .setRequestMappingPrefix("api");  // 请求路径前缀，如 /api/sysUser

//         4.7 TableDef（可选，编译时生成表定义类，方便写条件查询）
        globalConfig.enableTableDef()
                .setClassSuffix("Def");           // 生成类后缀，如 SysUserDef

        return globalConfig;
    }
}