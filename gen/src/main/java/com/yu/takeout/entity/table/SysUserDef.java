package com.yu.takeout.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 用户信息 表定义层。
 *
 * @author Yu
 * @since 1.0.0
 */
public class SysUserDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户信息
     */
    public static final SysUserDef SYS_USER = new SysUserDef();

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
     * 头像
     */
    public final QueryColumn AVATAR = new QueryColumn(this, "avatar");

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
    public final QueryColumn USER_NAME = new QueryColumn(this, "user_name");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{USER_NAME, PASSWORD, NAME, PHONE, SEX, ID_NUMBER, AVATAR, STATUS};

    public SysUserDef() {
        super("", "sys_user");
    }

    private SysUserDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public SysUserDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new SysUserDef("", "sys_user", alias));
    }

}
