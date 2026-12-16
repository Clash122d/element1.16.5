// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

public class TopLimitHandler extends AbstractNoOffsetLimitHandler
{
    public static TopLimitHandler INSTANCE;
    
    public TopLimitHandler(final boolean variableLimit) {
        super(variableLimit);
    }
    
    @Override
    protected String limitClause() {
        return " top ? ";
    }
    
    @Override
    protected String insert(final String limitClause, final String sql) {
        return AbstractLimitHandler.insertAfterDistinct(limitClause, sql);
    }
    
    @Override
    public boolean bindLimitParametersFirst() {
        return true;
    }
    
    static {
        TopLimitHandler.INSTANCE = new TopLimitHandler(true);
    }
}
