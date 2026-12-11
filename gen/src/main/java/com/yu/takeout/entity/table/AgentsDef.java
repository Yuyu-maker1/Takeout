package com.yu.takeout.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 *  表定义层。
 *
 * @author Yu
 * @since 1.0.0
 */
public class AgentsDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    public static final AgentsDef AGENTS = new AgentsDef();

    
    public final QueryColumn CODE = new QueryColumn(this, "code");

    
    public final QueryColumn NAME = new QueryColumn(this, "name");

    
    public final QueryColumn STATUS = new QueryColumn(this, "status");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{NAME, CODE, STATUS};

    public AgentsDef() {
        super("", "agents");
    }

    private AgentsDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public AgentsDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new AgentsDef("", "agents", alias));
    }

}
