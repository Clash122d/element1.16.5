// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.cfg;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Locale;

@Deprecated
public class DefaultComponentSafeNamingStrategy extends PersistenceStandardNamingStrategy
{
    public static final NamingStrategy INSTANCE;
    
    protected static String addUnderscores(final String name) {
        return name.replace('.', '_').toLowerCase(Locale.ROOT);
    }
    
    @Override
    public String propertyToColumnName(final String propertyName) {
        return addUnderscores(propertyName);
    }
    
    @Override
    public String collectionTableName(final String ownerEntity, final String ownerEntityTable, final String associatedEntity, final String associatedEntityTable, final String propertyName) {
        final String entityTableName = (associatedEntityTable != null) ? associatedEntityTable : addUnderscores(propertyName);
        return this.tableName(ownerEntityTable + "_" + entityTableName);
    }
    
    @Override
    public String foreignKeyColumnName(final String propertyName, final String propertyEntityName, final String propertyTableName, final String referencedColumnName) {
        final String header = (propertyName != null) ? addUnderscores(propertyName) : propertyTableName;
        if (header == null) {
            throw new AssertionFailure("NamingStrategy not properly filled");
        }
        return this.columnName(header + "_" + referencedColumnName);
    }
    
    @Override
    public String logicalColumnName(final String columnName, final String propertyName) {
        return StringHelper.isNotEmpty(columnName) ? columnName : propertyName;
    }
    
    @Override
    public String logicalCollectionTableName(final String tableName, final String ownerEntityTable, final String associatedEntityTable, final String propertyName) {
        if (tableName != null) {
            return tableName;
        }
        final String entityTableName = (associatedEntityTable != null) ? associatedEntityTable : propertyName;
        return ownerEntityTable + "_" + entityTableName;
    }
    
    @Override
    public String logicalCollectionColumnName(final String columnName, final String propertyName, final String referencedColumn) {
        return StringHelper.isNotEmpty(columnName) ? columnName : (propertyName + "_" + referencedColumn);
    }
    
    static {
        INSTANCE = new DefaultComponentSafeNamingStrategy();
    }
}
