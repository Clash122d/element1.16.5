// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.table;

import java.util.Iterator;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DatabaseField;
import java.util.ArrayList;
import java.util.Locale;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DatabaseFieldConfig;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.JavaxPersistenceConfigurer;

public class DatabaseTableConfig<T>
{
    private static JavaxPersistenceConfigurer javaxPersistenceConfigurer;
    private DatabaseType databaseType;
    private Class<T> dataClass;
    private String tableName;
    private String schemaName;
    private List<DatabaseFieldConfig> fieldConfigs;
    private FieldType[] fieldTypes;
    
    public DatabaseTableConfig() {
    }
    
    public DatabaseTableConfig(final DatabaseType databaseType, final Class<T> dataClass, final List<DatabaseFieldConfig> fieldConfigs) {
        this(dataClass, extractSchemaName(dataClass), extractTableName(databaseType, dataClass), fieldConfigs);
    }
    
    public DatabaseTableConfig(final Class<T> dataClass, final String tableName, final List<DatabaseFieldConfig> fieldConfigs) {
        this.dataClass = dataClass;
        this.schemaName = null;
        this.tableName = tableName;
        this.fieldConfigs = fieldConfigs;
    }
    
    public DatabaseTableConfig(final Class<T> dataClass, final String schemaName, final String tableName, final List<DatabaseFieldConfig> fieldConfigs) {
        this.dataClass = dataClass;
        this.schemaName = schemaName;
        this.tableName = tableName;
        this.fieldConfigs = fieldConfigs;
    }
    
    private DatabaseTableConfig(final DatabaseType databaseType, final Class<T> dataClass, final String schemaName, final String tableName, final FieldType[] fieldTypes) {
        this.databaseType = databaseType;
        this.dataClass = dataClass;
        this.schemaName = schemaName;
        this.tableName = tableName;
        this.fieldTypes = fieldTypes;
    }
    
    public void initialize() {
        if (this.dataClass == null) {
            throw new IllegalStateException("dataClass was never set on " + this.getClass().getSimpleName());
        }
        if (this.tableName == null) {
            this.tableName = extractTableName(this.databaseType, this.dataClass);
        }
    }
    
    public void setDatabaseType(final DatabaseType databaseType) {
        this.databaseType = databaseType;
    }
    
    public Class<T> getDataClass() {
        return this.dataClass;
    }
    
    public void setDataClass(final Class<T> dataClass) {
        this.dataClass = dataClass;
    }
    
    public String getTableName() {
        return this.tableName;
    }
    
