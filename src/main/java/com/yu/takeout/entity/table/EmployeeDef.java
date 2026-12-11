package com.yu.takeout.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 员工信息 表定义层。
 *
 * @author Yu
 * @since 1.0.0
 */
public class EmployeeDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 员工信息
     */
    public static final EmployeeDef EMPLOYEE = new EmployeeDef();

    /**
     * 性别
     */
    public final QueryColumn SEX = new QueryColumn(this, "sex");

    /**
     * 姓名
     */
    public final QueryColumn NAME = new QueryColumn(this, "name");

    /**
     * 手机号
     */
    public final QueryColumn PHONE = new QueryColumn(this, "phone");

    /**
     * 状态 0:禁用，1:正常
     */
    public final QueryColumn STATUS = new QueryColumn(this, "status");

    /**
     * 身份证号
     */
    public final QueryColumn ID_NUMBER = new QueryColumn(this, "id_number");

    /**
     * 密码
     */
    public final QueryColumn PASSWORD = new QueryColumn(this, "password");

    /**
     * 用户名
     */
    public final QueryColumn USERNAME = new QueryColumn(this, "username");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{NAME, USERNAME, PASSWORD, PHONE, SEX, ID_NUMBER, STATUS};

    public EmployeeDef() {
        super("", "employee");
    }

    private EmployeeDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public EmployeeDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new EmployeeDef("", "employee", alias));
    }

}
