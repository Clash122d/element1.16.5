// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.util.List;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class MappedUpdate<T, ID> extends BaseMappedStatement<T, ID>
{
    private final FieldType versionFieldType;
    private final int versionFieldTypeIndex;
    
    private MappedUpdate(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes, final FieldType versionFieldType, final int versionFieldTypeIndex) {
        super(dao, tableInfo, statement, argFieldTypes);
        this.versionFieldType = versionFieldType;
        this.versionFieldTypeIndex = versionFieldTypeIndex;
    }
    
    public static <T, ID> MappedUpdate<T, ID> build(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo) throws SQLException {
        final FieldType idField = tableInfo.getIdField();
        if (idField == null) {
            throw new SQLException("Cannot update " + tableInfo.getDataClass() + " because it doesn't have an id field");
        }
        final StringBuilder sb = new StringBuilder(64);
        final DatabaseType databaseType = dao.getConnectionSource().getDatabaseType();
        BaseMappedStatement.appendTableName(databaseType, sb, "UPDATE ", tableInfo);
        boolean first = true;
        int argFieldC = 0;
        FieldType versionFieldType = null;
        int versionFieldTypeIndex = -1;
        for (final FieldType fieldType : tableInfo.getFieldTypes()) {
            if (isFieldUpdatable(fieldType, idField)) {
                if (fieldType.isVersion()) {
                    versionFieldType = fieldType;
                    versionFieldTypeIndex = argFieldC;
                }
                ++argFieldC;
            }
        }
        ++argFieldC;
        if (versionFieldType != null) {
            ++argFieldC;
        }
        final FieldType[] argFieldTypes = new FieldType[argFieldC];
        argFieldC = 0;
        for (final FieldType fieldType2 : tableInfo.getFieldTypes()) {
            if (isFieldUpdatable(fieldType2, idField)) {
                if (first) {
                    sb.append("SET ");
                    first = false;
                }
                else {
                    sb.append(", ");
                }
                BaseMappedStatement.appendFieldColumnName(databaseType, sb, fieldType2, null);
                argFieldTypes[argFieldC++] = fieldType2;
                sb.append("= ?");
            }
        }
        sb.append(' ');
        BaseMappedStatement.appendWhereFieldEq(databaseType, idField, sb, null);
        argFieldTypes[argFieldC++] = idField;
        if (versionFieldType != null) {
            sb.append(" AND ");
            BaseMappedStatement.appendFieldColumnName(databaseType, sb, versionFieldType, null);
            sb.append("= ?");
            argFieldTypes[argFieldC++] = versionFieldType;
        }
        return new MappedUpdate<T, ID>(dao, tableInfo, sb.toString(), argFieldTypes, versionFieldType, versionFieldTypeIndex);
    }
    
    public int update(final DatabaseConnection databaseConnection, final T data, final ObjectCache objectCache) throws SQLException {
        try {
            if (this.argFieldTypes.length <= 1) {
                return 0;
            }
            final Object[] args = this.getFieldObjects(data);
            Object newVersion = null;
            if (this.versionFieldType != null) {
                newVersion = this.versionFieldType.extractJavaFieldValue(data);
                newVersion = this.versionFieldType.moveToNextValue(newVersion);
                args[this.versionFieldTypeIndex] = this.versionFieldType.convertJavaFieldToSqlArgValue(newVersion);
            }
            final int rowC = databaseConnection.update(this.statement, args, this.argFieldTypes);
            if (rowC > 0) {
                if (newVersion != null) {
                    this.versionFieldType.assignField(this.connectionSource, data, newVersion, false, null);
                }
                if (objectCache != null) {
                    final Object id = this.idField.extractJavaFieldValue(data);
                    final T cachedData = objectCache.get(this.clazz, id);
                    if (cachedData != null && cachedData != data) {
                        for (final FieldType fieldType : this.tableInfo.getFieldTypes()) {
                            if (fieldType != this.idField) {
                                fieldType.assignField(this.connectionSource, cachedData, fieldType.extractJavaFieldValue(data), false, objectCache);
                            }
                        }
                    }
                }
            }
            MappedUpdate.logger.debug("update data with statement '{}' and {} args, changed {} rows", this.statement, args.length, rowC);
            if (args.length > 0) {
                MappedUpdate.logger.trace("update arguments: {}", (Object)args);
            }
            return rowC;
        }
        catch (final SQLException e) {
            throw new SQLException("Unable to run update stmt on object " + data + ": " + this.statement, e);
        }
    }
    
    private static boolean isFieldUpdatable(final FieldType fieldType, final FieldType idField) {
        return fieldType != idField && !fieldType.isForeignCollection() && !fieldType.isReadOnly();
    }
}
