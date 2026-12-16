// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import java.sql.SQLException;
import java.sql.Connection;

public abstract class AbstractWork implements Work, WorkExecutorVisitable<Void>
{
    @Override
    public Void accept(final WorkExecutor<Void> executor, final Connection connection) throws SQLException {
        return executor.executeWork(this, connection);
    }
}
