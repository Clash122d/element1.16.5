// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.VoidType;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTableConfig;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.JavaxPersistenceConfigurer;

public class DatabaseFieldConfig
{
    public static final Class<? extends DataPersister> DEFAULT_PERSISTER_CLASS;
    public static final DataType DEFAULT_DATA_TYPE;
    public static final boolean DEFAULT_CAN_BE_NULL = true;
    public static final boolean DEFAULT_FOREIGN_COLLECTION_ORDER_ASCENDING = true;
    public static final boolean DEFAULT_PERSISTED = true;
    public static final int NO_MAX_FOREIGN_AUTO_REFRESH_LEVEL_SPECIFIED = -1;
    public static final int DEFAULT_MAX_EAGER_FOREIGN_COLLECTION_LEVEL = 1;
    private static JavaxPersistenceConfigurer javaxPersistenceConfigurer;
    private String fieldName;
    private String columnName;
    private DataType dataType;
    private DataPersister dataPersister;
    private String defaultValue;
    private int width;
    private boolean canBeNull;
    private boolean id;
    private boolean generatedId;
    private String generatedIdSequence;
    private boolean foreign;
    private DatabaseTableConfig<?> foreignTableConfig;
    private boolean useGetSet;
    private Enum<?> unknownEnumValue;
    private boolean throwIfNull;
    private boolean persisted;
    private String format;
    private boolean unique;
    private boolean uniqueCombo;
    private boolean index;
    private String indexName;
    private boolean uniqueIndex;
    private String uniqueIndexName;
    private boolean foreignAutoRefresh;
    private int maxForeignAutoRefreshLevel;
    private Class<? extends DataPersister> persisterClass;
    private boolean allowGeneratedIdInsert;
    private String columnDefinition;
    private boolean foreignAutoCreate;
    private boolean version;
    private String foreignColumnName;
    private boolean readOnly;
    private boolean foreignCollection;
    private boolean foreignCollectionEager;
    private int foreignCollectionMaxEagerLevel;
    private String foreignCollectionColumnName;
    private String foreignCollectionOrderColumnName;
    private boolean foreignCollectionOrderAscending;
    private String foreignCollectionForeignFieldName;
    private String fullColumnDefinition;
    private boolean javaxEntity;
    
    public DatabaseFieldConfig() {
        this.dataType = DatabaseFieldConfig.DEFAULT_DATA_TYPE;
        this.canBeNull = true;
        this.persisted = true;
        this.maxForeignAutoRefreshLevel = -1;
        this.persisterClass = DatabaseFieldConfig.DEFAULT_PERSISTER_CLASS;
        this.foreignCollectionMaxEagerLevel = 1;
        this.foreignCollectionOrderAscending = true;
    }
    
    public DatabaseFieldConfig(final String fieldName) {
        this.dataType = DatabaseFieldConfig.DEFAULT_DATA_TYPE;
        this.canBeNull = true;
        this.persisted = true;
        this.maxForeignAutoRefreshLevel = -1;
        this.persisterClass = DatabaseFieldConfig.DEFAULT_PERSISTER_CLASS;
        this.foreignCollectionMaxEagerLevel = 1;
        this.foreignCollectionOrderAscending = true;
        this.fieldName = fieldName;
    }
    
    public DatabaseFieldConfig(final String fieldName, final String columnName, final DataType dataType, final String defaultValue, final int width, final boolean canBeNull, final boolean id, final boolean generatedId, final String generatedIdSequence, final boolean foreign, final DatabaseTableConfig<?> foreignTableConfig, final boolean useGetSet, final Enum<?> unknownEnumValue, final boolean throwIfNull, final String format, final boolean unique, final String indexName, final String uniqueIndexName, final boolean autoRefresh, final int maxForeignAutoRefreshLevel, final int maxForeignCollectionLevel) {
        this.dataType = DatabaseFieldConfig.DEFAULT_DATA_TYPE;
        this.canBeNull = true;
        this.persisted = true;
        this.maxForeignAutoRefreshLevel = -1;
        this.persisterClass = DatabaseFieldConfig.DEFAULT_PERSISTER_CLASS;
        this.foreignCollectionMaxEagerLevel = 1;
        this.foreignCollectionOrderAscending = true;
        this.fieldName = fieldName;
        this.columnName = columnName;
        this.dataType = dataType;
        this.defaultValue = defaultValue;
        this.width = width;
        this.canBeNull = canBeNull;
        this.id = id;
        this.generatedId = generatedId;
        this.generatedIdSequence = generatedIdSequence;
        this.foreign = foreign;
        this.foreignTableConfig = foreignTableConfig;
        this.useGetSet = useGetSet;
        this.unknownEnumValue = unknownEnumValue;
        this.throwIfNull = throwIfNull;
        this.format = format;
        this.unique = unique;
        this.indexName = indexName;
        this.uniqueIndexName = uniqueIndexName;
        this.foreignAutoRefresh = autoRefresh;
        this.maxForeignAutoRefreshLevel = maxForeignAutoRefreshLevel;
        this.foreignCollectionMaxEagerLevel = maxForeignCollectionLevel;
    }
    
