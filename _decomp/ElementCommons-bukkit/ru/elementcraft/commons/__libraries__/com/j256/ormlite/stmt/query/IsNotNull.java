// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class IsNotNull extends BaseComparison
{
    public IsNotNull(final String columnName, final FieldType fieldType) throws SQLException {
        super(columnName, fieldType, null, false);
    }
    
    @Override
    public void appendOperation(final StringBuilder sb) {
        sb.append("IS NOT NULL ");
    }
    
    @Override
    public void appendValue(final DatabaseType databaseType, final StringBuilder sb, final List<ArgumentHolder> argList) {
    }
}
