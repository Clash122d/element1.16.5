// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.table;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DatabaseFieldConfigLoader;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DatabaseFieldConfig;
import java.io.BufferedWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;

public class DatabaseTableConfigLoader
{
    private static final String CONFIG_FILE_START_MARKER = "# --table-start--";
    private static final String CONFIG_FILE_END_MARKER = "# --table-end--";
    private static final String CONFIG_FILE_FIELDS_START = "# --table-fields-start--";
    private static final String CONFIG_FILE_FIELDS_END = "# --table-fields-end--";
    private static final String FIELD_NAME_DATA_CLASS = "dataClass";
    private static final String FIELD_NAME_TABLE_NAME = "tableName";
    private static final String FIELD_NAME_SCHEMA_NAME = "schemaName";
    
    public static List<DatabaseTableConfig<?>> loadDatabaseConfigFromReader(final BufferedReader reader) throws SQLException {
        final List<DatabaseTableConfig<?>> list = new ArrayList<DatabaseTableConfig<?>>();
        while (true) {
            final DatabaseTableConfig<?> config = fromReader(reader);
            if (config == null) {
                break;
            }
            list.add(config);
        }
        return list;
    }
    
    public static <T> DatabaseTableConfig<T> fromReader(final BufferedReader reader) throws SQLException {
        final DatabaseTableConfig<T> config = new DatabaseTableConfig<T>();
        boolean anything = false;
        while (true) {
            String line;
            try {
                line = reader.readLine();
            }
            catch (final IOException e) {
                throw new SQLException("Could not read DatabaseTableConfig from stream", e);
            }
            if (line == null) {
                break;
            }
            if (line.equals("# --table-end--")) {
                break;
            }
            if (line.equals("# --table-fields-start--")) {
                readFields(reader, config);
            }
            else {
                if (line.length() == 0 || line.startsWith("#")) {
                    continue;
                }
                if (line.equals("# --table-start--")) {
                    continue;
                }
                final String[] parts = line.split("=", -2);
                if (parts.length != 2) {
                    throw new SQLException("DatabaseTableConfig reading from stream cannot parse line: " + line);
                }
                readTableField(config, parts[0], parts[1]);
                anything = true;
            }
        }
        if (anything) {
            return config;
        }
        return null;
    }
    
    public static <T> void write(final BufferedWriter writer, final DatabaseTableConfig<T> config) throws SQLException {
        try {
            writeConfig(writer, (DatabaseTableConfig<Object>)config);
        }
        catch (final IOException e) {
            throw new SQLException("Could not write config to writer", e);
        }
    }
    
    private static <T> void writeConfig(final BufferedWriter writer, final DatabaseTableConfig<T> config) throws IOException, SQLException {
        writer.append((CharSequence)"# --table-start--");
        writer.newLine();
        if (config.getDataClass() != null) {
            writer.append((CharSequence)"dataClass").append('=').append((CharSequence)config.getDataClass().getName());
            writer.newLine();
        }
        if (config.getSchemaName() != null) {
            writer.append((CharSequence)"schemaName").append('=').append((CharSequence)config.getSchemaName());
            writer.newLine();
        }
        if (config.getTableName() != null) {
            writer.append((CharSequence)"tableName").append('=').append((CharSequence)config.getTableName());
            writer.newLine();
        }
        writer.append((CharSequence)"# --table-fields-start--");
        writer.newLine();
        if (config.getFieldConfigs() != null) {
            for (final DatabaseFieldConfig field : config.getFieldConfigs()) {
                DatabaseFieldConfigLoader.write(writer, field, config.getTableName());
            }
        }
        writer.append((CharSequence)"# --table-fields-end--");
        writer.newLine();
        writer.append((CharSequence)"# --table-end--");
        writer.newLine();
    }
    
    private static <T> void readTableField(final DatabaseTableConfig<T> config, final String field, final String value) {
        if (field.equals("dataClass")) {
            try {
                final Class<T> clazz = (Class<T>)Class.forName(value);
                config.setDataClass(clazz);
                return;
            }
            catch (final ClassNotFoundException e) {
                throw new IllegalArgumentException("Unknown class specified for dataClass: " + value);
            }
        }
        if (field.equals("tableName")) {
            config.setTableName(value);
        }
        else if (field.equals("schemaName")) {
            config.setSchemaName(value);
        }
    }
    
    private static <T> void readFields(final BufferedReader reader, final DatabaseTableConfig<T> config) throws SQLException {
        final List<DatabaseFieldConfig> fields = new ArrayList<DatabaseFieldConfig>();
        while (true) {
            String line;
            try {
                line = reader.readLine();
            }
            catch (final IOException e) {
                throw new SQLException("Could not read next field from config file", e);
            }
            if (line == null) {
                break;
            }
            if (line.equals("# --table-fields-end--")) {
                break;
            }
            final DatabaseFieldConfig fieldConfig = DatabaseFieldConfigLoader.fromReader(reader);
            if (fieldConfig == null) {
                break;
            }
            fields.add(fieldConfig);
        }
        config.setFieldConfigs(fields);
    }
}
