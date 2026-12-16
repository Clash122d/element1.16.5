// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;

public abstract class BaseMappedStatement<T, ID>
{
    protected static Logger logger;
    protected final Dao<T, ID> dao;
    protected final ConnectionSource connectionSource;
    protected final TableInfo<T, ID> tableInfo;
    protected final Class<T> clazz;
    protected final FieldType idField;
    protected final String statement;
    protected final FieldType[] argFieldTypes;
    
    protected BaseMappedStatement(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes) {
        this.dao = dao;
        this.connectionSource = dao.getConnectionSource();
        this.tableInfo = tableInfo;
        this.clazz = tableInfo.getDataClass();
        this.idField = tableInfo.getIdField();
        this.statement = statement;
        this.argFieldTypes = argFieldTypes;
    }
    
    protected Object[] getFieldObjects(final Object data) throws SQLException {
        final Object[] objects = new Object[this.argFieldTypes.length];
        for (int i = 0; i < this.argFieldTypes.length; ++i) {
            final FieldType fieldType = this.argFieldTypes[i];
            if (fieldType.isAllowGeneratedIdInsert()) {
                objects[i] = fieldType.getFieldValueIfNotDefault(data);
            }
            else {
                objects[i] = fieldType.extractJavaFieldToSqlArgValue(data);
            }
            if (objects[i] == null) {
                objects[i] = fieldType.getDefaultValue();
            }
        }
        return objects;
    }
    
    protected Object convertIdToFieldObject(final ID id) throws SQLException {
        return this.idField.convertJavaFieldToSqlArgValue(id);
    }
    
    static void appendWhereFieldEq(final DatabaseType databaseType, final FieldType fieldType, final StringBuilder sb, final List<FieldType> fieldTypeList) {
        sb.append("WHERE ");
        appendFieldColumnName(databaseType, sb, fieldType, fieldTypeList);
        sb.append("= ?");
    }
    
    static void appendTableName(final DatabaseType databaseType, final StringBuilder sb, final String prefix, final String tableName) {
        if (prefix != null) {
            sb.append(prefix);
        }
        databaseType.appendEscapedEntityName(sb, tableName);
        sb.append(' ');
    }
    
    static void appendTableName(final DatabaseType databaseType, final StringBuilder sb, final String prefix, final TableInfo<?, ?> tableInfo) {
        if (prefix != null) {
            sb.append(prefix);
        }
        if (tableInfo.getSchemaName() != null && tableInfo.getSchemaName().length() > 0) {
            databaseType.appendEscapedEntityName(sb, tableInfo.getSchemaName());
            sb.append('.');
        }
        databaseType.appendEscapedEntityName(sb, tableInfo.getTableName());
        sb.append(' ');
    }
    
    static void appendFieldColumnName(final DatabaseType databaseType, final StringBuilder sb, final FieldType fieldType, final List<FieldType> fieldTypeList) {
        databaseType.appendEscapedEntityName(sb, fieldType.getColumnName());
        if (fieldTypeList != null) {
            fieldTypeList.add(fieldType);
        }
        sb.append(' ');
    }
    
    @Override
    public String toString() {
        return this.statement;
    }
    
    static {
        BaseMappedStatement.logger = LoggerFactory.getLogger(BaseMappedStatement.class);
    }
}
