// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

public class FetchLimitHandler extends AbstractNoOffsetLimitHandler
{
    public static final FetchLimitHandler INSTANCE;
    
    public FetchLimitHandler(final boolean variableLimit) {
        super(variableLimit);
    }
    
    @Override
    protected String limitClause() {
        return " fetch first ? rows only";
    }
    
    @Override
    protected String insert(final String fetch, final String sql) {
        return this.insertBeforeForUpdate(fetch, sql);
    }
    
    @Override
    public boolean bindLimitParametersFirst() {
        return false;
    }
    
    static {
        INSTANCE = new FetchLimitHandler(false);
    }
}
