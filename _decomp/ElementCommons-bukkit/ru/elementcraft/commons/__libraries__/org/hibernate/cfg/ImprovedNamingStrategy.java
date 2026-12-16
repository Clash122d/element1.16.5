// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.cfg;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.io.Serializable;

@Deprecated
public class ImprovedNamingStrategy implements NamingStrategy, Serializable
{
    public static final NamingStrategy INSTANCE;
    
    @Override
    public String classToTableName(final String className) {
        return addUnderscores(StringHelper.unqualify(className));
    }
    
    @Override
    public String propertyToColumnName(final String propertyName) {
        return addUnderscores(StringHelper.unqualify(propertyName));
    }
    
    @Override
    public String tableName(final String tableName) {
        return addUnderscores(tableName);
    }
    
    @Override
    public String columnName(final String columnName) {
        return addUnderscores(columnName);
    }
    
    protected static String addUnderscores(final String name) {
        final StringBuilder buf = new StringBuilder(name.replace('.', '_'));
        for (int i = 1; i < buf.length() - 1; ++i) {
            if (Character.isLowerCase(buf.charAt()) && Character.isUpperCase(buf.charAt()) && Character.isLowerCase(buf.charAt())) {
                buf.insert(i++, '_');
            }
        }
        return buf.toString().toLowerCase(Locale.ROOT);
    }
    
    @Override
    public String collectionTableName(final String ownerEntity, final String ownerEntityTable, final String associatedEntity, final String associatedEntityTable, final String propertyName) {
        return this.tableName(ownerEntityTable + "_" + this.propertyToColumnName(propertyName));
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
        return this.columnName(header);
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
        INSTANCE = new ImprovedNamingStrategy();
    }
}