    public String getFieldName() {
        return this.fieldName;
    }
    
    public void setFieldName(final String fieldName) {
        this.fieldName = fieldName;
    }
    
    public String getColumnName() {
        return this.columnName;
    }
    
    public void setColumnName(final String columnName) {
        this.columnName = columnName;
    }
    
    public DataType getDataType() {
        return this.dataType;
    }
    
    public void setDataType(final DataType dataType) {
        this.dataType = dataType;
    }
    
    public DataPersister getDataPersister() {
        if (this.dataPersister == null) {
            return this.dataType.getDataPersister();
        }
        return this.dataPersister;
    }
    
    public void setDataPersister(final DataPersister dataPersister) {
        this.dataPersister = dataPersister;
    }
    
    public String getDefaultValue() {
        return this.defaultValue;
    }
    
    public void setDefaultValue(final String defaultValue) {
        this.defaultValue = defaultValue;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public void setWidth(final int width) {
        this.width = width;
    }
    
    public boolean isCanBeNull() {
        return this.canBeNull;
    }
    
    public void setCanBeNull(final boolean canBeNull) {
        this.canBeNull = canBeNull;
    }
    
    public boolean isId() {
        return this.id;
    }
    
    public void setId(final boolean id) {
        this.id = id;
    }
    
    public boolean isGeneratedId() {
        return this.generatedId;
    }
    
    public void setGeneratedId(final boolean generatedId) {
        this.generatedId = generatedId;
    }
    
    public String getGeneratedIdSequence() {
        return this.generatedIdSequence;
    }
    
    public void setGeneratedIdSequence(final String generatedIdSequence) {
        this.generatedIdSequence = generatedIdSequence;
    }
    
    public boolean isForeign() {
        return this.foreign;
    }
    
    public void setForeign(final boolean foreign) {
        this.foreign = foreign;
    }
    
    public DatabaseTableConfig<?> getForeignTableConfig() {
        return this.foreignTableConfig;
    }
    
    public void setForeignTableConfig(final DatabaseTableConfig<?> foreignTableConfig) {
        this.foreignTableConfig = foreignTableConfig;
    }
    
    public boolean isUseGetSet() {
        return this.useGetSet;
    }
    
    public void setUseGetSet(final boolean useGetSet) {
        this.useGetSet = useGetSet;
    }
    
    public Enum<?> getUnknownEnumValue() {
        return this.unknownEnumValue;
    }
    
    public void setUnknownEnumValue(final Enum<?> unknownEnumValue) {
        this.unknownEnumValue = unknownEnumValue;
    }
    
    public boolean isThrowIfNull() {
        return this.throwIfNull;
    }
    
    public void setThrowIfNull(final boolean throwIfNull) {
        this.throwIfNull = throwIfNull;
    }
    
    public boolean isPersisted() {
        return this.persisted;
    }
    
    public void setPersisted(final boolean persisted) {
        this.persisted = persisted;
    }
    
    public String getFormat() {
        return this.format;
    }
    
    public void setFormat(final String format) {
        this.format = format;
    }
    
    public boolean isUnique() {
        return this.unique;
    }
    
    public void setUnique(final boolean unique) {
        this.unique = unique;
    }
    
    public boolean isUniqueCombo() {
        return this.uniqueCombo;
    }
    
    public void setUniqueCombo(final boolean uniqueCombo) {
        this.uniqueCombo = uniqueCombo;
    }
    
    public boolean isIndex() {
        return this.index;
    }
    
    public void setIndex(final boolean index) {
        this.index = index;
    }
    
    public String getIndexName(final String tableName) {
        if (this.index && this.indexName == null) {
            this.indexName = this.findIndexName(tableName);
        }
        return this.indexName;
    }
    
    public void setIndexName(final String indexName) {
        this.indexName = indexName;
    }
    
    public boolean isUniqueIndex() {
        return this.uniqueIndex;
    }
    
    public void setUniqueIndex(final boolean uniqueIndex) {
        this.uniqueIndex = uniqueIndex;
    }
    
    public String getUniqueIndexName(final String tableName) {
        if (this.uniqueIndex && this.uniqueIndexName == null) {
            this.uniqueIndexName = this.findIndexName(tableName);
        }
        return this.uniqueIndexName;
    }
    
    public void setUniqueIndexName(final String uniqueIndexName) {
        this.uniqueIndexName = uniqueIndexName;
    }
    
    public void setForeignAutoRefresh(final boolean foreignAutoRefresh) {
        this.foreignAutoRefresh = foreignAutoRefresh;
    }
    
    public boolean isForeignAutoRefresh() {
        return this.foreignAutoRefresh;
    }
    
    public int getMaxForeignAutoRefreshLevel() {
        if (this.foreignAutoRefresh) {
            return this.maxForeignAutoRefreshLevel;
        }
        return -1;
    }
    
    public void setMaxForeignAutoRefreshLevel(final int maxForeignLevel) {
        this.maxForeignAutoRefreshLevel = maxForeignLevel;
    }
    
    public boolean isForeignCollection() {
        return this.foreignCollection;
    }
    
    public void setForeignCollection(final boolean foreignCollection) {
        this.foreignCollection = foreignCollection;
    }
    
    public boolean isForeignCollectionEager() {
        return this.foreignCollectionEager;
    }
    
    public void setForeignCollectionEager(final boolean foreignCollectionEager) {
        this.foreignCollectionEager = foreignCollectionEager;
    }
    
    public int getForeignCollectionMaxEagerLevel() {
        return this.foreignCollectionMaxEagerLevel;
    }
    
    public void setForeignCollectionMaxEagerLevel(final int foreignCollectionMaxEagerLevel) {
        this.foreignCollectionMaxEagerLevel = foreignCollectionMaxEagerLevel;
    }
    
    public String getForeignCollectionColumnName() {
        return this.foreignCollectionColumnName;
    }
    
    public void setForeignCollectionColumnName(final String foreignCollectionColumn) {
        this.foreignCollectionColumnName = foreignCollectionColumn;
    }
    
    public String getForeignCollectionOrderColumnName() {
        return this.foreignCollectionOrderColumnName;
    }
    
    public void setForeignCollectionOrderColumnName(final String foreignCollectionOrderColumn) {
        this.foreignCollectionOrderColumnName = foreignCollectionOrderColumn;
    }
    
    public boolean isForeignCollectionOrderAscending() {
        return this.foreignCollectionOrderAscending;
    }
    
    public void setForeignCollectionOrderAscending(final boolean foreignCollectionOrderAscending) {
        this.foreignCollectionOrderAscending = foreignCollectionOrderAscending;
    }
    
    public String getForeignCollectionForeignFieldName() {
        return this.foreignCollectionForeignFieldName;
    }
    
    public void setForeignCollectionForeignFieldName(final String foreignCollectionForeignFieldName) {
        this.foreignCollectionForeignFieldName = foreignCollectionForeignFieldName;
    }
    
    public Class<? extends DataPersister> getPersisterClass() {
        return this.persisterClass;
    }
    
    public void setPersisterClass(final Class<? extends DataPersister> persisterClass) {
        this.persisterClass = persisterClass;
    }
    
    public boolean isAllowGeneratedIdInsert() {
        return this.allowGeneratedIdInsert;
    }
    
    public void setAllowGeneratedIdInsert(final boolean allowGeneratedIdInsert) {
        this.allowGeneratedIdInsert = allowGeneratedIdInsert;
    }
    
    public String getColumnDefinition() {
        return this.columnDefinition;
    }
    
    public void setColumnDefinition(final String columnDefinition) {
        this.columnDefinition = columnDefinition;
    }
    
    public String getFullColumnDefinition() {
        return this.fullColumnDefinition;
    }
    
    public void setFullColumnDefinition(final String fullColumnDefinition) {
        this.fullColumnDefinition = fullColumnDefinition;
    }
    
    public boolean isForeignAutoCreate() {
        return this.foreignAutoCreate;
    }
    
    public void setForeignAutoCreate(final boolean foreignAutoCreate) {
        this.foreignAutoCreate = foreignAutoCreate;
    }
    
    public boolean isVersion() {
        return this.version;
    }
    
    public void setVersion(final boolean version) {
        this.version = version;
    }
    
    public String getForeignColumnName() {
        return this.foreignColumnName;
    }
    
    public void setForeignColumnName(final String foreignColumnName) {
        this.foreignColumnName = foreignColumnName;
    }
    
    public boolean isReadOnly() {
        return this.readOnly;
    }
    
    public void setReadOnly(final boolean readOnly) {
        this.readOnly = readOnly;
    }
    
    public boolean isJavaxEntity() {
        return this.javaxEntity;
    }
    
    public void setJavaxEntity(final boolean javaxEntity) {
        this.javaxEntity = javaxEntity;
    }
    
    public static DatabaseFieldConfig fromField(final DatabaseType databaseType, final String tableName, final Field field) throws SQLException {
        final DatabaseField databaseField = field.getAnnotation(DatabaseField.class);
        if (databaseField != null) {
            if (databaseField.persisted()) {
                return fromDatabaseField(databaseType, tableName, field, databaseField);
            }
            return null;
        }
        else {
            final ForeignCollectionField foreignCollection = field.getAnnotation(ForeignCollectionField.class);
            if (foreignCollection != null) {
                return fromForeignCollection(databaseType, field, foreignCollection);
            }
            if (DatabaseFieldConfig.javaxPersistenceConfigurer == null) {
                return null;
            }
            return DatabaseFieldConfig.javaxPersistenceConfigurer.createFieldConfig(databaseType, field);
        }
    }
    
    public static Method findGetMethod(final Field field, final DatabaseType databaseType, final boolean throwExceptions) throws IllegalArgumentException {
        final Method fieldGetMethod = findMethodFromNames(field, true, throwExceptions, methodFromField(field, "get", databaseType, true), methodFromField(field, "get", databaseType, false), methodFromField(field, "is", databaseType, true), methodFromField(field, "is", databaseType, false));
        if (fieldGetMethod == null) {
            return null;
        }
        if (fieldGetMethod.getReturnType() == field.getType()) {
            return fieldGetMethod;
        }
        if (throwExceptions) {
            throw new IllegalArgumentException("Return type of get method " + fieldGetMethod.getName() + " does not return " + field.getType());
        }
        return null;
    }
    
    public static Method findSetMethod(final Field field, final DatabaseType databaseType, final boolean throwExceptions) throws IllegalArgumentException {
        final Method fieldSetMethod = findMethodFromNames(field, false, throwExceptions, methodFromField(field, "set", databaseType, true), methodFromField(field, "set", databaseType, false));
        if (fieldSetMethod == null) {
            return null;
        }
        if (fieldSetMethod.getReturnType() == Void.TYPE) {
            return fieldSetMethod;
        }
        if (throwExceptions) {
            throw new IllegalArgumentException("Return type of set method " + fieldSetMethod.getName() + " returns " + fieldSetMethod.getReturnType() + " instead of void");
        }
        return null;
    }
    
    public static DatabaseFieldConfig fromDatabaseField(final DatabaseType databaseType, final String tableName, final Field field, final DatabaseField databaseField) {
        final DatabaseFieldConfig config = new DatabaseFieldConfig();
        config.fieldName = field.getName();
        if (databaseType.isEntityNamesMustBeUpCase()) {
            config.fieldName = databaseType.upCaseEntityName(config.fieldName);
        }
        config.columnName = valueIfNotBlank(databaseField.columnName());
        config.dataType = databaseField.dataType();
        final String defaultValue = databaseField.defaultValue();
        if (!defaultValue.equals("__ormlite__ no default value string was specified")) {
            config.defaultValue = defaultValue;
        }
        config.width = databaseField.width();
        config.canBeNull = databaseField.canBeNull();
        config.id = databaseField.id();
        config.generatedId = databaseField.generatedId();
        config.generatedIdSequence = valueIfNotBlank(databaseField.generatedIdSequence());
        config.foreign = databaseField.foreign();
        config.useGetSet = databaseField.useGetSet();
        config.unknownEnumValue = findMatchingEnumVal(field, databaseField.unknownEnumName());
        config.throwIfNull = databaseField.throwIfNull();
        config.format = valueIfNotBlank(databaseField.format());
        config.unique = databaseField.unique();
        config.uniqueCombo = databaseField.uniqueCombo();
        config.index = databaseField.index();
        config.indexName = valueIfNotBlank(databaseField.indexName());
        config.uniqueIndex = databaseField.uniqueIndex();
        config.uniqueIndexName = valueIfNotBlank(databaseField.uniqueIndexName());
        config.foreignAutoRefresh = databaseField.foreignAutoRefresh();
        if (config.foreignAutoRefresh || databaseField.maxForeignAutoRefreshLevel() != 2) {
            config.maxForeignAutoRefreshLevel = databaseField.maxForeignAutoRefreshLevel();
        }
        else {
            config.maxForeignAutoRefreshLevel = -1;
        }
        config.persisterClass = databaseField.persisterClass();
        config.allowGeneratedIdInsert = databaseField.allowGeneratedIdInsert();
        config.columnDefinition = valueIfNotBlank(databaseField.columnDefinition());
        config.foreignAutoCreate = databaseField.foreignAutoCreate();
        config.version = databaseField.version();
        config.foreignColumnName = valueIfNotBlank(databaseField.foreignColumnName());
        config.readOnly = databaseField.readOnly();
        config.fullColumnDefinition = valueIfNotBlank(databaseField.fullColumnDefinition());
        return config;
    }
    
    public void postProcess() {
        if (this.foreignColumnName != null) {
            this.foreignAutoRefresh = true;
        }
        if (this.foreignAutoRefresh && this.maxForeignAutoRefreshLevel == -1) {
            this.maxForeignAutoRefreshLevel = 2;
        }
    }
    
    public static Enum<?> findMatchingEnumVal(final Field field, final String unknownEnumName) {
        if (unknownEnumName == null || unknownEnumName.length() == 0) {
            return null;
        }
        for (final Enum<?> enumVal : (Enum[])field.getType().getEnumConstants()) {
            if (enumVal.name().equals(unknownEnumName)) {
                return enumVal;
            }
        }
        throw new IllegalArgumentException("Unknwown enum unknown name " + unknownEnumName + " for field " + field);
    }
    
    private static DatabaseFieldConfig fromForeignCollection(final DatabaseType databaseType, final Field field, final ForeignCollectionField foreignCollection) {
        final DatabaseFieldConfig config = new DatabaseFieldConfig();
        config.fieldName = field.getName();
        if (foreignCollection.columnName().length() > 0) {
            config.columnName = foreignCollection.columnName();
        }
        config.foreignCollection = true;
        config.foreignCollectionEager = foreignCollection.eager();
        config.foreignCollectionMaxEagerLevel = foreignCollection.maxEagerLevel();
        config.foreignCollectionOrderColumnName = valueIfNotBlank(foreignCollection.orderColumnName());
        config.foreignCollectionOrderAscending = foreignCollection.orderAscending();
        config.foreignCollectionColumnName = valueIfNotBlank(foreignCollection.columnName());
        config.foreignCollectionForeignFieldName = valueIfNotBlank(foreignCollection.foreignFieldName());
        return config;
    }
    
    private String findIndexName(final String tableName) {
        if (this.columnName == null) {
            return tableName + "_" + this.fieldName + "_idx";
        }
        return tableName + "_" + this.columnName + "_idx";
    }
    
    private static String valueIfNotBlank(final String newValue) {
        if (newValue == null || newValue.length() == 0) {
            return null;
        }
        return newValue;
    }
    
    private static Method findMethodFromNames(final Field field, final boolean isGetMethod, final boolean throwExceptions, final String... methodNames) {
        NoSuchMethodException firstException = null;
        final int length = methodNames.length;
        int i = 0;
        while (i < length) {
            final String methodName = methodNames[i];
            try {
                if (isGetMethod) {
                    return field.getDeclaringClass().getMethod(methodName, (Class<?>[])new Class[0]);
                }
                return field.getDeclaringClass().getMethod(methodName, field.getType());
            }
            catch (final NoSuchMethodException nsme) {
                if (firstException == null) {
                    firstException = nsme;
                }
                ++i;
                continue;
            }
            break;
        }
        if (throwExceptions) {
            throw new IllegalArgumentException("Could not find appropriate " + (isGetMethod ? "get" : "set") + " method for " + field, firstException);
        }
        return null;
    }
    
    private static String methodFromField(final Field field, final String prefix, final DatabaseType databaseType, final boolean forceEnglish) {
        final String name = field.getName();
        String start = name.substring(0, 1);
        start = databaseType.upCaseString(start, forceEnglish);
        final StringBuilder sb = new StringBuilder();
        sb.append(prefix);
        sb.append(start);
        sb.append(name, 1, name.length());
        return sb.toString();
    }
    
    static {
        DEFAULT_PERSISTER_CLASS = VoidType.class;
        DEFAULT_DATA_TYPE = DataType.UNKNOWN;
        try {
            Class.forName("javax.persistence.Entity");
            final Class<?> clazz = Class.forName("ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.JavaxPersistenceImpl");
            DatabaseFieldConfig.javaxPersistenceConfigurer = (JavaxPersistenceConfigurer)clazz.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Exception e) {
            DatabaseFieldConfig.javaxPersistenceConfigurer = null;
        }
    }
}
