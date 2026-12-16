// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

public class ColumnNameOrRawSql
{
    private final String columnName;
    private final String rawSql;
    
    public static ColumnNameOrRawSql withColumnName(final String columnName) {
        return new ColumnNameOrRawSql(columnName, null);
    }
    
    public static ColumnNameOrRawSql withRawSql(final String rawSql) {
        return new ColumnNameOrRawSql(null, rawSql);
    }
    
    private ColumnNameOrRawSql(final String columnName, final String rawSql) {
        this.columnName = columnName;
        this.rawSql = rawSql;
    }
    
    public String getColumnName() {
        return this.columnName;
    }
    
    public String getRawSql() {
        return this.rawSql;
    }
    
    @Override
    public String toString() {
        if (this.rawSql == null) {
            return this.columnName;
        }
        return this.rawSql;
    }
}
