// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;

public class ManyClause implements Clause, NeedsFutureClause
{
    private final Clause first;
    private Clause second;
    private final Clause[] others;
    private final int startOthersAt;
    private final Operation operation;
    
    public ManyClause(final Clause first, final Operation operation) {
        this.first = first;
        this.second = null;
        this.others = null;
        this.startOthersAt = 0;
        this.operation = operation;
    }
    
    public ManyClause(final Clause first, final Clause second, final Clause[] others, final Operation operation) {
        this.first = first;
        this.second = second;
        this.others = others;
        this.startOthersAt = 0;
        this.operation = operation;
    }
    
    public ManyClause(final Clause[] others, final Operation operation) {
        this.first = others[0];
        if (others.length < 2) {
            this.second = null;
            this.startOthersAt = others.length;
        }
        else {
            this.second = others[1];
            this.startOthersAt = 2;
        }
        this.others = others;
        this.operation = operation;
    }
    
    @Override
    public void appendSql(final DatabaseType databaseType, final String tableName, final StringBuilder sb, final List<ArgumentHolder> selectArgList, final Clause outer) throws SQLException {
        final boolean outerSame = outer instanceof ManyClause && ((ManyClause)outer).operation == this.operation;
        if (!outerSame) {
            sb.append('(');
        }
        this.first.appendSql(databaseType, tableName, sb, selectArgList, this);
        if (this.second != null) {
            sb.append(this.operation.sql);
            sb.append(' ');
            this.second.appendSql(databaseType, tableName, sb, selectArgList, this);
        }
        if (this.others != null) {
            for (int i = this.startOthersAt; i < this.others.length; ++i) {
                sb.append(this.operation.sql);
                sb.append(' ');
                this.others[i].appendSql(databaseType, tableName, sb, selectArgList, this);
            }
        }
        if (!outerSame) {
            final int len = sb.length();
            if (len > 0 && sb.charAt() == ' ') {
                sb.setLength();
            }
            sb.append(") ");
        }
    }
    
    @Override
    public void setMissingClause(final Clause right) {
        this.second = right;
    }
    
    public enum Operation
    {
        AND("AND"), 
        OR("OR");
        
        public final String sql;
        
        private Operation(final String sql) {
            this.sql = sql;
        }
    }
}
