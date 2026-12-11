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
public class UserDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户信息
     */
    public static final UserDef USER = new UserDef();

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
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{NAME, PHONE, SEX, ID_NUMBER, AVATAR, STATUS};

    public UserDef() {
        super("", "user");
    }

    private UserDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public UserDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new UserDef("", "user", alias));
    }

}
