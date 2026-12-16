// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.List;

public interface TableDetails
{
    String getTableName();
    
    KeyDetails getKeyDetails();
    
    boolean isIdentifierTable();
    
    @FunctionalInterface
    public interface KeyColumnConsumer
    {
        void consume(final int p0, final KeyColumn p1);
    }
    
    public interface KeyColumn extends SelectableMapping
    {
        String getColumnName();
        
        JdbcMapping getJdbcMapping();
    }
    
    public interface KeyDetails
    {
        int getColumnCount();
        
        List<? extends KeyColumn> getKeyColumns();
        
        KeyColumn getKeyColumn(final int p0);
        
        void forEachKeyColumn(final KeyColumnConsumer p0);
    }
}
