// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client;

public interface Column
{
    String getCatalog();
    
    String getSchema();
    
    String getTableAlias();
    
    String getTable();
    
    String getColumnAlias();
    
    String getColumnName();
    
    long getColumnLength();
    
    DataType getType();
    
    byte getDecimals();
    
    boolean isSigned();
    
    int getDisplaySize();
    
    boolean isPrimaryKey();
    
    boolean isAutoIncrement();
    
    boolean hasDefault();
    
    boolean isBinary();
    
    int getFlags();
    
    String getExtTypeName();
}
