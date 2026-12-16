// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.GenericRowMapper;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;

public class MappedQueryForFieldEq<T, ID> extends BaseMappedQuery<T, ID>
{
    private final String label;
    
    protected MappedQueryForFieldEq(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes, final FieldType[] resultsFieldTypes, final String label) {
        super(dao, tableInfo, statement, argFieldTypes, resultsFieldTypes);
        this.label = label;
    }
    
    public T execute(final DatabaseConnection databaseConnection, final ID id, final ObjectCache objectCache) throws SQLException {
        if (objectCache != null) {
            final T result = objectCache.get(this.clazz, id);
            if (result != null) {
                return result;
            }
        }
        final Object[] args = { this.convertIdToFieldObject(id) };
        final Object result2 = databaseConnection.queryForOne(this.statement, args, this.argFieldTypes, (GenericRowMapper<Object>)this, objectCache);
        if (result2 == null) {
            MappedQueryForFieldEq.logger.debug("{} using '{}' and {} args, got no results", this.label, this.statement, args.length);
        }
        else {
            if (result2 == DatabaseConnection.MORE_THAN_ONE) {
                MappedQueryForFieldEq.logger.error("{} using '{}' and {} args, got >1 results", this.label, this.statement, args.length);
                this.logArgs(args);
                throw new SQLException(this.label + " got more than 1 result: " + this.statement);
            }
            MappedQueryForFieldEq.logger.debug("{} using '{}' and {} args, got 1 result", this.label, this.statement, args.length);
        }
        this.logArgs(args);
        final T castResult = (T)result2;
        return castResult;
    }
    
    public static <T, ID> MappedQueryForFieldEq<T, ID> build(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, FieldType idFieldType) throws SQLException {
        if (idFieldType == null) {
            idFieldType = tableInfo.getIdField();
            if (idFieldType == null) {
                throw new SQLException("Cannot query-for-id with " + tableInfo.getDataClass() + " because it doesn't have an id field");
            }
        }
        final DatabaseType databaseType = dao.getConnectionSource().getDatabaseType();
        final String statement = buildStatement(databaseType, tableInfo, idFieldType);
        return new MappedQueryForFieldEq<T, ID>(dao, tableInfo, statement, new FieldType[] { idFieldType }, tableInfo.getFieldTypes(), "query-for-id");
    }
    
    protected static <T, ID> String buildStatement(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final FieldType idFieldType) {
        final StringBuilder sb = new StringBuilder(64);
        BaseMappedStatement.appendTableName(databaseType, sb, "SELECT * FROM ", tableInfo);
        BaseMappedStatement.appendWhereFieldEq(databaseType, idFieldType, sb, null);
        return sb.toString();
    }
    
    private void logArgs(final Object[] args) {
        if (args.length > 0) {
            MappedQueryForFieldEq.logger.trace("{} arguments: {}", this.label, args);
        }
    }
}
