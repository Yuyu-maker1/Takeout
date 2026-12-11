package com.yu.takeout.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 购物车 表定义层。
 *
 * @author Yu
 * @since 1.0.0
 */
public class ShoppingCartDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 购物车
     */
    public static final ShoppingCartDef SHOPPING_CART = new ShoppingCartDef();

    /**
     * 名称
     */
    public final QueryColumn NAME = new QueryColumn(this, "name");

    /**
     * 图片
     */
    public final QueryColumn IMAGE = new QueryColumn(this, "image");

    /**
     * 金额
     */
    public final QueryColumn AMOUNT = new QueryColumn(this, "amount");

    /**
     * 菜品id
     */
    public final QueryColumn DISH_ID = new QueryColumn(this, "dish_id");

    /**
     * 数量
     */
    public final QueryColumn NUMBER = new QueryColumn(this, "number");

    /**
     * 主键
     */
    public final QueryColumn USER_ID = new QueryColumn(this, "user_id");

    /**
     * 套餐id
     */
    public final QueryColumn SETMEAL_ID = new QueryColumn(this, "setmeal_id");

    /**
     * 口味
     */
    public final QueryColumn DISH_FLAVOR = new QueryColumn(this, "dish_flavor");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{NAME, IMAGE, USER_ID, DISH_ID, SETMEAL_ID, DISH_FLAVOR, NUMBER, AMOUNT};

    public ShoppingCartDef() {
        super("", "shopping_cart");
    }

    private ShoppingCartDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public ShoppingCartDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new ShoppingCartDef("", "shopping_cart", alias));
    }

}
