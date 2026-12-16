// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.util.Arrays;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class In extends BaseComparison
{
    private Iterable<?> objects;
    private final boolean in;
    
    public In(final String columnName, final FieldType fieldType, final Iterable<?> objects, final boolean in) throws SQLException {
        super(columnName, fieldType, null, true);
        this.objects = objects;
        this.in = in;
    }
    
    public In(final String columnName, final FieldType fieldType, final Object[] objects, final boolean in) throws SQLException {
        super(columnName, fieldType, null, true);
        this.objects = Arrays.asList(objects);
        this.in = in;
    }
    
    @Override
    public void appendOperation(final StringBuilder sb) {
        if (this.in) {
            sb.append("IN ");
        }
        else {
            sb.append("NOT IN ");
        }
    }
    
    @Override
    public void appendValue(final DatabaseType databaseType, final StringBuilder sb, final List<ArgumentHolder> columnArgList) throws SQLException {
        sb.append('(');
        boolean first = true;
        for (final Object value : this.objects) {
            if (value == null) {
                throw new IllegalArgumentException("one of the IN values for '" + this.columnName + "' is null");
            }
            if (first) {
                first = false;
            }
            else {
                sb.append(", ");
            }
            super.appendArgOrValue(databaseType, this.fieldType, sb, columnArgList, value);
            final int len = sb.length();
            if (len <= 0 || sb.charAt() != ' ') {
                continue;
            }
            sb.setLength();
        }
        sb.append(") ");
    }
}
