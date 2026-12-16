// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

public class LegacyHSQLLimitHandler extends AbstractSimpleLimitHandler
{
    public static LegacyHSQLLimitHandler INSTANCE;
    
    @Override
    protected String limitClause(final boolean hasFirstRow) {
        return hasFirstRow ? " limit ? ?" : " top ?";
    }
    
    @Override
    protected String insert(final String limitOrTop, final String sql) {
        return AbstractLimitHandler.insertAfterSelect(limitOrTop, sql);
    }
    
    @Override
    public final boolean bindLimitParametersFirst() {
        return true;
    }
    
    static {
        LegacyHSQLLimitHandler.INSTANCE = new LegacyHSQLLimitHandler();
    }
}
