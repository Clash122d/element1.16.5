// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.QueryBuilder;

public class InSubQuery extends BaseComparison
{
    private final QueryBuilder.InternalQueryBuilderWrapper subQueryBuilder;
    private final boolean in;
    
    public InSubQuery(final String columnName, final FieldType fieldType, final QueryBuilder.InternalQueryBuilderWrapper subQueryBuilder, final boolean in) throws SQLException {
        super(columnName, fieldType, null, true);
        this.subQueryBuilder = subQueryBuilder;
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
    public void appendValue(final DatabaseType databaseType, final StringBuilder sb, final List<ArgumentHolder> argList) throws SQLException {
        sb.append('(');
        this.subQueryBuilder.appendStatementString(sb, argList);
        final FieldType[] resultFieldTypes = this.subQueryBuilder.getResultFieldTypes();
        if (resultFieldTypes != null) {
            if (resultFieldTypes.length != 1) {
                throw new SQLException("There must be only 1 result column in sub-query but we found " + resultFieldTypes.length);
            }
            if (this.fieldType.getSqlType() != resultFieldTypes[0].getSqlType()) {
                throw new SQLException("Outer column " + this.fieldType + " is not the same type as inner column " + resultFieldTypes[0]);
            }
        }
        final int len = sb.length();
        if (len > 0 && sb.charAt() == ' ') {
            sb.setLength();
        }
        sb.append(") ");
    }
}
