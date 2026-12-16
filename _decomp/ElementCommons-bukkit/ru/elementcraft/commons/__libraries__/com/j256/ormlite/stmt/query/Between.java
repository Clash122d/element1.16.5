// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class Between extends BaseComparison
{
    private Object low;
    private Object high;
    
    public Between(final String columnName, final FieldType fieldType, final Object low, final Object high) throws SQLException {
        super(columnName, fieldType, null, true);
        this.low = low;
        this.high = high;
    }
    
    @Override
    public void appendOperation(final StringBuilder sb) {
        sb.append("BETWEEN ");
    }
    
    @Override
    public void appendValue(final DatabaseType databaseType, final StringBuilder sb, final List<ArgumentHolder> argList) throws SQLException {
        if (this.low == null) {
            throw new IllegalArgumentException("BETWEEN low value for '" + this.columnName + "' is null");
        }
        if (this.high == null) {
            throw new IllegalArgumentException("BETWEEN high value for '" + this.columnName + "' is null");
        }
        this.appendArgOrValue(databaseType, this.fieldType, sb, argList, this.low);
        sb.append("AND ");
        this.appendArgOrValue(databaseType, this.fieldType, sb, argList, this.high);
    }
}
