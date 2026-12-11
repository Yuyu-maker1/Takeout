package com.yu.takeout.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 菜品口味关系表 表定义层。
 *
 * @author Yu
 * @since 1.0.0
 */
public class DishFlavorDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜品口味关系表
     */
    public static final DishFlavorDef DISH_FLAVOR = new DishFlavorDef();

    /**
     * 口味名称
     */
    public final QueryColumn NAME = new QueryColumn(this, "name");

    /**
     * 口味数据list
     */
    public final QueryColumn VALUE = new QueryColumn(this, "value");

    /**
     * 菜品
     */
    public final QueryColumn DISH_ID = new QueryColumn(this, "dish_id");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{DISH_ID, NAME, VALUE};

    public DishFlavorDef() {
        super("", "dish_flavor");
    }

    private DishFlavorDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public DishFlavorDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new DishFlavorDef("", "dish_flavor", alias));
    }

}