    public String getSchemaName() {
        return this.schemaName;
    }
    
    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }
    
    public void setSchemaName(final String schemaName) {
        this.schemaName = schemaName;
    }
    
    public void setFieldConfigs(final List<DatabaseFieldConfig> fieldConfigs) {
        this.fieldConfigs = fieldConfigs;
    }
    
    public void extractFieldTypes(final DatabaseType databaseType) throws SQLException {
        if (this.fieldTypes == null) {
            if (this.fieldConfigs == null) {
                this.fieldTypes = extractFieldTypes(databaseType, this.dataClass, this.tableName);
            }
            else {
                this.fieldTypes = this.convertFieldConfigs(databaseType, this.tableName, this.fieldConfigs);
            }
        }
    }
    
    public FieldType[] getFieldTypes(final DatabaseType databaseType) throws SQLException {
        if (this.fieldTypes == null) {
            throw new SQLException("Field types have not been extracted in table config");
        }
        return this.fieldTypes;
    }
    
    public List<DatabaseFieldConfig> getFieldConfigs() {
        return this.fieldConfigs;
    }
    
    public static <T> DatabaseTableConfig<T> fromClass(final DatabaseType databaseType, final Class<T> clazz) throws SQLException {
        String tableName = extractTableName(databaseType, clazz);
        String schemaName = extractSchemaName(clazz);
        if (databaseType.isEntityNamesMustBeUpCase()) {
            tableName = databaseType.upCaseEntityName(tableName);
            if (schemaName != null) {
                schemaName = databaseType.upCaseEntityName(schemaName);
            }
        }
        return new DatabaseTableConfig<T>(databaseType, clazz, schemaName, tableName, extractFieldTypes(databaseType, clazz, tableName));
    }
    
    public static <T> String extractTableName(final DatabaseType databaseType, final Class<T> clazz) {
        final DatabaseTable databaseTable = clazz.getAnnotation(DatabaseTable.class);
        String name = null;
        if (databaseTable != null && databaseTable.tableName() != null && databaseTable.tableName().length() > 0) {
            name = databaseTable.tableName();
        }
        if (name == null && DatabaseTableConfig.javaxPersistenceConfigurer != null) {
            name = DatabaseTableConfig.javaxPersistenceConfigurer.getEntityName(clazz);
        }
        if (name == null) {
            if (databaseType == null) {
                name = clazz.getSimpleName().toLowerCase(Locale.ENGLISH);
            }
            else {
                name = databaseType.downCaseString(clazz.getSimpleName(), true);
            }
        }
        return name;
    }
    
    public static <T> String extractSchemaName(final Class<T> clazz) {
        final DatabaseTable databaseTable = clazz.getAnnotation(DatabaseTable.class);
        if (databaseTable != null && databaseTable.schemaName().length() > 0) {
            return databaseTable.schemaName();
        }
        return null;
    }
    
    private static <T> FieldType[] extractFieldTypes(final DatabaseType databaseType, final Class<T> clazz, final String tableName) throws SQLException {
        final List<FieldType> fieldTypes = new ArrayList<FieldType>();
        for (Class<?> classWalk = clazz; classWalk != null; classWalk = classWalk.getSuperclass()) {
            for (final Field field : classWalk.getDeclaredFields()) {
                final FieldType fieldType = FieldType.createFieldType(databaseType, tableName, field, clazz);
                if (fieldType != null) {
                    fieldTypes.add(fieldType);
                }
            }
        }
        if (fieldTypes.isEmpty()) {
            throw new IllegalArgumentException("No fields have a " + DatabaseField.class.getSimpleName() + " annotation in " + clazz);
        }
        return fieldTypes.toArray(new FieldType[fieldTypes.size()]);
    }
    
    private FieldType[] convertFieldConfigs(final DatabaseType databaseType, final String tableName, final List<DatabaseFieldConfig> fieldConfigs) throws SQLException {
        final List<FieldType> fieldTypes = new ArrayList<FieldType>();
        for (final DatabaseFieldConfig fieldConfig : fieldConfigs) {
            FieldType fieldType = null;
            for (Class<?> classWalk = this.dataClass; classWalk != null; classWalk = classWalk.getSuperclass()) {
                Field field;
                try {
                    field = classWalk.getDeclaredField(fieldConfig.getFieldName());
                }
                catch (final NoSuchFieldException e) {
                    continue;
                }
                if (field != null) {
                    fieldType = new FieldType(databaseType, tableName, field, fieldConfig, this.dataClass);
                    break;
                }
            }
            if (fieldType == null) {
                throw new SQLException("Could not find declared field with name '" + fieldConfig.getFieldName() + "' for " + this.dataClass);
            }
            fieldTypes.add(fieldType);
        }
        if (fieldTypes.isEmpty()) {
            throw new SQLException("No fields were configured for class " + this.dataClass);
        }
        return fieldTypes.toArray(new FieldType[fieldTypes.size()]);
    }
    
    static {
        try {
            Class.forName("javax.persistence.Entity");
            final Class<?> clazz = Class.forName("ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.JavaxPersistenceImpl");
            DatabaseTableConfig.javaxPersistenceConfigurer = (JavaxPersistenceConfigurer)clazz.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Exception e) {
            DatabaseTableConfig.javaxPersistenceConfigurer = null;
        }
    }
}
