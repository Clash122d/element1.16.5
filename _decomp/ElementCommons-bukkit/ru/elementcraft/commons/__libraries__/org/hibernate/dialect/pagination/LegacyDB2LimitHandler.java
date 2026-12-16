// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;

public class LegacyDB2LimitHandler extends AbstractLimitHandler
{
    public static final LegacyDB2LimitHandler INSTANCE;
    
    @Override
    public String processSql(final String sql, final Limit limit) {
        if (AbstractLimitHandler.hasFirstRow(limit)) {
            return "select * from (select row_.*,rownumber() over(order by order of row_) as rownumber_ from (" + sql + this.fetchFirstRows(limit) + ") as row_) as query_ where rownumber_>" + limit.getFirstRow() + " order by rownumber_";
        }
        return this.insertAtEnd(this.fetchFirstRows(limit), sql);
    }
    
    private String fetchFirstRows(final Limit limit) {
        return " fetch first " + this.getMaxOrLimit(limit) + " rows only";
    }
    
    @Override
    public final boolean supportsLimit() {
        return true;
    }
    
    @Override
    public final boolean useMaxForLimit() {
        return true;
    }
    
    @Override
    public final boolean supportsVariableLimit() {
        return false;
    }
    
    static {
        INSTANCE = new LegacyDB2LimitHandler();
    }
}
