// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.cfg;

@Deprecated(since = "6", forRemoval = true)
public interface NamingStrategy
{
    String classToTableName(final String p0);
    
    String propertyToColumnName(final String p0);
    
    String tableName(final String p0);
    
    String columnName(final String p0);
    
    String collectionTableName(final String p0, final String p1, final String p2, final String p3, final String p4);
    
    String joinKeyColumnName(final String p0, final String p1);
    
    String foreignKeyColumnName(final String p0, final String p1, final String p2, final String p3);
    
    String logicalColumnName(final String p0, final String p1);
    
    String logicalCollectionTableName(final String p0, final String p1, final String p2, final String p3);
    
    String logicalCollectionColumnName(final String p0, final String p1, final String p2);
}
