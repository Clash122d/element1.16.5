// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;

public class Raw implements Clause
{
    private final String statement;
    private final ArgumentHolder[] args;
    
    public Raw(final String statement, final ArgumentHolder[] args) {
        this.statement = statement;
        this.args = args;
    }
    
    @Override
    public void appendSql(final DatabaseType databaseType, final String tableName, final StringBuilder sb, final List<ArgumentHolder> argList, final Clause outer) {
        sb.append(this.statement);
        sb.append(' ');
        for (final ArgumentHolder arg : this.args) {
            argList.add(arg);
        }
    }
}
