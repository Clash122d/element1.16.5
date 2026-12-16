// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Level;
import java.util.List;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.GeneratedKeyHolder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;

public class MappedCreate<T, ID> extends BaseMappedStatement<T, ID>
{
    private final String queryNextSequenceStmt;
    private String dataClassName;
    private int versionFieldTypeIndex;
    
    private MappedCreate(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes, final String queryNextSequenceStmt, final int versionFieldTypeIndex) {
        super(dao, tableInfo, statement, argFieldTypes);
        this.dataClassName = tableInfo.getDataClass().getSimpleName();
        this.queryNextSequenceStmt = queryNextSequenceStmt;
        this.versionFieldTypeIndex = versionFieldTypeIndex;
    }
    
    public int insert(final DatabaseType databaseType, final DatabaseConnection databaseConnection, final T data, final ObjectCache objectCache) throws SQLException {
        KeyHolder keyHolder = null;
        if (this.idField != null) {
            final boolean assignId = !this.idField.isAllowGeneratedIdInsert() || this.idField.isObjectsFieldValueDefault(data);
            if (this.idField.isSelfGeneratedId() && this.idField.isGeneratedId()) {
                if (assignId) {
                    this.idField.assignField(this.connectionSource, data, this.idField.generateId(), false, objectCache);
                }
            }
            else if (this.idField.isGeneratedIdSequence() && databaseType.isSelectSequenceBeforeInsert()) {
                if (assignId) {
                    this.assignSequenceId(databaseConnection, data, objectCache);
                }
            }
            else if (this.idField.isGeneratedId() && assignId) {
                keyHolder = new KeyHolder(this.idField.getColumnName());
            }
        }
        try {
            if (this.tableInfo.isForeignAutoCreate()) {
                for (final FieldType fieldType : this.tableInfo.getFieldTypes()) {
                    if (fieldType.isForeignAutoCreate()) {
                        final Object foreignObj = fieldType.extractRawJavaFieldValue(data);
                        if (foreignObj != null && fieldType.getForeignIdField().isObjectsFieldValueDefault(foreignObj)) {
                            fieldType.createWithForeignDao(foreignObj);
                        }
                    }
                }
            }
            final Object[] args = this.getFieldObjects(data);
            Object versionDefaultValue = null;
            if (this.versionFieldTypeIndex >= 0 && args[this.versionFieldTypeIndex] == null) {
                final FieldType versionFieldType = this.argFieldTypes[this.versionFieldTypeIndex];
                versionDefaultValue = versionFieldType.moveToNextValue(null);
                args[this.versionFieldTypeIndex] = versionFieldType.convertJavaFieldToSqlArgValue(versionDefaultValue);
            }
            int rowC;
            try {
                rowC = databaseConnection.insert(this.statement, args, this.argFieldTypes, keyHolder);
            }
            catch (final SQLException e) {
                MappedCreate.logger.debug("insert data with statement '{}' and {} args, threw exception: {}", this.statement, args.length, e);
                if (args.length > 0) {
                    MappedCreate.logger.trace("insert arguments: {}", (Object)args);
                }
                throw e;
            }
            MappedCreate.logger.debug("insert data with statement '{}' and {} args, changed {} rows", this.statement, args.length, rowC);
            if (args.length > 0) {
                MappedCreate.logger.trace("insert arguments: {}", (Object)args);
            }
            if (rowC > 0) {
                if (versionDefaultValue != null) {
                    this.argFieldTypes[this.versionFieldTypeIndex].assignField(this.connectionSource, data, versionDefaultValue, false, null);
                }
                if (keyHolder != null) {
                    final Number key = keyHolder.getKey();
                    if (key == null) {
                        throw new SQLException("generated-id key was not set by the update call, maybe a schema mismatch between entity and database table?");
                    }
                    if (key.longValue() == 0L) {
                        throw new SQLException("generated-id key must not be 0 value, maybe a schema mismatch between entity and database table?");
                    }
                    this.assignIdValue(data, key, "keyholder", objectCache);
                }
                if (objectCache != null && this.foreignCollectionsAreAssigned(this.tableInfo.getForeignCollections(), data)) {
                    final Object id = this.idField.extractJavaFieldValue(data);
                    objectCache.put(this.clazz, id, data);
                }
            }
            return rowC;
        }
        catch (final SQLException e2) {
            throw new SQLException("Unable to run insert stmt on object " + data + ": " + this.statement, e2);
        }
    }
    
