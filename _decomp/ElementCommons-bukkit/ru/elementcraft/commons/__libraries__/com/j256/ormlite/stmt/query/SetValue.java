// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.NullArgHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;

public class SetValue extends BaseComparison
{
    private static final ArgumentHolder nullValue;
    
    public SetValue(final String columnName, final FieldType fieldType, final Object value) throws SQLException {
        super(columnName, fieldType, (value == null) ? SetValue.nullValue : value, false);
    }
    
    @Override
    public void appendOperation(final StringBuilder sb) {
        sb.append("= ");
    }
    
    static {
        nullValue = new NullArgHolder();
    }
}
