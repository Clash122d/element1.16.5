// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

public class DB2LimitHandler extends OffsetFetchLimitHandler
{
    public static final DB2LimitHandler INSTANCE;
    
    public DB2LimitHandler() {
        super(true);
    }
    
    @Override
    String insert(final String offsetFetch, final String sql) {
        return super.insertAtEnd(offsetFetch, sql);
    }
    
    static {
        INSTANCE = new DB2LimitHandler();
    }
}
