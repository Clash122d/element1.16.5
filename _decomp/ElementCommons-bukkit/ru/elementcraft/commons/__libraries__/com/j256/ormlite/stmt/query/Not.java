// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;

public class Not implements Clause, NeedsFutureClause
{
    private Comparison comparison;
    private Exists exists;
    
    public Not() {
        this.comparison = null;
        this.exists = null;
    }
    
    public Not(final Clause clause) {
        this.comparison = null;
        this.exists = null;
        this.setMissingClause(clause);
    }
    
    @Override
    public void setMissingClause(final Clause clause) {
        if (this.comparison != null) {
            throw new IllegalArgumentException("NOT operation already has a comparison set");
        }
        if (clause instanceof Comparison) {
            this.comparison = (Comparison)clause;
        }
        else {
            if (!(clause instanceof Exists)) {
                throw new IllegalArgumentException("NOT operation can only work with comparison SQL clauses, not " + clause);
            }
            this.exists = (Exists)clause;
        }
    }
    
    @Override
    public void appendSql(final DatabaseType databaseType, final String tableName, final StringBuilder sb, final List<ArgumentHolder> selectArgList, final Clause outer) throws SQLException {
        if (this.comparison == null && this.exists == null) {
            throw new IllegalStateException("Clause has not been set in NOT operation");
        }
        sb.append("(NOT ");
        if (this.comparison == null) {
            this.exists.appendSql(databaseType, tableName, sb, selectArgList, outer);
        }
        else {
            if (tableName != null) {
                databaseType.appendEscapedEntityName(sb, tableName);
                sb.append('.');
            }
            databaseType.appendEscapedEntityName(sb, this.comparison.getColumnName());
            sb.append(' ');
            this.comparison.appendOperation(sb);
            this.comparison.appendValue(databaseType, sb, selectArgList);
        }
        final int len = sb.length();
        if (len > 0 && sb.charAt() == ' ') {
            sb.setLength();
        }
        sb.append(") ");
    }
    
    @Override
    public String toString() {
        if (this.comparison == null) {
            return "NOT without comparison";
        }
        return "NOT comparison " + this.comparison;
    }
}
