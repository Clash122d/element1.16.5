// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.cfg;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.io.Serializable;

@Deprecated
public class PersistenceStandardNamingStrategy implements NamingStrategy, Serializable
{
    public static final NamingStrategy INSTANCE;
    
    @Override
    public String classToTableName(final String className) {
        return StringHelper.unqualify(className);
    }
    
    @Override
    public String propertyToColumnName(final String propertyName) {
        return StringHelper.unqualify(propertyName);
    }
    
    @Override
    public String tableName(final String tableName) {
        return tableName;
    }
    
    @Override
    public String columnName(final String columnName) {
        return columnName;
    }
    
    @Override
    public String collectionTableName(final String ownerEntity, final String ownerEntityTable, final String associatedEntity, final String associatedEntityTable, final String propertyName) {
        final String entityTableName = (associatedEntityTable != null) ? associatedEntityTable : StringHelper.unqualify(propertyName);
        return this.tableName(ownerEntityTable + "_" + entityTableName);
    }
    
    @Override
    public String joinKeyColumnName(final String joinedColumn, final String joinedTable) {
        return this.columnName(joinedColumn);
    }
    
    @Override
    public String foreignKeyColumnName(final String propertyName, final String propertyEntityName, final String propertyTableName, final String referencedColumnName) {
        final String header = (propertyName != null) ? StringHelper.unqualify(propertyName) : propertyTableName;
        if (header == null) {
            throw new AssertionFailure("NamingStrategy not properly filled");
        }
        return this.columnName(header + "_" + referencedColumnName);
    }
    
    @Override
    public String logicalColumnName(final String columnName, final String propertyName) {
        return StringHelper.isNotEmpty(columnName) ? columnName : StringHelper.unqualify(propertyName);
    }
    
    @Override
    public String logicalCollectionTableName(final String tableName, final String ownerEntityTable, final String associatedEntityTable, final String propertyName) {
        if (tableName != null) {
            return tableName;
        }
        final String entityTableName = (associatedEntityTable != null) ? associatedEntityTable : StringHelper.unqualify(propertyName);
        return ownerEntityTable + "_" + entityTableName;
    }
    
    @Override
    public String logicalCollectionColumnName(final String columnName, final String propertyName, final String referencedColumn) {
        return StringHelper.isNotEmpty(columnName) ? columnName : (StringHelper.unqualify(propertyName) + "_" + referencedColumn);
    }
    
    static {
        INSTANCE = new PersistenceStandardNamingStrategy();
    }
}
