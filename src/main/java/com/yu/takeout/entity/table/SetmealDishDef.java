package com.yu.takeout.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 套餐菜品关系 表定义层。
 *
 * @author Yu
 * @since 1.0.0
 */
public class SetmealDishDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 套餐菜品关系
     */
    public static final SetmealDishDef SETMEAL_DISH = new SetmealDishDef();

    /**
     * 菜品名称 （冗余字段）
     */
    public final QueryColumn NAME = new QueryColumn(this, "name");

    /**
     * 排序
     */
    public final QueryColumn SORT = new QueryColumn(this, "sort");

    /**
     * 菜品原价（冗余字段）
     */
    public final QueryColumn PRICE = new QueryColumn(this, "price");

    /**
     * 份数
     */
    public final QueryColumn COPIES = new QueryColumn(this, "copies");

    /**
     * 菜品id
     */
    public final QueryColumn DISH_ID = new QueryColumn(this, "dish_id");

    /**
     * 套餐id 
     */
    public final QueryColumn SETMEAL_ID = new QueryColumn(this, "setmeal_id");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{SETMEAL_ID, DISH_ID, NAME, PRICE, COPIES, SORT};

    public SetmealDishDef() {
        super("", "setmeal_dish");
    }

    private SetmealDishDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public SetmealDishDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new SetmealDishDef("", "setmeal_dish", alias));
    }

}
