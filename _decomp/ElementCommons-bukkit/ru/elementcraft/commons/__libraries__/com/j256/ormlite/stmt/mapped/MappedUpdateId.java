// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.util.List;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;

public class MappedUpdateId<T, ID> extends BaseMappedStatement<T, ID>
{
    private MappedUpdateId(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes) {
        super(dao, tableInfo, statement, argFieldTypes);
    }
    
    public int execute(final DatabaseConnection databaseConnection, final T data, final ID newId, final ObjectCache objectCache) throws SQLException {
        try {
            final Object[] args = { this.convertIdToFieldObject(newId), this.extractIdToFieldObject(data) };
            final int rowC = databaseConnection.update(this.statement, args, this.argFieldTypes);
            if (rowC > 0) {
                if (objectCache != null) {
                    final Object oldId = this.idField.extractJavaFieldValue(data);
                    final T obj = objectCache.updateId(this.clazz, oldId, newId);
                    if (obj != null && obj != data) {
                        this.idField.assignField(this.connectionSource, obj, newId, false, objectCache);
                    }
                }
                this.idField.assignField(this.connectionSource, data, newId, false, objectCache);
            }
            MappedUpdateId.logger.debug("updating-id with statement '{}' and {} args, changed {} rows", this.statement, args.length, rowC);
            if (args.length > 0) {
                MappedUpdateId.logger.trace("updating-id arguments: {}", (Object)args);
            }
            return rowC;
        }
        catch (final SQLException e) {
            throw new SQLException("Unable to run update-id stmt on object " + data + ": " + this.statement, e);
        }
    }
    
    public static <T, ID> MappedUpdateId<T, ID> build(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo) throws SQLException {
        final FieldType idField = tableInfo.getIdField();
        if (idField == null) {
            throw new SQLException("Cannot update-id in " + tableInfo.getDataClass() + " because it doesn't have an id field");
        }
        final StringBuilder sb = new StringBuilder(64);
        final DatabaseType databaseType = dao.getConnectionSource().getDatabaseType();
        BaseMappedStatement.appendTableName(databaseType, sb, "UPDATE ", tableInfo);
        sb.append("SET ");
        BaseMappedStatement.appendFieldColumnName(databaseType, sb, idField, null);
        sb.append("= ? ");
        BaseMappedStatement.appendWhereFieldEq(databaseType, idField, sb, null);
        return new MappedUpdateId<T, ID>(dao, tableInfo, sb.toString(), new FieldType[] { idField, idField });
    }
    
    private Object extractIdToFieldObject(final T data) throws SQLException {
        return this.idField.extractJavaFieldToSqlArgValue(data);
    }
}
