package com.yu.takeout.generator;

import com.jfinal.template.Engine;
import com.jfinal.template.Template;
import com.mybatisflex.codegen.config.GlobalConfig;

import javax.sql.DataSource;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DtoVoGenerator {

    private static final String[] EXCLUDE = {
            "id", "create_time", "update_time", "create_user", "update_user", "is_deleted", "version"
    };

    /** POJO：传给模板用，Enjoy 通过 getter 访问，不会报 field not found */
    public static class ColInfo {
        private String name;
        private String prop;
        private String type;
        private String comment;
        public String getName() { return name; }
        public void setName(String n) { this.name = n; }
        public String getProp() { return prop; }
        public void setProp(String p) { this.prop = p; }
        public String getType() { return type; }
        public void setType(String t) { this.type = t; }
        public String getComment() { return comment; }
        public void setComment(String c) { this.comment = c; }
    }

    public static void generate(DataSource ds, GlobalConfig gc, String basePackage,
                                String[] tables, String author, String since) throws Exception {

        String base = gc.getPackageConfig().getSourceDir() + "/" + basePackage.replace('.', '/');
        String dtoDir = base + "/dto/";
        String voDir  = base + "/vo/";
        String convDir = base + "/converter/";
        new File(dtoDir).mkdirs();
        new File(voDir).mkdirs();
        new File(convDir).mkdirs();

        try (Connection conn = ds.getConnection()) {
            DatabaseMetaData meta = conn.getMetaData();
            String catalog = conn.getCatalog();

            for (String table : tables) {
                List<ColInfo> columnList = new ArrayList<>();
                try (ResultSet rs = meta.getColumns(catalog, null, table, "%")) {
                    while (rs.next()) {
                        String colName = rs.getString("COLUMN_NAME");
                        boolean skip = false;
                        for (String ex : EXCLUDE) if (ex.equalsIgnoreCase(colName)) { skip = true; break; }
                        if (skip) continue;

                        ColInfo ci = new ColInfo();
                        ci.setName(colName);
                        ci.setProp(toCamel(colName));
                        ci.setType(jdbcToJava(rs.getString("TYPE_NAME")));
                        ci.setComment(rs.getString("REMARKS"));
                        columnList.add(ci);
                    }
                }

                String entityName = toPascal(table);

                Map<String, Object> params = new HashMap<>();
                params.put("basePackage", basePackage);
                params.put("entityName", entityName);
                params.put("columns", columnList);
                params.put("author", author);
                params.put("since", since);

                // 渲染 5 个文件
                render(tpl("/templates/enjoy/saveDTO.tpl"), params, dtoDir + entityName + "SaveDTO.java");
                render(tpl("/templates/enjoy/updateDTO.tpl"), params, dtoDir + entityName + "UpdateDTO.java");
                render(tpl("/templates/enjoy/queryDTO.tpl"), params, dtoDir + entityName + "QueryDTO.java");
                render(tpl("/templates/enjoy/vo.tpl"), params, voDir + entityName + "VO.java");
                render(tpl("/templates/enjoy/converter.tpl"), params, convDir + entityName + "Converter.java");

                System.out.println("DTO/VO/Converter generated for " + table);
            }
        }
    }

    private static String tpl(String path) throws IOException {
        try (InputStream in = DtoVoGenerator.class.getResourceAsStream(path)) {
            if (in == null) throw new FileNotFoundException("模板不存在: " + path);
            return new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))
                    .lines().collect(java.util.stream.Collectors.joining("\n"));
        }
    }

    private static void render(String templateContent, Map<String, Object> params, String outFile) throws Exception {
        Template template = Engine.use().getTemplateByString(templateContent);
        String content = template.renderToString(params);
        try (FileWriter fw = new FileWriter(outFile, StandardCharsets.UTF_8)) {
            fw.write(content);
        }
    }

    private static String toCamel(String s) {
        StringBuilder sb = new StringBuilder(); boolean up = false;
        for (char c : s.toCharArray()) { if (c == '_') { up = true; continue; } sb.append(up ? Character.toUpperCase(c) : c); up = false; }
        return sb.toString();
    }
    private static String toPascal(String s) {
        StringBuilder sb = new StringBuilder(); boolean up = true;
        for (char c : s.toCharArray()) { if (c == '_') { up = true; continue; } sb.append(up ? Character.toUpperCase(c) : c); up = false; }
        return sb.toString();
    }
    private static String jdbcToJava(String j) {
        if (j == null) return "String";
        switch (j.toLowerCase()) {
            case "int": case "integer": case "tinyint": return "Integer";
            case "bigint": return "Long";
            case "datetime": case "timestamp": return "java.time.LocalDateTime";
            case "date": return "java.time.LocalDate";
            case "decimal": case "numeric": return "java.math.BigDecimal";
            case "bit": case "boolean": return "Boolean";
            default: return "String";
        }
    }
}