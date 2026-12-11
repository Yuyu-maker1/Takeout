package com.yu.takeout.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 套餐 表定义层。
 *
 * @author Yu
 * @since 1.0.0
 */
public class SetmealDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 套餐
     */
    public static final SetmealDef SETMEAL = new SetmealDef();

    /**
     * 编码
     */
    public final QueryColumn CODE = new QueryColumn(this, "code");

    /**
     * 套餐名称
     */
    public final QueryColumn NAME = new QueryColumn(this, "name");

    /**
     * 图片
     */
    public final QueryColumn IMAGE = new QueryColumn(this, "image");

    /**
     * 套餐价格
     */
    public final QueryColumn PRICE = new QueryColumn(this, "price");

    /**
     * 状态 0:停用 1:启用
     */
    public final QueryColumn STATUS = new QueryColumn(this, "status");

    /**
     * 菜品分类id
     */
    public final QueryColumn CATEGORY_ID = new QueryColumn(this, "category_id");

    /**
     * 描述信息
     */
    public final QueryColumn DESCRIPTION = new QueryColumn(this, "description");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{CATEGORY_ID, NAME, PRICE, STATUS, CODE, DESCRIPTION, IMAGE};

    public SetmealDef() {
        super("", "setmeal");
    }

    private SetmealDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public SetmealDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new SetmealDef("", "setmeal", alias));
    }

}
