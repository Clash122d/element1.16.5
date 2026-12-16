// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;

public class MappedRefresh<T, ID> extends MappedQueryForFieldEq<T, ID>
{
    private MappedRefresh(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes, final FieldType[] resultFieldTypes) {
        super(dao, tableInfo, statement, argFieldTypes, resultFieldTypes, "refresh");
    }
    
    public int executeRefresh(final DatabaseConnection databaseConnection, final T data, final ObjectCache objectCache) throws SQLException {
        final ID id = (ID)this.idField.extractJavaFieldValue(data);
        final T result = super.execute(databaseConnection, id, null);
        if (result == null) {
            return 0;
        }
        for (final FieldType fieldType : this.resultsFieldTypes) {
            if (fieldType != this.idField) {
                fieldType.assignField(this.connectionSource, data, fieldType.extractJavaFieldValue(result), false, objectCache);
            }
        }
        return 1;
    }
    
    public static <T, ID> MappedRefresh<T, ID> build(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo) throws SQLException {
        final FieldType idField = tableInfo.getIdField();
        if (idField == null) {
            throw new SQLException("Cannot refresh " + tableInfo.getDataClass() + " because it doesn't have an id field");
        }
        final DatabaseType databaseType = dao.getConnectionSource().getDatabaseType();
        final String statement = MappedQueryForFieldEq.buildStatement(databaseType, tableInfo, idField);
        return new MappedRefresh<T, ID>(dao, tableInfo, statement, new FieldType[] { tableInfo.getIdField() }, tableInfo.getFieldTypes());
    }
}
