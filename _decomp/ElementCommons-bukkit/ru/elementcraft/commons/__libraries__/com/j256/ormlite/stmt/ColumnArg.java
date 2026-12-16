// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

public class ColumnArg
{
    private final String tableName;
    private final String columnName;
    
    public ColumnArg(final String columnName) {
        this.tableName = null;
        this.columnName = columnName;
    }
    
    public ColumnArg(final String tableName, final String columnName) {
        this.tableName = tableName;
        this.columnName = columnName;
    }
    
    public String getTableName() {
        return this.tableName;
    }
    
    public String getColumnName() {
        return this.columnName;
    }
}
