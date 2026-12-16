// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.table;

import java.util.Collections;
import java.util.HashMap;
import java.sql.SQLException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class TableInfo<T, ID>
{
    private static final FieldType[] NO_FOREIGN_COLLECTIONS;
    private final DatabaseType databaseType;
    private final Class<T> dataClass;
    private final String schemaName;
    private final String tableName;
    private final FieldType[] fieldTypes;
    private final FieldType[] foreignCollections;
    private final FieldType idField;
    private final boolean foreignAutoCreate;
    private final Map<String, FieldType> fieldNameMap;
    
    public TableInfo(final DatabaseType databaseType, final Class<T> dataClass) throws SQLException {
        this(databaseType, DatabaseTableConfig.fromClass(databaseType, dataClass));
    }
    
    public TableInfo(final DatabaseType databaseType, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        this.databaseType = databaseType;
        this.dataClass = tableConfig.getDataClass();
        this.schemaName = tableConfig.getSchemaName();
        this.tableName = tableConfig.getTableName();
        this.fieldTypes = tableConfig.getFieldTypes(databaseType);
        FieldType findIdFieldType = null;
        boolean foreignAutoCreate = false;
        int foreignCollectionCount = 0;
        final Map<String, FieldType> mutableFieldNameMap = new HashMap<String, FieldType>();
        for (final FieldType fieldType : this.fieldTypes) {
            if (fieldType.isId() || fieldType.isGeneratedId() || fieldType.isGeneratedIdSequence()) {
                if (findIdFieldType != null) {
                    throw new SQLException("More than 1 idField configured for class " + this.dataClass + " (" + findIdFieldType + "," + fieldType + ")");
                }
                findIdFieldType = fieldType;
            }
            if (fieldType.isForeignAutoCreate()) {
                foreignAutoCreate = true;
            }
            if (fieldType.isForeignCollection()) {
                ++foreignCollectionCount;
            }
            mutableFieldNameMap.put(databaseType.downCaseString(fieldType.getColumnName(), true), fieldType);
        }
        this.fieldNameMap = Collections.unmodifiableMap((Map<? extends String, ? extends FieldType>)mutableFieldNameMap);
        this.idField = findIdFieldType;
        this.foreignAutoCreate = foreignAutoCreate;
        if (foreignCollectionCount == 0) {
            this.foreignCollections = TableInfo.NO_FOREIGN_COLLECTIONS;
        }
        else {
            this.foreignCollections = new FieldType[foreignCollectionCount];
            foreignCollectionCount = 0;
            for (final FieldType fieldType : this.fieldTypes) {
                if (fieldType.isForeignCollection()) {
                    this.foreignCollections[foreignCollectionCount] = fieldType;
                    ++foreignCollectionCount;
                }
            }
        }
    }
    
    public Class<T> getDataClass() {
        return this.dataClass;
    }
    
    public String getTableName() {
        return this.tableName;
    }
    
    public String getSchemaName() {
        return this.schemaName;
    }
    
    public FieldType[] getFieldTypes() {
        return this.fieldTypes;
    }
    
    public FieldType getFieldTypeByColumnName(final String columnName) {
        final String downColumnName = this.databaseType.downCaseString(columnName, true);
        final FieldType match = this.fieldNameMap.get(downColumnName);
        if (match != null) {
            return match;
        }
        for (final FieldType fieldType : this.fieldTypes) {
            final String downFieldName = this.databaseType.downCaseString(fieldType.getFieldName(), true);
            if (downFieldName.equals(downColumnName)) {
                final String downFieldColumnName = this.databaseType.downCaseString(fieldType.getColumnName(), true);
                throw new IllegalArgumentException("Unknown column-name '" + downColumnName + "', maybe field-name instead of column-name '" + downFieldColumnName + "' from table '" + this.tableName + "' with columns: " + this.fieldNameMap.keySet());
            }
        }
        throw new IllegalArgumentException("Unknown column-name '" + downColumnName + "' in table '" + this.tableName + "' with columns: " + this.fieldNameMap.keySet());
    }
    
    public FieldType getIdField() {
        return this.idField;
    }
    
    public String objectToString(final T object) {
        final StringBuilder sb = new StringBuilder(64);
        sb.append(object.getClass().getSimpleName());
        for (final FieldType fieldType : this.fieldTypes) {
            sb.append(' ').append(fieldType.getColumnName()).append('=');
            try {
                sb.append(fieldType.extractJavaFieldValue(object));
            }
            catch (final Exception e) {
                throw new IllegalStateException("Could not generate toString of field " + fieldType, e);
            }
        }
        return sb.toString();
    }
    
    public boolean isUpdatable() {
        return this.idField != null && this.fieldTypes.length > 1;
    }
    
    public boolean isForeignAutoCreate() {
        return this.foreignAutoCreate;
    }
    
    public FieldType[] getForeignCollections() {
        return this.foreignCollections;
    }
    
    public boolean hasColumnName(final String columnName) {
        for (final FieldType fieldType : this.fieldTypes) {
            if (fieldType.getColumnName().equals(columnName)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        NO_FOREIGN_COLLECTIONS = new FieldType[0];
    }
}
