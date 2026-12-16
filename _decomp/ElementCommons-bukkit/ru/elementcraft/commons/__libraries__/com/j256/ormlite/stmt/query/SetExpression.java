// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class SetExpression extends BaseComparison
{
    public SetExpression(final String columnName, final FieldType fieldType, final String string) throws SQLException {
        super(columnName, fieldType, string, true);
    }
    
    @Override
    public void appendOperation(final StringBuilder sb) {
        sb.append("= ");
    }
    
    @Override
    protected void appendArgOrValue(final DatabaseType databaseType, final FieldType fieldType, final StringBuilder sb, final List<ArgumentHolder> selectArgList, final Object argOrValue) {
        sb.append(argOrValue).append(' ');
    }
}
