package com.yu.takeout.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 菜品及套餐分类 表定义层。
 *
 * @author Yu
 * @since 1.0.0
 */
public class CategoryDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜品及套餐分类
     */
    public static final CategoryDef CATEGORY = new CategoryDef();

    /**
     * 分类名称
     */
    public final QueryColumn NAME = new QueryColumn(this, "name");

    /**
     * 顺序
     */
    public final QueryColumn SORT = new QueryColumn(this, "sort");

    /**
     * 类型   1 菜品分类 2 套餐分类
     */
    public final QueryColumn TYPE = new QueryColumn(this, "type");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{TYPE, NAME, SORT};

    public CategoryDef() {
        super("", "category");
    }

    private CategoryDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public CategoryDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new CategoryDef("", "category", alias));
    }

}
