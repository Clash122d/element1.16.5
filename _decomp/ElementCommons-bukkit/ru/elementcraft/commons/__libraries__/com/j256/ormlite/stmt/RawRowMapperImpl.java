// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.RawRowMapper;

public class RawRowMapperImpl<T, ID> implements RawRowMapper<T>
{
    private final Dao<T, ID> dao;
    private final TableInfo<T, ID> tableInfo;
    
    public RawRowMapperImpl(final Dao<T, ID> dao) {
        this.dao = dao;
        this.tableInfo = dao.getTableInfo();
    }
    
    @Override
    public T mapRow(final String[] columnNames, final String[] resultColumns) throws SQLException {
        final T rowObj = this.dao.createObjectInstance();
        for (int i = 0; i < columnNames.length; ++i) {
            if (i < resultColumns.length) {
                final FieldType fieldType = this.tableInfo.getFieldTypeByColumnName(columnNames[i]);
                final Object fieldObj = fieldType.convertStringToJavaField(resultColumns[i], i);
                fieldType.assignField(this.dao.getConnectionSource(), rowObj, fieldObj, false, null);
            }
        }
        return rowObj;
    }
}
