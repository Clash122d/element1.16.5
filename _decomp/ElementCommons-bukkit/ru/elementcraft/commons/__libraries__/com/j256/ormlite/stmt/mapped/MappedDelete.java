// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.util.List;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;

public class MappedDelete<T, ID> extends BaseMappedStatement<T, ID>
{
    private MappedDelete(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes) {
        super(dao, tableInfo, statement, argFieldTypes);
    }
    
    public static <T, ID> MappedDelete<T, ID> build(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo) throws SQLException {
        final FieldType idField = tableInfo.getIdField();
        if (idField == null) {
            throw new SQLException("Cannot delete from " + tableInfo.getDataClass() + " because it doesn't have an id field");
        }
        final StringBuilder sb = new StringBuilder(64);
        final DatabaseType databaseType = dao.getConnectionSource().getDatabaseType();
        BaseMappedStatement.appendTableName(databaseType, sb, "DELETE FROM ", tableInfo);
        BaseMappedStatement.appendWhereFieldEq(databaseType, idField, sb, null);
        return new MappedDelete<T, ID>(dao, tableInfo, sb.toString(), new FieldType[] { idField });
    }
    
    public int delete(final DatabaseConnection databaseConnection, final T data, final ObjectCache objectCache) throws SQLException {
        try {
            final Object[] args = this.getFieldObjects(data);
            final int rowC = databaseConnection.delete(this.statement, args, this.argFieldTypes);
            MappedDelete.logger.debug("delete data with statement '{}' and {} args, changed {} rows", this.statement, args.length, rowC);
            if (args.length > 0) {
                MappedDelete.logger.trace("delete arguments: {}", (Object)args);
            }
            if (rowC > 0 && objectCache != null) {
                final Object id = this.idField.extractJavaFieldToSqlArgValue(data);
                objectCache.remove(this.clazz, id);
            }
            return rowC;
        }
        catch (final SQLException e) {
            throw new SQLException("Unable to run delete stmt on object " + data + ": " + this.statement, e);
        }
    }
    
    public int deleteById(final DatabaseConnection databaseConnection, final ID id, final ObjectCache objectCache) throws SQLException {
        try {
            final Object[] args = { this.convertIdToFieldObject(id) };
            final int rowC = databaseConnection.delete(this.statement, args, this.argFieldTypes);
            MappedDelete.logger.debug("delete data with statement '{}' and {} args, changed {} rows", this.statement, args.length, rowC);
            if (args.length > 0) {
                MappedDelete.logger.trace("delete arguments: {}", (Object)args);
            }
            if (rowC > 0 && objectCache != null) {
                objectCache.remove(this.clazz, id);
            }
            return rowC;
        }
        catch (final SQLException e) {
            throw new SQLException("Unable to run deleteById stmt on id " + id + ": " + this.statement, e);
        }
    }
}
