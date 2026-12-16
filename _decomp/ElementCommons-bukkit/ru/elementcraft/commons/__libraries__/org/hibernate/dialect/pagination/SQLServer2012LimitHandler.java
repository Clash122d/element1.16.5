// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

public class SQLServer2012LimitHandler extends OffsetFetchLimitHandler
{
    public static final SQLServer2012LimitHandler INSTANCE;
    
    public SQLServer2012LimitHandler() {
        super(true);
    }
    
    @Override
    void begin(final String sql, final StringBuilder offsetFetch, final boolean hasFirstRow, final boolean hasMaxRows) {
        if (SQLServer2005LimitHandler.Keyword.ORDER_BY.rootOffset(sql) <= 0) {
            offsetFetch.append(" order by ");
            final int from = SQLServer2005LimitHandler.Keyword.FROM.rootOffset(sql);
            if (from > 0) {
                offsetFetch.append("@@version");
            }
            else {
                offsetFetch.append("1");
            }
        }
        if (!hasFirstRow) {
            offsetFetch.append(" offset 0 rows");
        }
    }
    
    static {
        INSTANCE = new SQLServer2012LimitHandler();
    }
}
