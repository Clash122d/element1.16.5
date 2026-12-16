// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field;

import java.io.BufferedWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.io.BufferedReader;

public class DatabaseFieldConfigLoader
{
    private static final String CONFIG_FILE_START_MARKER = "# --field-start--";
    private static final String CONFIG_FILE_END_MARKER = "# --field-end--";
    private static final int DEFAULT_MAX_EAGER_FOREIGN_COLLECTION_LEVEL = 1;
    private static final DataType DEFAULT_DATA_TYPE;
    private static final DataPersister DEFAULT_DATA_PERSISTER;
    private static final String FIELD_NAME_FIELD_NAME = "fieldName";
    private static final String FIELD_NAME_COLUMN_NAME = "columnName";
    private static final String FIELD_NAME_DATA_TYPE = "dataType";
    private static final String FIELD_NAME_DATA_PERSISTER = "dataPersister";
    private static final String FIELD_NAME_DEFAULT_VALUE = "defaultValue";
    private static final String FIELD_NAME_WIDTH = "width";
    private static final String FIELD_NAME_CAN_BE_NULL = "canBeNull";
    private static final String FIELD_NAME_ID = "id";
    private static final String FIELD_NAME_GENERATED_ID = "generatedId";
    private static final String FIELD_NAME_GENERATED_ID_SEQUENCE = "generatedIdSequence";
    private static final String FIELD_NAME_FOREIGN = "foreign";
    private static final String FIELD_NAME_USE_GET_SET = "useGetSet";
    private static final String FIELD_NAME_UNKNOWN_ENUM_VALUE = "unknownEnumValue";
    private static final String FIELD_NAME_PERSISTED = "persisted";
    private static final String FIELD_NAME_THROW_IF_NULL = "throwIfNull";
    private static final String FIELD_NAME_FORMAT = "format";
    private static final String FIELD_NAME_UNIQUE = "unique";
    private static final String FIELD_NAME_UNIQUE_COMBO = "uniqueCombo";
    private static final String FIELD_NAME_INDEX = "index";
    private static final String FIELD_NAME_INDEX_NAME = "indexName";
    private static final String FIELD_NAME_UNIQUE_INDEX = "uniqueIndex";
    private static final String FIELD_NAME_UNIQUE_INDEX_NAME = "uniqueIndexName";
    private static final String FIELD_NAME_FOREIGN_AUTO_REFRESH = "foreignAutoRefresh";
    private static final String FIELD_NAME_MAX_FOREIGN_AUTO_REFRESH_LEVEL = "maxForeignAutoRefreshLevel";
    private static final String FIELD_NAME_PERSISTER_CLASS = "persisterClass";
    private static final String FIELD_NAME_ALLOW_GENERATED_ID_INSERT = "allowGeneratedIdInsert";
    private static final String FIELD_NAME_COLUMN_DEFINITION = "columnDefinition";
    private static final String FIELD_NAME_FULL_COLUMN_DEFINITION = "fullColumnDefinition";
    private static final String FIELD_NAME_FOREIGN_AUTO_CREATE = "foreignAutoCreate";
    private static final String FIELD_NAME_VERSION = "version";
    private static final String FIELD_NAME_FOREIGN_COLUMN_NAME = "foreignColumnName";
    private static final String FIELD_NAME_READ_ONLY = "readOnly";
    private static final String FIELD_NAME_JAVAX_ENTITY = "javaxEntity";
    private static final String FIELD_NAME_FOREIGN_COLLECTION = "foreignCollection";
    private static final String FIELD_NAME_FOREIGN_COLLECTION_EAGER = "foreignCollectionEager";
    private static final String FIELD_NAME_MAX_EAGER_FOREIGN_COLLECTION_LEVEL_OLD = "maxEagerForeignCollectionLevel";
    private static final String FIELD_NAME_MAX_EAGER_FOREIGN_COLLECTION_LEVEL = "foreignCollectionMaxEagerLevel";
    private static final String FIELD_NAME_FOREIGN_COLLECTION_COLUMN_NAME = "foreignCollectionColumnName";
    private static final String FIELD_NAME_FOREIGN_COLLECTION_ORDER_COLUMN_NAME_OLD = "foreignCollectionOrderColumn";
    private static final String FIELD_NAME_FOREIGN_COLLECTION_ORDER_COLUMN_NAME = "foreignCollectionOrderColumnName";
    private static final String FIELD_NAME_FOREIGN_COLLECTION_ORDER_ASCENDING = "foreignCollectionOrderAscending";
    private static final String FIELD_NAME_FOREIGN_COLLECTION_FOREIGN_FIELD_NAME_OLD = "foreignCollectionForeignColumnName";
    private static final String FIELD_NAME_FOREIGN_COLLECTION_FOREIGN_FIELD_NAME = "foreignCollectionForeignFieldName";
    
