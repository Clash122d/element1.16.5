// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.QueryBuilder;

public class Exists implements Clause
{
    private final QueryBuilder.InternalQueryBuilderWrapper subQueryBuilder;
    
    public Exists(final QueryBuilder.InternalQueryBuilderWrapper subQueryBuilder) {
        this.subQueryBuilder = subQueryBuilder;
    }
    
    @Override
    public void appendSql(final DatabaseType databaseType, final String tableName, final StringBuilder sb, final List<ArgumentHolder> argList, final Clause outer) throws SQLException {
        sb.append("EXISTS (");
        this.subQueryBuilder.appendStatementString(sb, argList);
        final int len = sb.length();
        if (len > 0 && sb.charAt() == ' ') {
            sb.setLength();
        }
        sb.append(") ");
    }
}
