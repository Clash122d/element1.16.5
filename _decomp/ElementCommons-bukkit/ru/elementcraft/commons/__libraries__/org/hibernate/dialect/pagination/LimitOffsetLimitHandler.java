// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

public class LimitOffsetLimitHandler extends AbstractSimpleLimitHandler
{
    public static LimitOffsetLimitHandler INSTANCE;
    public static LimitOffsetLimitHandler OFFSET_ONLY_INSTANCE;
    
    @Override
    protected String limitClause(final boolean hasFirstRow) {
        return hasFirstRow ? " limit ? offset ?" : " limit ?";
    }
    
    @Override
    protected String offsetOnlyClause() {
        return " limit 2147483647 offset ?";
    }
    
    @Override
    public final boolean bindLimitParametersInReverseOrder() {
        return true;
    }
    
    @Override
    public boolean supportsOffset() {
        return true;
    }
    
    static {
        LimitOffsetLimitHandler.INSTANCE = new LimitOffsetLimitHandler();
        LimitOffsetLimitHandler.OFFSET_ONLY_INSTANCE = new LimitOffsetLimitHandler() {
            @Override
            protected String offsetOnlyClause() {
                return " offset ?";
            }
        };
    }
}