    public static <T, ID> MappedCreate<T, ID> build(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo) {
        final DatabaseType databaseType = dao.getConnectionSource().getDatabaseType();
        final StringBuilder sb = new StringBuilder(128);
        BaseMappedStatement.appendTableName(databaseType, sb, "INSERT INTO ", tableInfo);
        int argFieldC = 0;
        int versionFieldTypeIndex = -1;
        for (final FieldType fieldType : tableInfo.getFieldTypes()) {
            if (isFieldCreatable(databaseType, fieldType)) {
                if (fieldType.isVersion()) {
                    versionFieldTypeIndex = argFieldC;
                }
                ++argFieldC;
            }
        }
        final FieldType[] argFieldTypes = new FieldType[argFieldC];
        if (argFieldC == 0) {
            databaseType.appendInsertNoColumns(sb);
        }
        else {
            argFieldC = 0;
            boolean first = true;
            sb.append('(');
            for (final FieldType fieldType2 : tableInfo.getFieldTypes()) {
                if (isFieldCreatable(databaseType, fieldType2)) {
                    if (first) {
                        first = false;
                    }
                    else {
                        sb.append(',');
                    }
                    BaseMappedStatement.appendFieldColumnName(databaseType, sb, fieldType2, null);
                    argFieldTypes[argFieldC++] = fieldType2;
                }
            }
            sb.append(") VALUES (");
            first = true;
            for (final FieldType fieldType2 : tableInfo.getFieldTypes()) {
                if (isFieldCreatable(databaseType, fieldType2)) {
                    if (first) {
                        first = false;
                    }
                    else {
                        sb.append(',');
                    }
                    sb.append('?');
                }
            }
            sb.append(')');
        }
        final FieldType idField = tableInfo.getIdField();
        final String queryNext = buildQueryNextSequence(databaseType, idField);
        return new MappedCreate<T, ID>(dao, tableInfo, sb.toString(), argFieldTypes, queryNext, versionFieldTypeIndex);
    }
    
    private boolean foreignCollectionsAreAssigned(final FieldType[] foreignCollections, final Object data) throws SQLException {
        for (final FieldType fieldType : foreignCollections) {
            if (fieldType.extractJavaFieldValue(data) == null) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean isFieldCreatable(final DatabaseType databaseType, final FieldType fieldType) {
        return !fieldType.isForeignCollection() && !fieldType.isReadOnly() && ((databaseType.isIdSequenceNeeded() && databaseType.isSelectSequenceBeforeInsert()) || !fieldType.isGeneratedId() || fieldType.isSelfGeneratedId() || fieldType.isAllowGeneratedIdInsert());
    }
    
    private static String buildQueryNextSequence(final DatabaseType databaseType, final FieldType idField) {
        if (idField == null) {
            return null;
        }
        final String seqName = idField.getGeneratedIdSequence();
        if (seqName == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder(64);
        databaseType.appendSelectNextValFromSequence(sb, seqName);
        return sb.toString();
    }
    
    private void assignSequenceId(final DatabaseConnection databaseConnection, final T data, final ObjectCache objectCache) throws SQLException {
        final long seqVal = databaseConnection.queryForLong(this.queryNextSequenceStmt);
        MappedCreate.logger.debug("queried for sequence {} using stmt: {}", seqVal, this.queryNextSequenceStmt);
        if (seqVal == 0L) {
            throw new SQLException("Should not have returned 0 for stmt: " + this.queryNextSequenceStmt);
        }
        this.assignIdValue(data, seqVal, "sequence", objectCache);
    }
    
    private void assignIdValue(final T data, final Number val, final String label, final ObjectCache objectCache) throws SQLException {
        this.idField.assignIdValue(this.connectionSource, data, val, objectCache);
        if (MappedCreate.logger.isLevelEnabled(Level.DEBUG)) {
            MappedCreate.logger.debug("assigned id '{}' from {} to '{}' in {} object", new Object[] { val, label, this.idField.getFieldName(), this.dataClassName });
        }
    }
    
    private static class KeyHolder implements GeneratedKeyHolder
    {
        final String columnName;
        Number key;
        
        public KeyHolder(final String columnName) {
            this.columnName = columnName;
        }
        
        @Override
        public String getColumnName() {
            return this.columnName;
        }
        
        public Number getKey() {
            return this.key;
        }
        
        @Override
        public void addKey(final Number key) throws SQLException {
            if (this.key == null) {
                this.key = key;
                return;
            }
            throw new SQLException("generated key has already been set to " + this.key + ", trying now to set to " + key);
        }
    }
}
