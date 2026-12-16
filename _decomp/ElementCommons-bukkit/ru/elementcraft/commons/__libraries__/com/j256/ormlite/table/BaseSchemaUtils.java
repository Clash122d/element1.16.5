// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.table;

import java.util.Iterator;
import java.util.List;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;

public abstract class BaseSchemaUtils
{
    protected abstract Class<?>[] getClasses();
    
    protected abstract ConnectionSource getConnectionSource() throws SQLException;
    
    protected void dumpSchema() throws SQLException {
        final ConnectionSource connectionSource = this.getConnectionSource();
        for (final Class<?> clazz : this.getClasses()) {
            final List<String> statements = TableUtils.getCreateTableStatements(connectionSource, clazz);
            for (final String statement : statements) {
                System.out.println(statement + ";");
            }
        }
    }
}
