// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;

public class OrderBy
{
    private final String columnName;
    private final boolean ascending;
    private final String rawSql;
    private final ArgumentHolder[] orderByArgs;
    private final boolean nullsFirst;
    private final boolean nullsLast;
    
    public OrderBy(final String columnName, final boolean ascending) {
        this(columnName, ascending, null, null, false, false);
    }
    
    public OrderBy(final String columnName, final boolean ascending, final boolean nullsFirst) {
        this(columnName, ascending, null, null, nullsFirst, !nullsFirst);
    }
    
    public OrderBy(final String rawSql, final ArgumentHolder[] orderByArgs) {
        this(null, true, rawSql, orderByArgs, false, false);
    }
    
    private OrderBy(final String columnName, final boolean ascending, final String rawSql, final ArgumentHolder[] orderByArgs, final boolean nullsFirst, final boolean nullsLast) {
        this.columnName = columnName;
        this.ascending = ascending;
        this.rawSql = rawSql;
        this.orderByArgs = orderByArgs;
        this.nullsFirst = nullsFirst;
        this.nullsLast = nullsLast;
    }
    
    public String getColumnName() {
        return this.columnName;
    }
    
    public boolean isAscending() {
        return this.ascending;
    }
    
    public String getRawSql() {
        return this.rawSql;
    }
    
    public ArgumentHolder[] getOrderByArgs() {
        return this.orderByArgs;
    }
    
    public boolean isNullsFirst() {
        return this.nullsFirst;
    }
    
    public boolean isNullsLast() {
        return this.nullsLast;
    }
}
