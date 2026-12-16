// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;

public class MappedDeleteCollection<T, ID> extends BaseMappedStatement<T, ID>
{
    private MappedDeleteCollection(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes) {
        super(dao, tableInfo, statement, argFieldTypes);
    }
    
    public static <T, ID> int deleteObjects(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final DatabaseConnection databaseConnection, final Collection<T> datas, final ObjectCache objectCache) throws SQLException {
        final MappedDeleteCollection<T, ID> deleteCollection = build(dao, tableInfo, datas.size());
        final Object[] fieldObjects = new Object[datas.size()];
        final FieldType idField = tableInfo.getIdField();
        int objC = 0;
        for (final T data : datas) {
            fieldObjects[objC] = idField.extractJavaFieldToSqlArgValue(data);
            ++objC;
        }
        return updateRows(databaseConnection, tableInfo.getDataClass(), deleteCollection, fieldObjects, objectCache);
    }
    
    public static <T, ID> int deleteIds(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final DatabaseConnection databaseConnection, final Collection<ID> ids, final ObjectCache objectCache) throws SQLException {
        final MappedDeleteCollection<T, ID> deleteCollection = build(dao, tableInfo, ids.size());
        final Object[] fieldObjects = new Object[ids.size()];
        final FieldType idField = tableInfo.getIdField();
        int objC = 0;
        for (final ID id : ids) {
            fieldObjects[objC] = idField.convertJavaFieldToSqlArgValue(id);
            ++objC;
        }
        return updateRows(databaseConnection, tableInfo.getDataClass(), deleteCollection, fieldObjects, objectCache);
    }
    
    private static <T, ID> MappedDeleteCollection<T, ID> build(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final int dataSize) throws SQLException {
        final FieldType idField = tableInfo.getIdField();
        if (idField == null) {
            throw new SQLException("Cannot delete " + tableInfo.getDataClass() + " because it doesn't have an id field defined");
        }
        final StringBuilder sb = new StringBuilder(128);
        final DatabaseType databaseType = dao.getConnectionSource().getDatabaseType();
        BaseMappedStatement.appendTableName(databaseType, sb, "DELETE FROM ", tableInfo);
        final FieldType[] argFieldTypes = new FieldType[dataSize];
        appendWhereIds(databaseType, idField, sb, dataSize, argFieldTypes);
        return new MappedDeleteCollection<T, ID>(dao, tableInfo, sb.toString(), argFieldTypes);
    }
    
    private static <T, ID> int updateRows(final DatabaseConnection databaseConnection, final Class<T> clazz, final MappedDeleteCollection<T, ID> deleteCollection, final Object[] args, final ObjectCache objectCache) throws SQLException {
        try {
            final int rowC = databaseConnection.delete(deleteCollection.statement, args, deleteCollection.argFieldTypes);
            if (rowC > 0 && objectCache != null) {
                for (final Object id : args) {
                    objectCache.remove(clazz, id);
                }
            }
            MappedDeleteCollection.logger.debug("delete-collection with statement '{}' and {} args, changed {} rows", deleteCollection.statement, args.length, rowC);
            if (args.length > 0) {
                MappedDeleteCollection.logger.trace("delete-collection arguments: {}", (Object)args);
            }
            return rowC;
        }
        catch (final SQLException e) {
            throw new SQLException("Unable to run delete collection stmt: " + deleteCollection.statement, e);
        }
    }
    
    private static void appendWhereIds(final DatabaseType databaseType, final FieldType idField, final StringBuilder sb, final int numDatas, final FieldType[] fieldTypes) {
        sb.append("WHERE ");
        databaseType.appendEscapedEntityName(sb, idField.getColumnName());
        sb.append(" IN (");
        boolean first = true;
        for (int i = 0; i < numDatas; ++i) {
            if (first) {
                first = false;
            }
            else {
                sb.append(',');
            }
            sb.append('?');
            if (fieldTypes != null) {
                fieldTypes[i] = idField;
            }
        }
        sb.append(") ");
    }
}