    public static DatabaseFieldConfig fromReader(final BufferedReader reader) throws SQLException {
        final DatabaseFieldConfig config = new DatabaseFieldConfig();
        boolean anything = false;
        while (true) {
            String line;
            try {
                line = reader.readLine();
            }
            catch (final IOException e) {
                throw new SQLException("Could not read DatabaseFieldConfig from stream", e);
            }
            if (line == null) {
                break;
            }
            if (line.equals("# --field-end--")) {
                break;
            }
            if (line.length() == 0 || line.startsWith("#")) {
                continue;
            }
            if (line.equals("# --field-start--")) {
                continue;
            }
            final String[] parts = line.split("=", -2);
            if (parts.length != 2) {
                throw new SQLException("DatabaseFieldConfig reading from stream cannot parse line: " + line);
            }
            readField(config, parts[0], parts[1]);
            anything = true;
        }
        if (anything) {
            return config;
        }
        return null;
    }
    
    public static void write(final BufferedWriter writer, final DatabaseFieldConfig config, final String tableName) throws SQLException {
        try {
            writeConfig(writer, config, tableName);
        }
        catch (final IOException e) {
            throw new SQLException("Could not write config to writer", e);
        }
    }
    
    public static void writeConfig(final BufferedWriter writer, final DatabaseFieldConfig config, final String tableName) throws IOException {
        writer.append((CharSequence)"# --field-start--");
        writer.newLine();
        if (config.getFieldName() != null) {
            writer.append((CharSequence)"fieldName").append('=').append((CharSequence)config.getFieldName());
            writer.newLine();
        }
        if (config.getColumnName() != null) {
            writer.append((CharSequence)"columnName").append('=').append((CharSequence)config.getColumnName());
            writer.newLine();
        }
        if (config.getDataType() != DatabaseFieldConfigLoader.DEFAULT_DATA_TYPE) {
            writer.append((CharSequence)"dataType").append('=').append((CharSequence)config.getDataType().name());
            writer.newLine();
        }
        if (config.getDataPersister() != DatabaseFieldConfigLoader.DEFAULT_DATA_PERSISTER) {
            boolean found = false;
            for (final DataType dataType : DataType.values()) {
                if (dataType.getDataPersister() == config.getDataPersister()) {
                    writer.append((CharSequence)"dataPersister").append('=').append((CharSequence)dataType.name());
                    writer.newLine();
                    found = true;
                    break;
                }
            }
            if (!found) {
                throw new IllegalArgumentException("Unknown data persister field: " + config.getDataPersister());
            }
        }
        if (config.getDefaultValue() != null) {
            writer.append((CharSequence)"defaultValue").append('=').append((CharSequence)config.getDefaultValue());
            writer.newLine();
        }
        if (config.getWidth() != 0) {
            writer.append((CharSequence)"width").append('=').append((CharSequence)Integer.toString(config.getWidth()));
            writer.newLine();
        }
        if (!config.isCanBeNull()) {
            writer.append((CharSequence)"canBeNull").append('=').append((CharSequence)Boolean.toString(config.isCanBeNull()));
            writer.newLine();
        }
        if (config.isId()) {
            writer.append((CharSequence)"id").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.isGeneratedId()) {
            writer.append((CharSequence)"generatedId").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.getGeneratedIdSequence() != null) {
            writer.append((CharSequence)"generatedIdSequence").append('=').append((CharSequence)config.getGeneratedIdSequence());
            writer.newLine();
        }
        if (config.isForeign()) {
            writer.append((CharSequence)"foreign").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.isUseGetSet()) {
            writer.append((CharSequence)"useGetSet").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.getUnknownEnumValue() != null) {
            writer.append((CharSequence)"unknownEnumValue").append('=').append((CharSequence)config.getUnknownEnumValue().getDeclaringClass().getName()).append('#').append((CharSequence)config.getUnknownEnumValue().name());
            writer.newLine();
        }
        if (config.isThrowIfNull()) {
            writer.append((CharSequence)"throwIfNull").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (!config.isPersisted()) {
            writer.append((CharSequence)"persisted").append('=').append((CharSequence)Boolean.toString(config.isPersisted()));
            writer.newLine();
        }
        if (config.getFormat() != null) {
            writer.append((CharSequence)"format").append('=').append((CharSequence)config.getFormat());
            writer.newLine();
        }
        if (config.isUnique()) {
            writer.append((CharSequence)"unique").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.isUniqueCombo()) {
            writer.append((CharSequence)"uniqueCombo").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        final String indexName = config.getIndexName(tableName);
        if (indexName != null) {
            writer.append((CharSequence)"indexName").append('=').append((CharSequence)indexName);
            writer.newLine();
        }
        final String uniqueIndexName = config.getUniqueIndexName(tableName);
        if (uniqueIndexName != null) {
            writer.append((CharSequence)"uniqueIndexName").append('=').append((CharSequence)uniqueIndexName);
            writer.newLine();
        }
        if (config.isForeignAutoRefresh()) {
            writer.append((CharSequence)"foreignAutoRefresh").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.getMaxForeignAutoRefreshLevel() != -1) {
            writer.append((CharSequence)"maxForeignAutoRefreshLevel").append('=').append((CharSequence)Integer.toString(config.getMaxForeignAutoRefreshLevel()));
            writer.newLine();
        }
        if (config.getPersisterClass() != DatabaseFieldConfig.DEFAULT_PERSISTER_CLASS) {
            writer.append((CharSequence)"persisterClass").append('=').append((CharSequence)config.getPersisterClass().getName());
            writer.newLine();
        }
        if (config.isAllowGeneratedIdInsert()) {
            writer.append((CharSequence)"allowGeneratedIdInsert").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.getColumnDefinition() != null) {
            writer.append((CharSequence)"columnDefinition").append('=').append((CharSequence)config.getColumnDefinition());
            writer.newLine();
        }
        if (config.getFullColumnDefinition() != null) {
            writer.append((CharSequence)"fullColumnDefinition").append('=').append((CharSequence)config.getFullColumnDefinition());
            writer.newLine();
        }
        if (config.isForeignAutoCreate()) {
            writer.append((CharSequence)"foreignAutoCreate").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.isVersion()) {
            writer.append((CharSequence)"version").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        final String foreignColumnName = config.getForeignColumnName();
        if (foreignColumnName != null) {
            writer.append((CharSequence)"foreignColumnName").append('=').append((CharSequence)foreignColumnName);
            writer.newLine();
        }
        if (config.isReadOnly()) {
            writer.append((CharSequence)"readOnly").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.isJavaxEntity()) {
            writer.append((CharSequence)"javaxEntity").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.isForeignCollection()) {
            writer.append((CharSequence)"foreignCollection").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.isForeignCollectionEager()) {
            writer.append((CharSequence)"foreignCollectionEager").append('=').append((CharSequence)"true");
            writer.newLine();
        }
        if (config.getForeignCollectionMaxEagerLevel() != 1) {
            writer.append((CharSequence)"foreignCollectionMaxEagerLevel").append('=').append((CharSequence)Integer.toString(config.getForeignCollectionMaxEagerLevel()));
            writer.newLine();
        }
        if (config.getForeignCollectionColumnName() != null) {
            writer.append((CharSequence)"foreignCollectionColumnName").append('=').append((CharSequence)config.getForeignCollectionColumnName());
            writer.newLine();
        }
        if (config.getForeignCollectionOrderColumnName() != null) {
            writer.append((CharSequence)"foreignCollectionOrderColumnName").append('=').append((CharSequence)config.getForeignCollectionOrderColumnName());
            writer.newLine();
        }
        if (!config.isForeignCollectionOrderAscending()) {
            writer.append((CharSequence)"foreignCollectionOrderAscending").append('=').append((CharSequence)Boolean.toString(config.isForeignCollectionOrderAscending()));
            writer.newLine();
        }
        if (config.getForeignCollectionForeignFieldName() != null) {
            writer.append((CharSequence)"foreignCollectionForeignFieldName").append('=').append((CharSequence)config.getForeignCollectionForeignFieldName());
            writer.newLine();
        }
        writer.append((CharSequence)"# --field-end--");
        writer.newLine();
    }
    
    private static void readField(final DatabaseFieldConfig config, final String field, final String value) {
        if (field.equals("fieldName")) {
            config.setFieldName(value);
        }
        else if (field.equals("columnName")) {
            config.setColumnName(value);
        }
        else if (field.equals("dataType")) {
            config.setDataType(DataType.valueOf(value));
        }
        else if (field.equals("dataPersister")) {
            config.setDataPersister(DataType.valueOf(value).getDataPersister());
        }
        else if (field.equals("defaultValue")) {
            config.setDefaultValue(value);
        }
        else if (field.equals("width")) {
            config.setWidth(Integer.parseInt(value));
        }
        else if (field.equals("canBeNull")) {
            config.setCanBeNull(Boolean.parseBoolean(value));
        }
        else if (field.equals("id")) {
            config.setId(Boolean.parseBoolean(value));
        }
        else if (field.equals("generatedId")) {
            config.setGeneratedId(Boolean.parseBoolean(value));
        }
        else if (field.equals("generatedIdSequence")) {
            config.setGeneratedIdSequence(value);
        }
        else if (field.equals("foreign")) {
            config.setForeign(Boolean.parseBoolean(value));
        }
        else if (field.equals("useGetSet")) {
            config.setUseGetSet(Boolean.parseBoolean(value));
        }
        else if (field.equals("unknownEnumValue")) {
            final String[] parts = value.split("#", -2);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid value for unknownEnumValue which should be in class#name format: " + value);
            }
            Class<?> enumClass;
            try {
                enumClass = Class.forName(parts[0]);
            }
            catch (final ClassNotFoundException e) {
                throw new IllegalArgumentException("Unknown class specified for unknownEnumValue: " + value);
            }
            final Object[] consts = (Object[])enumClass.getEnumConstants();
            if (consts == null) {
                throw new IllegalArgumentException("Invalid class is not an Enum for unknownEnumValue: " + value);
            }
            final Enum[] enumConstants = (Enum[])consts;
            boolean found = false;
            for (final Enum<?> enumInstance : enumConstants) {
                if (enumInstance.name().equals(parts[1])) {
                    config.setUnknownEnumValue(enumInstance);
                    found = true;
                }
            }
            if (!found) {
                throw new IllegalArgumentException("Invalid enum value name for unknownEnumvalue: " + value);
            }
        }
        else if (field.equals("throwIfNull")) {
            config.setThrowIfNull(Boolean.parseBoolean(value));
        }
        else if (field.equals("persisted")) {
            config.setPersisted(Boolean.parseBoolean(value));
        }
        else if (field.equals("format")) {
            config.setFormat(value);
        }
        else if (field.equals("unique")) {
            config.setUnique(Boolean.parseBoolean(value));
        }
        else if (field.equals("uniqueCombo")) {
            config.setUniqueCombo(Boolean.parseBoolean(value));
        }
        else if (field.equals("index")) {
            config.setIndex(Boolean.parseBoolean(value));
        }
        else if (field.equals("indexName")) {
            config.setIndex(true);
            config.setIndexName(value);
        }
        else if (field.equals("uniqueIndex")) {
            config.setUniqueIndex(Boolean.parseBoolean(value));
        }
        else if (field.equals("uniqueIndexName")) {
            config.setUniqueIndex(true);
            config.setUniqueIndexName(value);
        }
        else if (field.equals("foreignAutoRefresh")) {
            config.setForeignAutoRefresh(Boolean.parseBoolean(value));
        }
        else if (field.equals("maxForeignAutoRefreshLevel")) {
            config.setMaxForeignAutoRefreshLevel(Integer.parseInt(value));
        }
        else {
            if (field.equals("persisterClass")) {
                try {
                    final Class<? extends DataPersister> clazz = (Class<? extends DataPersister>)Class.forName(value);
                    config.setPersisterClass(clazz);
                    return;
                }
                catch (final ClassNotFoundException e2) {
                    throw new IllegalArgumentException("Could not find persisterClass: " + value);
                }
            }
            if (field.equals("allowGeneratedIdInsert")) {
                config.setAllowGeneratedIdInsert(Boolean.parseBoolean(value));
            }
            else if (field.equals("columnDefinition")) {
                config.setColumnDefinition(value);
            }
            else if (field.equals("fullColumnDefinition")) {
                config.setFullColumnDefinition(value);
            }
            else if (field.equals("foreignAutoCreate")) {
                config.setForeignAutoCreate(Boolean.parseBoolean(value));
            }
            else if (field.equals("version")) {
                config.setVersion(Boolean.parseBoolean(value));
            }
            else if (field.equals("foreignColumnName")) {
                config.setForeignColumnName(value);
            }
            else if (field.equals("readOnly")) {
                config.setReadOnly(Boolean.parseBoolean(value));
            }
            else if (field.equals("javaxEntity")) {
                config.setJavaxEntity(Boolean.parseBoolean(value));
            }
            else if (field.equals("foreignCollection")) {
                config.setForeignCollection(Boolean.parseBoolean(value));
            }
            else if (field.equals("foreignCollectionEager")) {
                config.setForeignCollectionEager(Boolean.parseBoolean(value));
            }
            else if (field.equals("maxEagerForeignCollectionLevel")) {
                config.setForeignCollectionMaxEagerLevel(Integer.parseInt(value));
            }
            else if (field.equals("foreignCollectionMaxEagerLevel")) {
                config.setForeignCollectionMaxEagerLevel(Integer.parseInt(value));
            }
            else if (field.equals("foreignCollectionColumnName")) {
                config.setForeignCollectionColumnName(value);
            }
            else if (field.equals("foreignCollectionOrderColumn")) {
                config.setForeignCollectionOrderColumnName(value);
            }
            else if (field.equals("foreignCollectionOrderColumnName")) {
                config.setForeignCollectionOrderColumnName(value);
            }
            else if (field.equals("foreignCollectionOrderAscending")) {
                config.setForeignCollectionOrderAscending(Boolean.parseBoolean(value));
            }
            else if (field.equals("foreignCollectionForeignColumnName")) {
                config.setForeignCollectionForeignFieldName(value);
            }
            else if (field.equals("foreignCollectionForeignFieldName")) {
                config.setForeignCollectionForeignFieldName(value);
            }
        }
    }
    
    static {
        DEFAULT_DATA_TYPE = DatabaseFieldConfig.DEFAULT_DATA_TYPE;
        DEFAULT_DATA_PERSISTER = DatabaseFieldConfig.DEFAULT_DATA_TYPE.getDataPersister();
    }
}
