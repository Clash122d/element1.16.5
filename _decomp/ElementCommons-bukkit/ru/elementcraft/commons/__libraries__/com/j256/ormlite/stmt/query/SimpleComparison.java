// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class SimpleComparison extends BaseComparison
{
    public static final String EQUAL_TO_OPERATION = "=";
    public static final String GREATER_THAN_OPERATION = ">";
    public static final String GREATER_THAN_EQUAL_TO_OPERATION = ">=";
    public static final String LESS_THAN_OPERATION = "<";
    public static final String LESS_THAN_EQUAL_TO_OPERATION = "<=";
    public static final String LIKE_OPERATION = "LIKE";
    public static final String NOT_EQUAL_TO_OPERATION = "<>";
    private final String operation;
    
    public SimpleComparison(final String columnName, final FieldType fieldType, final Object value, final String operation) throws SQLException {
        super(columnName, fieldType, value, true);
        this.operation = operation;
    }
    
    @Override
    public void appendOperation(final StringBuilder sb) {
        sb.append(this.operation);
        sb.append(' ');
    }
}
