package com.yu.takeout.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 菜品管理 表定义层。
 *
 * @author Yu
 * @since 1.0.0
 */
public class DishDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜品管理
     */
    public static final DishDef DISH = new DishDef();

    /**
     * 商品码
     */
    public final QueryColumn CODE = new QueryColumn(this, "code");

    /**
     * 菜品名称
     */
    public final QueryColumn NAME = new QueryColumn(this, "name");

    /**
     * 顺序
     */
    public final QueryColumn SORT = new QueryColumn(this, "sort");

    /**
     * 图片
     */
    public final QueryColumn IMAGE = new QueryColumn(this, "image");

    /**
     * 菜品价格
     */
    public final QueryColumn PRICE = new QueryColumn(this, "price");

    /**
     * 0 停售 1 起售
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
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{NAME, CATEGORY_ID, PRICE, CODE, IMAGE, DESCRIPTION, STATUS, SORT};

    public DishDef() {
        super("", "dish");
    }

    private DishDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public DishDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new DishDef("", "dish", alias));
    }

}
